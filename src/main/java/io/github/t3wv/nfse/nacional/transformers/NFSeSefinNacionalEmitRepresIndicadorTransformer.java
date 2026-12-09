package io.github.t3wv.nfse.nacional.transformers;

import io.github.t3wv.nfse.nacional.classes.nfsenacional.NFSeSefinNacionalEmitRepresIndicador;
import org.simpleframework.xml.transform.Transform;

public class NFSeSefinNacionalEmitRepresIndicadorTransformer implements Transform<NFSeSefinNacionalEmitRepresIndicador> {
    @Override
    public NFSeSefinNacionalEmitRepresIndicador read(String value) {
        return NFSeSefinNacionalEmitRepresIndicador.valueOfCodigo(value);
    }

    @Override
    public String write(NFSeSefinNacionalEmitRepresIndicador value) {
        return value.getCodigo();
    }
}
