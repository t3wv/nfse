package io.github.t3wv.nfse.utils;

import io.github.t3wv.nfse.NFSeConfig;
import io.github.t3wv.nfse.NFSeLogger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.naming.ldap.LdapName;
import javax.xml.crypto.*;
import javax.xml.crypto.dsig.*;
import javax.xml.crypto.dsig.dom.DOMSignContext;
import javax.xml.crypto.dsig.dom.DOMValidateContext;
import javax.xml.crypto.dsig.keyinfo.KeyInfo;
import javax.xml.crypto.dsig.keyinfo.KeyInfoFactory;
import javax.xml.crypto.dsig.keyinfo.X509Data;
import javax.xml.crypto.dsig.spec.C14NMethodParameterSpec;
import javax.xml.crypto.dsig.spec.TransformParameterSpec;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NFSeAssinaturaDigital implements NFSeLogger {

    private static final String C14N_TRANSFORM_METHOD = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315";
    private static final String[] ELEMENTOS_ASSINAVEIS = new String[]{"infDPS", "infNFSe", "infPedRegEvt", "RPS", "Detalhe"};
    private static final Set<String> TRANSFORMS_PERMITIDOS = Set.of(Transform.ENVELOPED, CanonicalizationMethod.INCLUSIVE, CanonicalizationMethod.INCLUSIVE_WITH_COMMENTS, CanonicalizationMethod.EXCLUSIVE, CanonicalizationMethod.EXCLUSIVE_WITH_COMMENTS);
    private static final Set<String> DIGESTS_PERMITIDOS = Set.of(DigestMethod.SHA1, DigestMethod.SHA256);
    private static final int TAMANHO_MINIMO_CHAVE_RSA = 2048;
    private boolean omitirDeclaracaoXML, usarIdComoReferencia;
    private final NFSeConfig config;

    public NFSeAssinaturaDigital(final NFSeConfig config) {
        this.config = config;
        this.omitirDeclaracaoXML = true;
        this.usarIdComoReferencia = true;
    }

    public boolean isOmitirDeclaracaoXML() {
        return omitirDeclaracaoXML;
    }

    public NFSeAssinaturaDigital setOmitirDeclaracaoXML(final boolean omitirDeclaracaoXML) {
        this.omitirDeclaracaoXML = omitirDeclaracaoXML;
        return this;
    }

    public boolean isUsarIdComoReferencia() {
        return usarIdComoReferencia;
    }

    public NFSeAssinaturaDigital setUsarIdComoReferencia(boolean usarIdComoReferencia) {
        this.usarIdComoReferencia = usarIdComoReferencia;
        return this;
    }

    /**
     * Valida a assinatura do XML (que o conteudo assinado nao foi alterado), com a chave publica do certificado que vem no proprio XML.
     * <p>
     * A NFS-e nacional eh assinada com rsa-sha1 (as mais recentes, com rsa-sha256), e o rsa-sha1 a validacao segura do provedor XMLDSig do JDK recusa. Por isso a validacao segura eh
     * desligada so neste contexto, e as checagens dela que importam para um XML de terceiros sao feitas aqui: DOCTYPE recusado no parser,
     * uma unica referencia para dentro do proprio documento, so transforms de canonicalizacao e enveloped, digest SHA-1 ou SHA-256 e chave
     * RSA de pelo menos 2048 bits.
     */
    public static boolean isValida(final InputStream xmlStream) throws Exception {
        final DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        // o XML validado aqui vem de terceiros: sem DOCTYPE, sem entidades externas
        dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

        final Document document = dbf.newDocumentBuilder().parse(xmlStream);
        final NodeList nodeList = document.getElementsByTagNameNS(XMLSignature.XMLNS, "Signature");
        if (nodeList.getLength() == 0) {
            throw new IllegalStateException("Nao foi encontrada a assinatura do XML.");
        }

        // o documento pode ter uma ou mais assinaturas (a da Sefin sobre o infNFSe e, se houver, a da DPS; uma por RPS num lote): todas precisam conferir
        int conferidas = 0;
        boolean cobreElementoPrincipal = false;
        for (int i = 0; i < nodeList.getLength(); i++) {
            final Node assinatura = nodeList.item(i);
            if (isReferenciaAoDocumentoOriginal(document, assinatura)) {
                continue;
            }
            if (!isAssinaturaValida(document, assinatura)) {
                return false;
            }
            conferidas++;
            cobreElementoPrincipal |= isReferenciaAoElementoPrincipal(document, (Element) assinatura);
        }
        if (conferidas == 0) {
            throw new IllegalStateException("Nao foi encontrada assinatura que possa ser conferida no XML.");
        }
        // sem isso, apagar a assinatura da Sefin e alterar o infNFSe passaria, conferida so a da DPS aninhada
        if (!cobreElementoPrincipal) {
            throw new IllegalStateException("Nenhuma assinatura cobre o elemento principal do XML (o raiz ou um filho dele, como infNFSe, infEvento ou infDPS).");
        }
        return true;
    }

    /**
     * Se a assinatura referencia o elemento raiz ou um filho direto dele (infNFSe na NFS-e, infEvento no evento, infDPS na DPS).
     */
    private static boolean isReferenciaAoElementoPrincipal(final Document document, final Element assinatura) {
        final NodeList referencias = assinatura.getElementsByTagNameNS(XMLSignature.XMLNS, "Reference");
        if (referencias.getLength() != 1) {
            return false;
        }
        final Element referencia = (Element) referencias.item(0);
        final String id = referencia.getAttribute("URI").replaceFirst("^#", "");
        final Element raiz = document.getDocumentElement();
        if (id.isEmpty()) {
            // URI="" na assinatura filha da raiz cobre o documento todo
            return referencia.hasAttribute("URI") && referencia.getAttribute("URI").isEmpty() && assinatura.getParentNode() == raiz;
        }
        if (id.equals(raiz.getAttributeNS(null, "Id"))) {
            return true;
        }
        for (Node filho = raiz.getFirstChild(); filho != null; filho = filho.getNextSibling()) {
            if (filho instanceof Element elemento && id.equals(elemento.getAttributeNS(null, "Id"))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Assinatura aninhada (não filha do elemento raiz) com referência vazia (URI=""), como a de uma DPS assinada sobre o
     * documento inteiro e depois incluída na NFS-e: o "documento inteiro" agora é outro e ela não tem como conferir. Fica
     * coberta pela assinatura de quem a incluiu (a da Sefin sobre o infNFSe), que é conferida.
     */
    private static boolean isReferenciaAoDocumentoOriginal(final Document document, final Node assinatura) {
        if (assinatura.getParentNode() == document.getDocumentElement() || !(assinatura instanceof Element elemento)) {
            return false;
        }
        final NodeList referencias = elemento.getElementsByTagNameNS(XMLSignature.XMLNS, "Reference");
        return referencias.getLength() == 1 && ((Element) referencias.item(0)).hasAttribute("URI")
                && ((Element) referencias.item(0)).getAttribute("URI").isEmpty();
    }

    private static boolean isAssinaturaValida(final Document document, final Node assinaturaNode) throws Exception {
        final DOMValidateContext validateContext = new DOMValidateContext(new NFSeKeySelector(), assinaturaNode);
        // registra o Id de todo elemento que o tenha (infNFSe, infDPS, infEvento, infPedReg, RPS...); Id repetido seria ambiguo
        final Set<String> ids = new HashSet<>();
        final NodeList elements = document.getElementsByTagName("*");
        for (int i = 0; i < elements.getLength(); i++) {
            final Element element = (Element) elements.item(i);
            if (element.hasAttributeNS(null, "Id")) {
                if (!ids.add(element.getAttributeNS(null, "Id"))) {
                    throw new IllegalStateException("Id repetido no XML: " + element.getAttributeNS(null, "Id"));
                }
                validateContext.setIdAttributeNS(element, null, "Id");
            }
        }

        // so neste contexto: a politica do JDK proibe rsa-sha1, usado na NFS-e nacional; as checagens abaixo substituem as que importam
        validateContext.setProperty("org.jcp.xml.dsig.secureValidation", Boolean.FALSE);
        final XMLSignature assinatura = XMLSignatureFactory.getInstance("DOM").unmarshalXMLSignature(validateContext);

        // a referencia so eh seguida no validate: confiro antes que ela aponta para dentro do proprio documento
        final List<Reference> referencias = assinatura.getSignedInfo().getReferences();
        // URI="" (o documento todo, como no pedido de evento que a lib assina) so na assinatura filha da raiz
        final boolean documentoTodo = assinaturaNode.getParentNode() == document.getDocumentElement() && referencias.size() == 1 && "".equals(referencias.get(0).getURI());
        if (referencias.size() != 1 || referencias.get(0).getURI() == null || !(documentoTodo || referencias.get(0).getURI().startsWith("#"))) {
            throw new IllegalStateException("A assinatura deve ter uma unica referencia para um elemento do proprio XML.");
        }
        final Reference referencia = referencias.get(0);
        for (final Transform transform : referencia.getTransforms()) {
            if (!TRANSFORMS_PERMITIDOS.contains(transform.getAlgorithm())) {
                throw new IllegalStateException("Transform nao permitido na assinatura: " + transform.getAlgorithm());
            }
        }
        if (!DIGESTS_PERMITIDOS.contains(referencia.getDigestMethod().getAlgorithm())) {
            throw new IllegalStateException("Digest nao permitido na assinatura: " + referencia.getDigestMethod().getAlgorithm());
        }
        return assinatura.validate(validateContext);
    }

    public String assinarDocumento(final String conteudoXml) throws Exception {
        return this.assinarDocumento(conteudoXml, NFSeAssinaturaDigital.ELEMENTOS_ASSINAVEIS);
    }

    public String assinarDocumento(final String conteudoXml, final String... elementosAssinaveis) throws Exception {
        try (StringReader reader = new StringReader(conteudoXml)) {
            try (StringWriter writer = new StringWriter()) {
                this.assinarDocumento(reader, writer, elementosAssinaveis);
                return writer.toString();
            }
        }
    }

    public void assinarDocumento(final Reader xmlReader, final Writer xmlAssinado, final String... elementosAssinaveis) throws Exception {
        final KeyStore.PrivateKeyEntry keyEntry = getPrivateKeyEntry();

        final String dn = ((X509Certificate) keyEntry.getCertificate()).getSubjectX500Principal().getName();
        this.getLogger().debug("DN: {}", dn);

        final String cn = new LdapName(dn).getRdns().stream()
                .filter(rdn -> "CN".equalsIgnoreCase(rdn.getType()))
                .map(val -> String.valueOf(val.getValue()))
                .findFirst()
                .orElse("");
        this.getLogger().debug("CN: {}", cn);


        final XMLSignatureFactory signatureFactory = XMLSignatureFactory.getInstance("DOM");
        final List<Transform> transforms = new ArrayList<>(2);
        transforms.add(signatureFactory.newTransform(Transform.ENVELOPED, (TransformParameterSpec) null));
        transforms.add(signatureFactory.newTransform(NFSeAssinaturaDigital.C14N_TRANSFORM_METHOD, (TransformParameterSpec) null));

        final KeyInfoFactory keyInfoFactory = signatureFactory.getKeyInfoFactory();
        final X509Data x509Data = keyInfoFactory.newX509Data(Collections.singletonList((X509Certificate) keyEntry.getCertificate()));
        final KeyInfo keyInfo = keyInfoFactory.newKeyInfo(Collections.singletonList(x509Data));
        final DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setNamespaceAware(true);

        final Document document = documentBuilderFactory.newDocumentBuilder().parse(new InputSource(xmlReader));
        for (final String elementoAssinavel : elementosAssinaveis) {
            final NodeList elements = document.getElementsByTagName(elementoAssinavel);
            for (int i = 0; i < elements.getLength(); i++) {
                final Element element = (Element) elements.item(i);
                final String id = element.getAttribute("Id");

                if (this.isUsarIdComoReferencia()) {
                    element.setIdAttribute("Id", true);
                }

                final Reference reference = signatureFactory.newReference(this.isUsarIdComoReferencia() ? String.format("#%s", id) : "", signatureFactory.newDigestMethod(DigestMethod.SHA1, null), transforms, null, null);
                final SignedInfo signedInfo = signatureFactory.newSignedInfo(signatureFactory.newCanonicalizationMethod(CanonicalizationMethod.INCLUSIVE, (C14NMethodParameterSpec) null), signatureFactory.newSignatureMethod(SignatureMethod.RSA_SHA1, null), Collections.singletonList(reference));
                final XMLSignature signature = signatureFactory.newXMLSignature(signedInfo, keyInfo);
                signature.sign(new DOMSignContext(keyEntry.getPrivateKey(), element.getParentNode()));
            }
        }

        final Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, this.isOmitirDeclaracaoXML() ? "yes" : "no");
        transformer.transform(new DOMSource(document), new StreamResult(xmlAssinado));
    }

    private KeyStore.PrivateKeyEntry getPrivateKeyEntry() throws KeyStoreException, NoSuchAlgorithmException, UnrecoverableEntryException {
        final KeyStore.PasswordProtection passwordProtection = new KeyStore.PasswordProtection(this.config.getCertificadoSenha().toCharArray());
        final KeyStore ks = config.getKeyStoreCertificado();
        for (Enumeration<String> e = ks.aliases(); e.hasMoreElements(); ) {
            final String alias = e.nextElement();
            if (ks.isKeyEntry(alias)) {
                this.getLogger().debug("Usando alias descoberto: '{}'", alias);
                return (KeyStore.PrivateKeyEntry) ks.getEntry(alias, passwordProtection);
            }
        }
        throw new KeyStoreException("Não foi possível encontrar a chave privada do certificado!");
    }

    private static class NFSeKeySelector extends KeySelector {
        @Override
        public KeySelectorResult select(final KeyInfo keyInfo, final KeySelector.Purpose purpose, final AlgorithmMethod method, final XMLCryptoContext context) throws KeySelectorException {
            for (final XMLStructure info : keyInfo.getContent()) {
                if (info instanceof X509Data x509Data) {
                    for (final Object certificado : x509Data.getContent()) {
                        if (certificado instanceof X509Certificate x509Certificate) {
                            if (this.algEquals(method.getAlgorithm(), x509Certificate.getPublicKey().getAlgorithm())) {
                                if (x509Certificate.getPublicKey() instanceof RSAPublicKey chaveRSA && chaveRSA.getModulus().bitLength() < TAMANHO_MINIMO_CHAVE_RSA) {
                                    throw new KeySelectorException("Chave RSA do certificado menor que %d bits.".formatted(TAMANHO_MINIMO_CHAVE_RSA));
                                }
                                return x509Certificate::getPublicKey;
                            }
                        }
                    }
                }
            }
            throw new KeySelectorException("Nao foi localizada a chave do certificado.");
        }

        private boolean algEquals(final String algURI, final String algName) {
            return ((algName.equalsIgnoreCase("DSA") && algURI.equalsIgnoreCase(SignatureMethod.DSA_SHA1)) || (algName.equalsIgnoreCase("RSA") && (algURI.equalsIgnoreCase(SignatureMethod.RSA_SHA1) || algURI.equalsIgnoreCase(SignatureMethod.RSA_SHA256))));
        }
    }
}