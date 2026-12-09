package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import io.github.t3wv.nfse.utils.NFSePersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * A Sefin Nacional gera NFS-e de substituição com {@code cStat = 101}, código ausente da enumeração TStat do XSD.
 * Essas notas chegam pela distribuição por NSU e precisam ser lidas.
 */
class NFSeSefinNacionalInfNFSeSituacaoTest {

    @Test
    void deveLerNFSeDeSubstituicaoComCStat101() throws Exception {
        final String xml = NFSeSefinNacionalNFSeFixtures.XML_COMPLETA.replaceFirst("<cStat>100</cStat>", "<cStat>101</cStat>");
        Assertions.assertTrue(xml.contains("<cStat>101</cStat>"), "fixture sem cStat 100 para substituir");

        final var nfse = new NFSePersister().read(NFSeSefinNacionalNFSe.class, xml);

        Assertions.assertEquals(NFSeSefinNacionalInfNFSeSituacao.SUBSTITUICAO, nfse.getInfNFSe().getSituacao());
        Assertions.assertEquals("NFS-e de Substituição Gerada", nfse.getInfNFSe().getSituacao().getDescricao());
    }

    @Test
    void deveConverterCodigo101() {
        Assertions.assertEquals(NFSeSefinNacionalInfNFSeSituacao.SUBSTITUICAO, NFSeSefinNacionalInfNFSeSituacao.valueOfCodigo("101"));
    }
}
