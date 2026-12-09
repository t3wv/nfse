package io.github.t3wv.nfse.utils;

import io.github.t3wv.nfse.NFSeConfig;
import io.github.t3wv.nfse.NFSeLogger;

import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedKeyManager;
import java.net.Socket;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Enumeration;

/**
 * {@code KeyManager} do mTLS que sempre apresenta o certificado A1 do keystore, nos moldes do
 * {@code DFKeyManager} da lib nfe.
 *
 * <p>O {@code KeyManager} padrão do Java só oferece um certificado se algum emissor da cadeia gravada
 * no keystore estiver entre as autoridades que o servidor lista no pedido de certificado do cliente. O
 * ADN ({@code adn.nfse.gov.br}) lista só as raízes ICP-Brasil v5, v10, v11 e v12; um PFX que guarda só
 * o certificado final, sem as intermediárias e a raiz, ficaria sem alias, o handshake seguiria sem
 * certificado e o servidor responderia {@code handshake_failure}. Aqui a lista do servidor é ignorada:
 * quem valida a cadeia é o servidor.
 *
 * <p>Estende {@link X509ExtendedKeyManager} porque o {@code java.net.http.HttpClient} negocia via
 * {@link SSLEngine}: um {@code X509KeyManager} simples é embrulhado pelo JDK num adaptador cujo
 * {@code chooseEngineClientAlias} devolve {@code null}, e o certificado não seria enviado.
 */
public class NFSeKeyManager extends X509ExtendedKeyManager implements NFSeLogger {

    private final KeyStore ks;
    private final String alias;
    // guardada como char[] (nao String) para reduzir a exposicao da senha em heap dumps
    private final char[] password;

    public NFSeKeyManager(final NFSeConfig config) throws KeyStoreException {
        this.ks = config.getKeyStoreCertificado();
        // mesma regra de NFSeAssinaturaDigital: o primeiro alias de chave do keystore
        this.alias = getAlias(this.ks);
        this.password = config.getCertificadoSenha() == null ? null : config.getCertificadoSenha().toCharArray();
    }

    @Override
    public String chooseClientAlias(final String[] keyTypes, final Principal[] issuers, final Socket socket) {
        return this.alias;
    }

    @Override
    public String chooseEngineClientAlias(final String[] keyTypes, final Principal[] issuers, final SSLEngine engine) {
        return this.alias;
    }

    @Override
    public String chooseServerAlias(final String keyType, final Principal[] issuers, final Socket socket) {
        return this.alias;
    }

    @Override
    public String chooseEngineServerAlias(final String keyType, final Principal[] issuers, final SSLEngine engine) {
        return this.alias;
    }

    @Override
    public String[] getClientAliases(final String keyType, final Principal[] issuers) {
        return new String[]{this.alias};
    }

    @Override
    public String[] getServerAliases(final String keyType, final Principal[] issuers) {
        return new String[]{this.alias};
    }

    @Override
    public X509Certificate[] getCertificateChain(final String alias) {
        // a interface exige retorno null em caso de falha; o log preserva a causa real, que de outra
        // forma se perderia num handshake_failure generico
        try {
            final Certificate[] certificates = this.ks.getCertificateChain(alias);
            if (certificates == null) {
                this.getLogger().error("Alias '{}' nao encontrado no keystore - cadeia de certificados vazia", alias);
                return null;
            }
            final X509Certificate[] x509Certificates = new X509Certificate[certificates.length];
            System.arraycopy(certificates, 0, x509Certificates, 0, certificates.length);
            return x509Certificates;
        } catch (final KeyStoreException e) {
            this.getLogger().error("Nao foi possivel carregar o keystore para o alias: {}", alias, e);
            return null;
        }
    }

    @Override
    public PrivateKey getPrivateKey(final String alias) {
        try {
            return (PrivateKey) this.ks.getKey(alias, this.password);
        } catch (final UnrecoverableKeyException e) {
            this.getLogger().error("Senha do certificado incorreta para o alias: {}", alias, e);
            return null;
        } catch (final KeyStoreException | NoSuchAlgorithmException e) {
            this.getLogger().error("Nao foi possivel carregar o keystore para o alias: {}", alias, e);
            return null;
        }
    }

    private static String getAlias(final KeyStore ks) throws KeyStoreException {
        final Enumeration<String> aliases = ks.aliases();
        while (aliases.hasMoreElements()) {
            final String alias = aliases.nextElement();
            if (ks.isKeyEntry(alias)) {
                return alias;
            }
        }
        throw new KeyStoreException("Nenhum alias de chave encontrado no certificado");
    }
}
