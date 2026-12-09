package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import io.github.t3wv.nfse.utils.NFSePersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Campos do leiaute 1.02 (XSD oficial de 08/12/2026) que não estavam no XSD de produção restrita de 24/11/2026.
 */
class NFSeSefinNacionalLeiaute102LeituraTest {

    private static NFSeSefinNacionalNFSe ler(final String xml) throws Exception {
        return new NFSePersister().read(NFSeSefinNacionalNFSe.class, xml);
    }

    @Test
    void deveLerRepresentanteDoEmitente() throws Exception {
        final var xml = NFSeSefinNacionalNFSeFixtures.XML_COMPLETA.replaceFirst("(?s)(</emit>)", """
                $1
                <emitRepres>
                    <indRepresentacao>3</indRepresentacao>
                    <CPF>12345678909</CPF>
                </emitRepres>""");
        final var representante = ler(xml).getInfNFSe().getEmitenteRepresentante();
        Assertions.assertEquals(NFSeSefinNacionalEmitRepresIndicador.PROCURADOR, representante.getIndicadorRepresentacao());
        Assertions.assertEquals("12345678909", representante.getCPF());
        Assertions.assertNull(representante.getCNPJ());
    }

    @Test
    void deveIgnorarRepresentanteQuandoAusente() throws Exception {
        Assertions.assertNull(ler(NFSeSefinNacionalNFSeFixtures.XML_COMPLETA).getInfNFSe().getEmitenteRepresentante());
    }

    @Test
    void deveGravarDPSNaVersao102() throws Exception {
        final var nfse = ler(NFSeSefinNacionalNFSeFixtures.XML_MINIMA);
        final var dps = nfse.getInfNFSe().getDPS();
        dps.setVersao(null);
        Assertions.assertTrue(dps.toXml().contains("versao=\"1.02\""), dps.toXml());
    }

    @Test
    void deveGravarELerTipoDaChaveDoDFeNacional() throws Exception {
        final var documento = new NFSeSefinNacionalInfoIBSCBSDocumentoDFe()
                .setTipoChaveDFe(NFSeSefinNacionalInfoIBSCBSTipoChaveDFe.NFE)
                .setChaveDFe("35261211222333000181550010000001231000001230");
        final var writer = new java.io.StringWriter();
        new NFSePersister().write(documento, writer);
        Assertions.assertTrue(writer.toString().contains("<tipoChaveDFe>2</tipoChaveDFe>"), writer.toString());
        final var lido = new NFSePersister().read(NFSeSefinNacionalInfoIBSCBSDocumentoDFe.class, writer.toString());
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSTipoChaveDFe.NFE, lido.getTipoChaveDFe());
    }

    @Test
    void deveGravarDescontoDoCondominioNaOrdemDoXSD() throws Exception {
        final var desconto = new NFSeSefinNacionalInfoIBSCBSCondominioDesconto()
                .setTpDesconto(NFSeSefinNacionalInfoIBSCBSCondominioTipoDesconto.values()[0])
                .setxTpDesconto("Desconto")
                .setvDesconto(new java.math.BigDecimal("10.00"));
        final var writer = new java.io.StringWriter();
        new NFSePersister().write(desconto, writer);
        final var xml = writer.toString();
        Assertions.assertTrue(xml.indexOf("<xTpDesconto>") < xml.indexOf("<vDesconto>"), xml);
    }

    // no 1.02, finNFSe, indDest e dest ficam direto no infDPS
    @Test
    void deveLerFinalidadeEDestinatarioNoInfDPS() throws Exception {
        final var xml = NFSeSefinNacionalNFSeFixtures.XML_MINIMA
                .replace("</prest>", "</prest><indDest>1</indDest><dest><CNPJ>11222333000181</CNPJ><xNome>DESTINATARIO LTDA</xNome></dest>");
        Assertions.assertTrue(xml.contains("<finNFSe>0</finNFSe>") && xml.contains("<indDest>1</indDest>"), "fixture sem os pontos de inserção esperados");

        final var infDPS = ler(xml).getInfNFSe().getDPS().getInfDPS();
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSFinNFSe.REGULAR, infDPS.getFinalidade());
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSIndDest.TERCEIRO, infDPS.getIndDest());
        Assertions.assertEquals("11222333000181", infDPS.getDest().getCNPJ());
        Assertions.assertEquals("DESTINATARIO LTDA", infDPS.getDest().getNome());
    }
}
