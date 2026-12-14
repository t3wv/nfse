package io.github.t3wv.nfse.nacional;

import io.github.t3wv.nfse.nacional.classes.nfsenacional.*;
import io.github.t3wv.nfse.utils.NFSePersister;
import io.github.t3wv.nfse.utils.NFSeUtils;
import io.github.t3wv.nfse.utils.NFSeXmlValidator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.xml.transform.stream.StreamSource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

/**
 * Notas de ajuste de IBS/CBS da NT SE/CGNFS-e 009 v1.02, item 2.2: finNFSe 1 (crédito) e 2 (débito), tpNFSeDebito,
 * tpNFSeCredito e o grupo gIBSCBSAjuste.
 * <p>
 * O XSD 1.02 de 08/12/2026 ainda não tem esses campos (finNFSe só aceita 0). A posição de cada um segue a NT e deve
 * ser conferida quando o XSD com as notas de ajuste sair; até lá a DPS de ajuste não passa no XSD.
 */
public class NFSeSefinNacionalAjusteNT009Test {

    @Test
    public void dpsRegularSemOsCamposDeAjusteContinuaValidaNoXsdAtual() throws Exception {
        final var xml = dpsRegular().toXml();

        Assertions.assertEquals(List.of(), errosXsd(xml));
        Assertions.assertFalse(xml.contains("tpNFSeDebito"), xml);
        Assertions.assertFalse(xml.contains("tpNFSeCredito"), xml);
        Assertions.assertFalse(xml.contains("gIBSCBSAjuste"), xml);
    }

    @Test
    public void notaDeDebitoLevaTipoDepoisDoFinNFSeEAjusteNoTrib() throws Exception {
        final var xml = notaDeDebito().toXml();

        Assertions.assertTrue(xml.contains("<finNFSe>2</finNFSe><tpNFSeDebito>03</tpNFSeDebito><cLocEmi>"), xml);
        Assertions.assertFalse(xml.contains("tpNFSeCredito"), xml);
        Assertions.assertTrue(xml.contains("<trib><CST>811</CST><cClassTrib>811002</cClassTrib>"
                + "<gIBSCBSAjuste><vIBS>12.34</vIBS><vCBS>45.67</vCBS></gIBSCBSAjuste></trib>"), xml);
        Assertions.assertTrue(xml.contains("<gRefNFSe><refNFSe>"), xml);
        // débito 03: sem serv e sem valores do ISSQN (Anexo VI, planilha NFS-e_AJUSTE_LEIAUTE)
        Assertions.assertFalse(xml.contains("<serv>"), xml);
        Assertions.assertFalse(xml.contains("<vServPrest>"), xml);
        // o XSD 1.02 ainda não aceita notas de ajuste
        Assertions.assertFalse(errosXsd(xml).isEmpty());
    }

    @Test
    public void notaDeCreditoLevaTpNFSeCredito() throws Exception {
        final var dps = notaDeDebito();
        dps.getInfDPS()
                .setFinalidade(NFSeSefinNacionalInfoIBSCBSFinNFSe.CREDITO)
                .setTipoNFSeDebito(null)
                .setTipoNFSeCredito(NFSeSefinNacionalInfDPSTipoNFSeCredito.TRANSFERENCIA_CREDITO_SUCESSAO);
        dps.getInfDPS().getInfoIBSCBS().setgRefNFSe(null);
        final var xml = dps.toXml();

        Assertions.assertTrue(xml.contains("<finNFSe>1</finNFSe><tpNFSeCredito>05</tpNFSeCredito><cLocEmi>"), xml);
        Assertions.assertFalse(xml.contains("tpNFSeDebito"), xml);
    }

