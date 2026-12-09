package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import io.github.t3wv.nfse.utils.NFSePersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Leitura estrita (como a da distribuição do ADN) de NFS-e no leiaute 1.01, que continua em produção no ambiente 1
 * da Sefin Nacional em paralelo ao 1.02: os campos que o 1.02 removeu ou mudou de lugar não podem quebrar a leitura.
 */
class NFSeSefinNacionalLeiaute101LeituraTest {

    private static final String XML = NFSeSefinNacionalLeiaute101Fixtures.XML_COMPLETA;

    private static NFSeSefinNacionalNFSe ler(final String xml) throws Exception {
        return new NFSePersister().read(NFSeSefinNacionalNFSe.class, xml);
    }

    @Test
    void deveLerNFSe101ComOsCamposQueSairamNo102() throws Exception {
        final var infNFSe = ler(XML).getInfNFSe();
        Assertions.assertEquals("1.01", ler(XML).getVersao());
        Assertions.assertEquals(new BigDecimal("500.00"), infNFSe.getValores().getVCalcDR());
        Assertions.assertEquals(new BigDecimal("100.00"), infNFSe.getIbsCbs().getValores().getvCalcReeRepRes());

        final var infDPS = infNFSe.getDPS().getInfDPS();
        Assertions.assertEquals(new BigDecimal("500.00"), infDPS.getValores().getValoresDeducaoBaseCalculo().getValorMonetarioPadrao());
        Assertions.assertNull(infDPS.getValores().getValoresAjusteBaseCalculo());

        final var gIBSCBS = infDPS.getInfoIBSCBS().getValores().getTrib().getgIBSCBS();
        Assertions.assertEquals("200", gIBSCBS.getCSTLeiaute101());
        Assertions.assertEquals("200001", gIBSCBS.getcClassTribLeiaute101());
    }

