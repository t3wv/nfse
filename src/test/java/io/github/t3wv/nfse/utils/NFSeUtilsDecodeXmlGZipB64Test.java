package io.github.t3wv.nfse.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPOutputStream;

class NFSeUtilsDecodeXmlGZipB64Test {

    @Test
    void deveManterAsQuebrasDeLinhaDoXml() throws Exception {
        // as quebras do xDescServ fazem parte do conteudo assinado
        final var xml = "<xDescServ>Filme: Á\r\n\nSalas: 01</xDescServ>\n<SignatureValue>AAA\nBBB</SignatureValue>";
        final var saida = new ByteArrayOutputStream();
        try (final var gzip = new GZIPOutputStream(saida)) {
            gzip.write(xml.getBytes(StandardCharsets.UTF_8));
        }
        Assertions.assertEquals(xml, NFSeUtils.decodeXmlGZipB64(Base64.getEncoder().encodeToString(saida.toByteArray())));
    }
}
