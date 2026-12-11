package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo;

import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.requests.NFSeSPSaoPauloSoapEnvelope;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos.TpDFeNacional;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos.TpPgtoVinc;
import io.github.t3wv.nfse.utils.NFSePersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.StringWriter;

class TpCamposObrigatoriosIntegerTest {

    @Test
    void campoObrigatorioNaoInformadoFalhaNaSerializacao() {
        Assertions.assertThrows(Exception.class, () -> new NFSePersister().write(new TpPgtoVinc(), new StringWriter()));
        Assertions.assertThrows(Exception.class, () -> new NFSePersister().write(new TpDFeNacional(), new StringWriter()));
    }

    @Test
    void envelopeSemRespostaConhecidaLancaExcecao() throws Exception {
        final var xml = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\"><soap:Body><soap:Fault><faultstring>erro</faultstring></soap:Fault></soap:Body></soap:Envelope>";
        final var envelope = new NFSePersister(false).read(NFSeSPSaoPauloSoapEnvelope.class, xml);
        Assertions.assertThrows(Exception.class, envelope::getResponse);
    }
}