    @Test
    void deveExporFinalidadeEDestinatarioDoIBSCBSNoInfDPS() throws Exception {
        final var infDPS = ler(XML).getInfNFSe().getDPS().getInfDPS();
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSFinNFSe.REGULAR, infDPS.getInfoIBSCBS().getFinNFSeLeiaute101());
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSFinNFSe.REGULAR, infDPS.getFinalidade());
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSIndDest.TERCEIRO, infDPS.getIndDest());
        Assertions.assertEquals("12345678000195", infDPS.getDest().getCNPJ());
    }

    @Test
    void deveLerDeducoesComVariosDocumentos() throws Exception {
        final var xml = XML.replaceFirst("(?s)<vDedRed>.*?</vDedRed>", """
                <vDedRed>
                    <documentos>
                        <docDedRed>
                            <chNFSe>35503082211222333000181000000000123326091234567891</chNFSe>
                            <tpDedRed>2</tpDedRed>
                            <dtEmiDoc>2026-09-01</dtEmiDoc>
                            <vDedutivelRedutivel>300.00</vDedutivelRedutivel>
                            <vDeducaoReducao>300.00</vDeducaoReducao>
                        </docDedRed>
                        <docDedRed>
                            <nDoc>REC-001</nDoc>
                            <tpDedRed>2</tpDedRed>
                            <dtEmiDoc>2026-09-02</dtEmiDoc>
                            <vDedutivelRedutivel>200.00</vDedutivelRedutivel>
                            <vDeducaoReducao>200.00</vDeducaoReducao>
                        </docDedRed>
                    </documentos>
                </vDedRed>""");
        final var docs = ler(xml).getInfNFSe().getDPS().getInfDPS().getValores().getValoresDeducaoBaseCalculo().getDocumentos().getDocDedRed();
        Assertions.assertEquals(2, docs.size());
        Assertions.assertEquals(NFSeSefinNacionalDocDedRedTipoDeducaoReducao.MATERIAIS, docs.get(0).getTipoDeducaoReducao());
        Assertions.assertEquals("REC-001", docs.get(1).getNumeroDocumentoNaoFiscal());
        Assertions.assertEquals(new BigDecimal("200.00"), docs.get(1).getValorDeducao());
    }

    @Test
    void deveLerReembolsoRepasseRessarcimento() throws Exception {
        final var xml = XML.replaceFirst("(?s)(</dest>\\s*<valores>)", """
                $1
                <gReeRepRes>
                    <documentos>
                        <dFeNacional>
                            <tipoChaveDFe>1</tipoChaveDFe>
                            <chaveDFe>35503082211222333000181000000000123326091234567891</chaveDFe>
                        </dFeNacional>
                        <dtEmiDoc>2026-09-01</dtEmiDoc>
                        <dtCompDoc>2026-09-01</dtCompDoc>
                        <tpReeRepRes>01</tpReeRepRes>
                        <vlrReeRepRes>100.00</vlrReeRepRes>
                    </documentos>
                </gReeRepRes>""");
        final var docs = ler(xml).getInfNFSe().getDPS().getInfDPS().getInfoIBSCBS().getValores().getgReeRepResLeiaute101();
        Assertions.assertEquals(1, docs.size());
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSTpReeRepRes.INTERMEDIACAO, docs.get(0).getTpReeRepRes());
        Assertions.assertEquals(LocalDate.of(2026, 9, 1), docs.get(0).getDtCompDoc());
        Assertions.assertInstanceOf(NFSeSefinNacionalInfoIBSCBSDocumentoDFe.class, docs.get(0).getDocumento());
    }

    @Test
    void deveLerImovelDoLeiaute101() throws Exception {
        final var xml = XML.replaceFirst("(?s)(</dest>)", """
                $1
                <imovel>
                    <inscImobFisc>0101012345</inscImobFisc>
                    <cCIB>12345678</cCIB>
                </imovel>""");
        final var imovel = ler(xml).getInfNFSe().getDPS().getInfDPS().getInfoIBSCBS().getImovel();
        Assertions.assertEquals("0101012345", imovel.getInscImobFiscLeiaute101());
        Assertions.assertEquals("12345678", imovel.getcCIBLeiaute101());
        Assertions.assertNull(imovel.getcMun());
    }

    @Test
    void deveLerComercioExteriorDoLeiaute101() throws Exception {
        final var xml = XML.replaceFirst("(?s)(</cServ>)", """
                $1
                <comExt>
                    <mdPrestacao>1</mdPrestacao>
                    <vincPrest>0</vincPrest>
                    <tpMoeda>220</tpMoeda>
                    <vServMoeda>1800.00</vServMoeda>
                    <mecAFComexP>01</mecAFComexP>
                    <mecAFComexT>01</mecAFComexT>
                    <movTempBens>1</movTempBens>
                    <nDI>2612345678</nDI>
                    <mdic>0</mdic>
                </comExt>""");
        final var comExt = ler(xml).getInfNFSe().getDPS().getInfDPS().getServicoPrestado().getComercioExterior();
        Assertions.assertEquals(new BigDecimal("1800.00"), comExt.getValorServicoMoedaEstrangeiraLeiaute101());
        Assertions.assertEquals("2612345678", comExt.getNDILeiaute101());
        Assertions.assertNull(comExt.getVFatura());
    }

    /**
     * A Sefin Nacional gera NFS-e de substituição com cStat 101, que não está na enumeração TStat dos XSD 1.01 e 1.02.
     */
    @Test
    void deveLerNFSeDeSubstituicaoComCStat101() throws Exception {
        final var xml = XML.replace("<cStat>100</cStat>", "<cStat>101</cStat>");
        Assertions.assertEquals(NFSeSefinNacionalInfNFSeSituacao.SUBSTITUICAO, ler(xml).getInfNFSe().getSituacao());
        Assertions.assertEquals(NFSeSefinNacionalInfNFSeSituacao.SUBSTITUICAO, NFSeSefinNacionalInfNFSeSituacao.valueOfCodigo("101"));
    }

    /**
     * A Sefin Nacional gera uf, mun e fed vazios quando não há alíquota (ex.: CST 410), apesar de o XSD exigir os campos.
     */
    @Test
    void deveLerAliquotasIBSCBSVazias() throws Exception {
        final var xml = XML.replaceFirst("(?s)<uf>.*?</fed>", "<uf/><mun/><fed/>");
        final var valores = ler(xml).getInfNFSe().getIbsCbs().getValores();
        Assertions.assertNotNull(valores.getUf());
        Assertions.assertNull(valores.getUf().getpIBSUF());
        Assertions.assertNull(valores.getMun().getpIBSMun());
        Assertions.assertNull(valores.getFed().getpCBS());
    }
}
