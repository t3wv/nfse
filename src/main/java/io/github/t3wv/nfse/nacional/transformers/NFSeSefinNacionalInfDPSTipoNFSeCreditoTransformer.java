package io.github.t3wv.nfse.nacional.transformers;

import io.github.t3wv.nfse.nacional.classes.nfsenacional.NFSeSefinNacionalInfDPSTipoNFSeCredito;
import org.simpleframework.xml.transform.Transform;

public class NFSeSefinNacionalInfDPSTipoNFSeCreditoTransformer implements Transform<NFSeSefinNacionalInfDPSTipoNFSeCredito> {
    @Override
    public NFSeSefinNacionalInfDPSTipoNFSeCredito read(String value) {
        return NFSeSefinNacionalInfDPSTipoNFSeCredito.valueOfCodigo(value);
    }

    @Override
    public String write(NFSeSefinNacionalInfDPSTipoNFSeCredito value) {
        return value.getCodigo();
    }
}
