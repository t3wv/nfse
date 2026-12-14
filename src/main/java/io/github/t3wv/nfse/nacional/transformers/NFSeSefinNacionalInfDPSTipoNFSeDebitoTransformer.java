package io.github.t3wv.nfse.nacional.transformers;

import io.github.t3wv.nfse.nacional.classes.nfsenacional.NFSeSefinNacionalInfDPSTipoNFSeDebito;
import org.simpleframework.xml.transform.Transform;

public class NFSeSefinNacionalInfDPSTipoNFSeDebitoTransformer implements Transform<NFSeSefinNacionalInfDPSTipoNFSeDebito> {
    @Override
    public NFSeSefinNacionalInfDPSTipoNFSeDebito read(String value) {
        return NFSeSefinNacionalInfDPSTipoNFSeDebito.valueOfCodigo(value);
    }

    @Override
    public String write(NFSeSefinNacionalInfDPSTipoNFSeDebito value) {
        return value.getCodigo();
    }
}
