package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import io.github.t3wv.nfse.utils.NFSePersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * A Sefin Nacional (ambGer = 2, Emissor Web) gera NFS-e 1.01 com os grupos {@code IBSCBS/valores/uf}, {@code mun} e
 * {@code fed} vazios quando não há alíquota de IBS/CBS (ex.: CST 410), embora o XSD exija pIBSUF, pAliqEfetUF etc.
 * Essas notas chegam pela distribuição por NSU e precisam ser lidas.
 */
class NFSeSefinNacionalIBSCBSAliquotasVaziasTest {

    private static final String XML_ALIQUOTAS_VAZIAS = NFSeSefinNacionalNFSeFixtures.XML_COMPLETA
            .replaceFirst("(?s)<uf>.*?</fed>", "<uf/><mun/><fed/>");

    @Test
    void deveLerNFSeComGruposDeAliquotaIBSCBSVazios() throws Exception {
        Assertions.assertTrue(XML_ALIQUOTAS_VAZIAS.contains("<uf/><mun/><fed/>"), "fixture sem o grupo uf/mun/fed esperado");

        final var nfse = new NFSePersister().read(NFSeSefinNacionalNFSe.class, XML_ALIQUOTAS_VAZIAS);
        final var valores = nfse.getInfNFSe().getIbsCbs().getValores();

        Assertions.assertNotNull(valores.getUf());
        Assertions.assertNull(valores.getUf().getpIBSUF());
        Assertions.assertNull(valores.getUf().getpAliqEfetUF());
        Assertions.assertNotNull(valores.getMun());
        Assertions.assertNull(valores.getMun().getpIBSMun());
        Assertions.assertNull(valores.getMun().getpAliqEfetMun());
        Assertions.assertNotNull(valores.getFed());
        Assertions.assertNull(valores.getFed().getpCBS());
        Assertions.assertNull(valores.getFed().getpAliqEfetCBS());
    }
}
