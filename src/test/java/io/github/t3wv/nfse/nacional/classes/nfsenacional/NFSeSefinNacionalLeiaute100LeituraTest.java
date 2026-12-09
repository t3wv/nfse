package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import io.github.t3wv.nfse.nacional.WSSefinNFSe;
import io.github.t3wv.nfse.utils.NFSePersister;
import io.github.t3wv.nfse.utils.NFSeXmlValidator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.xml.transform.stream.StreamSource;
import java.time.LocalDate;

/**
 * Leitura de NFS-e do leiaute 1.00 (ex.: notas antigas de municípios conveniados entregues na distribuição por NSU) com o
 * modelo do leiaute atual: nomes antigos aceitos via {@code @ElementUnion} e grupos sem equivalente a partir do 1.01 em campos
 * opcionais. A escrita continua no leiaute atual.
 */
class NFSeSefinNacionalLeiaute100LeituraTest {

    private static final String ATV_EVENTO_1_00 = """
            <atvEvento>
                <desc>Evento Não Informado</desc>
                <dtIni>2022-12-09</dtIni>
                <dtFim>2022-12-10</dtFim>
                <id>00</id>
            </atvEvento>""";

    /**
     * NFS-e mínima reescrita no leiaute 1.00, com todos os grupos que mudaram de nome ou de lugar, ou que deixaram de existir, no 1.01.
     */
    private static final String XML_1_00 = NFSeSefinNacionalNFSeFixtures.XML_MINIMA
            .replace("versao=\"1.02\"", "versao=\"1.00\"")
            .replace("<vLiq>1500.00</vLiq>", "<vLiq>1500.00</vLiq><xOutInf>Chave de acesso no Ambiente de Dados Nacional.</xOutInf>")
            .replace("</cServ>", "</cServ>" + """
                    <lsadppu><categ>1</categ><objeto>3</objeto><extensao>10</extensao><nPostes>2</nPostes></lsadppu>
                    <obra>
                        <end>
                            <cEndPost>10001</cEndPost>
                            <xLgr>FIFTH AVENUE</xLgr>
                            <nro>100</nro>
                            <xBairro>MANHATTAN</xBairro>
                            <xCidade>NEW YORK</xCidade>
                            <xEstProvReg>NY</xEstProvReg>
                        </end>
                    </obra>""" + ATV_EVENTO_1_00 + """
                    <explRod><categVeic>01</categVeic><nEixos>2</nEixos><rodagem>1</rodagem><sentido>90</sentido><placa>ABC1234</placa><codAcessoPed>123</codAcessoPed><codContrato>456</codContrato></explRod>""")
            .replace("<tpRetISSQN>1</tpRetISSQN>", "<BM><tpBM>3</tpBM><nBM>35057080001</nBM><pRedBCBM>10.00</pRedBCBM></BM><tpRetISSQN>1</tpRetISSQN>");