    @Test
    public void notaDeDebitoLidaDeVolta() throws Exception {
        final var lida = new NFSePersister().read(NFSeSefinNacionalDPS.class, notaDeDebito().toXml());

        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSFinNFSe.DEBITO, lida.getInfDPS().getFinalidade());
        Assertions.assertEquals(NFSeSefinNacionalInfDPSTipoNFSeDebito.DEBITOS_NOTAS_NAO_PROCESSADAS, lida.getInfDPS().getTipoNFSeDebito());
        Assertions.assertNull(lida.getInfDPS().getTipoNFSeCredito());
        final var ajuste = lida.getInfDPS().getInfoIBSCBS().getValores().getTrib().getgIBSCBSAjuste();
        Assertions.assertEquals(new BigDecimal("12.34"), ajuste.getvIBS());
        Assertions.assertEquals(new BigDecimal("45.67"), ajuste.getvCBS());
    }

    @Test
    public void codigosDosTiposDeAjusteSeguemANT() {
        Assertions.assertEquals("2", NFSeSefinNacionalInfoIBSCBSFinNFSe.DEBITO.getCodigo());
        Assertions.assertEquals("1", NFSeSefinNacionalInfoIBSCBSFinNFSe.CREDITO.getCodigo());
        Assertions.assertEquals(List.of("01", "02", "03", "04", "05", "06"),
                List.of(NFSeSefinNacionalInfDPSTipoNFSeDebito.values()).stream().map(NFSeSefinNacionalInfDPSTipoNFSeDebito::getCodigo).toList());
        Assertions.assertEquals(List.of("01", "05"),
                List.of(NFSeSefinNacionalInfDPSTipoNFSeCredito.values()).stream().map(NFSeSefinNacionalInfDPSTipoNFSeCredito::getCodigo).toList());
        Assertions.assertNull(NFSeSefinNacionalInfDPSTipoNFSeCredito.valueOfCodigo("02"));
    }

    /**
     * Débito 03 (débitos de notas não processadas na apuração): cClassTrib 811002 pelo Anexo VI, sem serv, sem
     * valores e com os valores de IBS e de CBS no gIBSCBSAjuste.
     */
    private static NFSeSefinNacionalDPS notaDeDebito() {
        final var dps = dpsRegular();
        dps.getInfDPS()
                .setFinalidade(NFSeSefinNacionalInfoIBSCBSFinNFSe.DEBITO)
                .setTipoNFSeDebito(NFSeSefinNacionalInfDPSTipoNFSeDebito.DEBITOS_NOTAS_NAO_PROCESSADAS)
                .setIndDest(null)
                .setServicoPrestado(null)
                .setValores(null)
                .setInfoIBSCBS(new NFSeSefinNacionalInfoIBSCBS()
                        .setgRefNFSe(new java.util.ArrayList<>(List.of("29108002259252217000131000000000000126010000000001")))
                        .setValores(new NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS()
                                .setTrib(new NFSeSefinNacionalInfoIBSCBSInfoTributos()
                                        .setCST("811")
                                        .setcClassTrib("811002")
                                        .setgIBSCBSAjuste(new NFSeSefinNacionalInfoIBSCBSAjuste()
                                                .setvIBS(new BigDecimal("12.34"))
                                                .setvCBS(new BigDecimal("45.67"))))));
        return dps;
    }

    private static NFSeSefinNacionalDPS dpsRegular() {
        final var tomador = new NFSeSefinNacionalInfoPessoa().setCPF("12345678909");
        tomador.setNome("TOMADOR HOMOLOGACAO");
        tomador.setEndereco(new NFSeSefinNacionalEndereco()
                .setEnderecoNacional(new NFSeSefinNacionalEnderNac().setCodigoMunicipio("2910800").setCEP("44001000"))
                .setLogradouro("RUA TESTE").setNumero("100").setBairro("CENTRO"));
        final var prestador = new NFSeSefinNacionalInfoPrestador()
                .setCNPJ("59252217000131")
                .setRegimeTributario(new NFSeSefinNacionalRegTrib()
                        .setOpSimplesNacional(NFSeSefinNacionalRegimeTributarioSituacaoSimplesNacional.NAO_OPTANTE)
                        .setRegimeEspecialTributacao(NFSeSefinNacionalRegimeTributarioRegimeEspecialTributacao.NENHUM));
        final var dps = new NFSeSefinNacionalDPS().setInfDPS(new NFSeSefinNacionalInfDPS()
                .setTipoAmbiente(NFSeSefinNacionalTipoAmbiente.HOMOLOGACAO)
                .setDataHoraEmissao(ZonedDateTime.of(2026, 12, 14, 10, 0, 0, 0, ZoneId.of("-03:00")))
                .setVersaoApp("teste-nt009-ajuste")
                .setSerie("1")
                .setNumeroDPS(90021)
                .setDataInicioPrestacaoServico(LocalDate.of(2026, 12, 14))
                .setTipoEmitente(NFSeSefinNacionalInfDPSTipoEmitente.PRESTADOR)
                .setCodigoMunicipioEmissao("2910800")
                .setPrestador(prestador)
                .setTomador(tomador)
                .setIndDest(NFSeSefinNacionalInfoIBSCBSIndDest.TOMADOR)
                .setServicoPrestado(new NFSeSefinNacionalServ()
                        .setLocalPrestacao(new NFSeSefinNacionalLocPrest().setCodigoMunicipio("2910800"))
                        .setCServ(new NFSeSefinNacionalCServ()
                                .setCodigoNacionalTributacaoISSQN("010701")
                                .setDescricaoServico("Servico de teste")
                                .setCodigoNBS("114061100")))
                .setValores(new NFSeSefinNacionalInfoValores()
                        .setValoresServicoPrestado(new NFSeSefinNacionalVServPrest().setValorServicos(new BigDecimal("100.00")))
                        .setTributos(new NFSeSefinNacionalInfoTributacao()
                                .setTributosMunicipais(new NFSeSefinNacionalTribMunicipal()
                                        .setTributacaoISSQN(NFSeSefinNacionalTribMunicipalTributacaoISSQN.OPERACAO_TRIBUTAVEL)
                                        .setTipoRetencaoISSQN(NFSeSefinNacionalTribMunicipalTipoRetencaoISSQN.NAO_RETIDO))
                                .setTotalTributos(new NFSeSefinNacionalTribTotal().setIndicadorValorTotalTributos("0"))))
                .setInfoIBSCBS(new NFSeSefinNacionalInfoIBSCBS()
                        .setIndFinal(false)
                        .setcIndOp("100301")
                        .setValores(new NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS()
                                .setTrib(new NFSeSefinNacionalInfoIBSCBSInfoTributos()
                                        .setCST("000")
                                        .setcClassTrib("000001")))));
        dps.getInfDPS().setId(NFSeUtils.gerarDPSId(dps));
        return dps;
    }

    private static List<String> errosXsd(final String xml) throws Exception {
        final var xsd = NFSeSefinNacionalAjusteNT009Test.class.getClassLoader().getResource(WSSefinNFSe.XSD_DPS).toURI().toString();
        // ds:Signature é minOccurs=0 no TCDPS: a DPS sem assinatura não gera erro, então nenhum é descartado
        return new NFSeXmlValidator(new StreamSource(xsd)).validateAndGetErrors(xml).getLeft();
    }
}
