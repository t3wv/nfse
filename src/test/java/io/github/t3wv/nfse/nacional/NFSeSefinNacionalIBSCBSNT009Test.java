package io.github.t3wv.nfse.nacional;

import io.github.t3wv.nfse.nacional.classes.nfsenacional.*;
import io.github.t3wv.nfse.utils.NFSePersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static io.github.t3wv.nfse.nacional.NFSeSefinNacionalAjusteNT009Test.dpsRegular;
import static io.github.t3wv.nfse.nacional.NFSeSefinNacionalAjusteNT009Test.errosXsd;

/**
 * Campos do grupo IBSCBS da NT SE/CGNFS-e 009 v1.02 (Anexo VI) que o XSD 1.02 de 08/12/2026 ainda não tem: indZFMALC,
 * indDoacao, gEstornoCred, gPagAntecipado e gPgtoVinc. A posição segue o Anexo VI e deve ser conferida quando o XSD sair.
 */
public class NFSeSefinNacionalIBSCBSNT009Test {

    @Test
    public void dpsSemOsCamposNovosContinuaValidaNoXsdAtual() throws Exception {
        final var xml = dpsRegular().toXml();

        Assertions.assertEquals(List.of(), errosXsd(xml));
        for (final var campo : List.of("indZFMALC", "indDoacao", "gEstornoCred", "gPagAntecipado", "gPgtoVinc")) {
            Assertions.assertFalse(xml.contains(campo), campo);
        }
    }

    @Test
    public void indZFMALCDepoisDoCIndOpEIndDoacaoDepoisDoTpEnteGov() throws Exception {
        final var dps = dpsRegular();
        dps.getInfDPS().getInfoIBSCBS()
                .setIndZFMALC(true)
                .setTpEnteGov(NFSeSefinNacionalInfoIBSCBSTpEnteGov.values()[0])
                .setIndDoacao(true);
        final var xml = dps.toXml();

        Assertions.assertTrue(xml.contains("<cIndOp>100301</cIndOp><indZFMALC>1</indZFMALC>"), xml);
        Assertions.assertTrue(xml.contains("</tpEnteGov><indDoacao>1</indDoacao>"), xml);
    }

    @Test
    public void estornoEPagamentoAntecipadoFicamNoGIBSCBSDepoisDoGDif() throws Exception {
        final var dps = dpsRegular();
        dps.getInfDPS().getInfoIBSCBS().getValores().getTrib().setgIBSCBS(new NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS()
                .setgDif(new NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBSGDif()
                        .setpDifUF(new BigDecimal("10.00")).setpDifMun(new BigDecimal("10.00")).setpDifCBS(new BigDecimal("10.00")))
                .setgEstornoCred(new NFSeSefinNacionalInfoIBSCBSEstornoCredito()
                        .setvIBSEstCred(new BigDecimal("1.10")).setvCBSEstCred(new BigDecimal("2.20")))
                .setgPagAntecipado(List.of("29108002259252217000131000000000000126010000000001")));
        final var xml = dps.toXml();

        Assertions.assertTrue(xml.contains("</gDif><gEstornoCred><vIBSEstCred>1.10</vIBSEstCred><vCBSEstCred>2.20</vCBSEstCred></gEstornoCred>"
                + "<gPagAntecipado><refNFSe>29108002259252217000131000000000000126010000000001</refNFSe></gPagAntecipado></gIBSCBS>"), xml);
        Assertions.assertFalse(xml.contains("class="), xml);
    }

    @Test
    public void pagamentosVinculadosDepoisDosValoresDoIBSCBS() throws Exception {
        final var dps = dpsRegular();
        dps.getInfDPS().getInfoIBSCBS().setgPgtoVinc(List.of(
                new NFSeSefinNacionalInfoIBSCBSPagamentoVinculado()
                        .setnPag(1)
                        .setIdTransacao("E00000000202612141000ABCDEF123456")
                        .setTpMeioPgto(NFSeSefinNacionalInfoIBSCBSMeioPagamento.PIX_QRCODE_DINAMICO)
                        .setCNPJReceb("59252217000131")
                        .setCNPJBasePSP("00000000")));
        final var xml = dps.toXml();

        Assertions.assertTrue(xml.contains("</valores><gPgtoVinc><pgto><nPag>1</nPag><idTransacao>E00000000202612141000ABCDEF123456</idTransacao>"
                + "<tpMeioPgto>17</tpMeioPgto><CNPJReceb>59252217000131</CNPJReceb><CNPJBasePSP>00000000</CNPJBasePSP></pgto></gPgtoVinc></IBSCBS>"), xml);
        Assertions.assertFalse(xml.contains("class="), xml);

        final var lida = new NFSePersister().read(NFSeSefinNacionalDPS.class, xml);
        final var pgto = lida.getInfDPS().getInfoIBSCBS().getgPgtoVinc().get(0);
        Assertions.assertEquals(NFSeSefinNacionalInfoIBSCBSMeioPagamento.PIX_QRCODE_DINAMICO, pgto.getTpMeioPgto());
        Assertions.assertEquals(1, pgto.getnPag());
    }
}