    @Test
    void deveLerNFSeDoLeiaute100() throws Exception {
        final var nfse = new NFSePersister().read(NFSeSefinNacionalNFSe.class, XML_1_00);
        Assertions.assertEquals("1.00", nfse.getVersao());

        final var infNFSe = nfse.getInfNFSe();
        Assertions.assertEquals("Chave de acesso no Ambiente de Dados Nacional.", infNFSe.getInformacoesUsoAdministracaoTributaria());
        Assertions.assertEquals("Chave de acesso no Ambiente de Dados Nacional.", infNFSe.getValores().getXOutInfLeiaute100());

        final var servico = infNFSe.getDPS().getInfDPS().getServicoPrestado();
        final var evento = servico.getEvento();
        Assertions.assertEquals("Evento Não Informado", evento.getDescricao());
        Assertions.assertEquals("00", evento.getId());
        Assertions.assertEquals(LocalDate.of(2022, 12, 9), evento.getDataInicio());
        Assertions.assertEquals(LocalDate.of(2022, 12, 10), evento.getDataFim());

        final var enderecoObra = servico.getObra().getEndereco();
        Assertions.assertEquals("FIFTH AVENUE", enderecoObra.getXLgr());
        Assertions.assertEquals("10001", enderecoObra.getEnderecoExterior().getCodigoPostal());
        Assertions.assertEquals("NEW YORK", enderecoObra.getEnderecoExterior().getCidade());
        Assertions.assertEquals("NY", enderecoObra.getEnderecoExterior().getEstadoProvinciaRegiao());

        final var locacao = servico.getLocacaoSublocacao();
        Assertions.assertEquals("1", locacao.getCategoria());
        Assertions.assertEquals("3", locacao.getObjeto());
        Assertions.assertEquals("10", locacao.getExtensao());
        Assertions.assertEquals("2", locacao.getNumeroPostes());

        final var pedagio = servico.getExploracaoRodoviaria();
        Assertions.assertEquals("01", pedagio.getCategoriaVeiculo());
        Assertions.assertEquals("2", pedagio.getNumeroEixos());
        Assertions.assertEquals("1", pedagio.getRodagem());
        Assertions.assertEquals("90", pedagio.getSentido());
        Assertions.assertEquals("ABC1234", pedagio.getPlaca());
        Assertions.assertEquals("123", pedagio.getCodigoAcessoPedagio());
        Assertions.assertEquals("456", pedagio.getCodigoContrato());

        final var beneficio = infNFSe.getDPS().getInfDPS().getValores().getTributos().getTributosMunicipais().getBeneficioMunicipal();
        Assertions.assertEquals("3", beneficio.getTipoBeneficioLeiaute100());
        Assertions.assertEquals("35057080001", beneficio.getNumeroBeneficio());
    }

    @Test
    void deveEscreverAtvEventoLidoDoLeiaute100ComOsNomesAtuais() throws Exception {
        // só o atvEvento no formato 1.00; o resto é a fixture completa, válida no leiaute atual (a mínima não tem indDest)
        final var xml = NFSeSefinNacionalNFSeFixtures.XML_COMPLETA.replace("</obra>", "</obra>" + ATV_EVENTO_1_00);
        Assertions.assertTrue(xml.contains("<desc>"), "fixture sem o ponto de inserção esperado");
        final var dps = new NFSePersister().read(NFSeSefinNacionalNFSe.class, xml).getInfNFSe().getDPS();

        final var dpsXml = dps.toXml();
        Assertions.assertTrue(dpsXml.contains("<xNome>Evento Não Informado</xNome>"), dpsXml);
        Assertions.assertTrue(dpsXml.contains("<idAtvEvt>00</idAtvEvt>"), dpsXml);
        Assertions.assertFalse(dpsXml.contains("<desc>"), dpsXml);
        Assertions.assertFalse(dpsXml.contains("<id>"), dpsXml);

        final var validador = new NFSeXmlValidator(new StreamSource(getClass().getClassLoader().getResource(WSSefinNFSe.XSD_DPS).toURI().toString()));
        final var erros = validador.validateAndGetErrors(dpsXml).getLeft();
        Assertions.assertTrue(erros.isEmpty(), String.join("; ", erros));
    }

    @Test
    void naoDeveEscreverCamposDoLeiaute100NaEmissao() throws Exception {
        final var dpsXml = new NFSePersister().read(NFSeSefinNacionalNFSe.class, NFSeSefinNacionalNFSeFixtures.XML_COMPLETA).getInfNFSe().getDPS().toXml();
        // cEndPost/xCidade/xEstProvReg não entram na lista porque são válidos dentro de endExt a partir do 1.01
        for (final var elemento : new String[]{"<lsadppu>", "<explRod>", "<tpBM>", "<desc>"}) {
            Assertions.assertFalse(dpsXml.contains(elemento), elemento);
        }
    }
}
