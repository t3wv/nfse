package io.github.t3wv.nfse.nacional.transformers;

import io.github.t3wv.nfse.nacional.classes.nfsenacional.NFSeSefinNacionalInfoIBSCBSMeioPagamento;
import org.simpleframework.xml.transform.Transform;

public class NFSeSefinNacionalInfoIBSCBSMeioPagamentoTransformer implements Transform<NFSeSefinNacionalInfoIBSCBSMeioPagamento> {
    @Override
    public NFSeSefinNacionalInfoIBSCBSMeioPagamento read(String value) {
        return NFSeSefinNacionalInfoIBSCBSMeioPagamento.valueOfCodigo(value);
    }

    @Override
    public String write(NFSeSefinNacionalInfoIBSCBSMeioPagamento value) {
        return value.getCodigo();
    }
}
