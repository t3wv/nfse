package io.github.t3wv.nfse.nacional.transformers;

import io.github.t3wv.nfse.nacional.classes.nfsenacional.NFSeSefinNacionalInfoIBSCBSTipoChaveDFe;
import org.simpleframework.xml.transform.Transform;

public class NFSeSefinNacionalInfoIBSCBSTipoChaveDFeTransformer implements Transform<NFSeSefinNacionalInfoIBSCBSTipoChaveDFe>{
    @Override
    public NFSeSefinNacionalInfoIBSCBSTipoChaveDFe read(String value) {
        return NFSeSefinNacionalInfoIBSCBSTipoChaveDFe.valueOfCodigo(value);
    }

    @Override
    public String write(NFSeSefinNacionalInfoIBSCBSTipoChaveDFe value) {
        return value.getCodigo();
    }
}

