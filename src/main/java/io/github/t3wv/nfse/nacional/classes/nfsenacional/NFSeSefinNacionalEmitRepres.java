package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * Representante do emitente da NFS-e (TCEmitRepres, leiaute 1.02 / NT SE/CGNFS-e 009).
 * Gerado pela Sefin Nacional na NFS-e e no evento quando a emissão é feita por representação.
 */
@Root(name = "emitRepres")
public class NFSeSefinNacionalEmitRepres {
    @Element(name = "indRepresentacao")
    protected NFSeSefinNacionalEmitRepresIndicador indicadorRepresentacao;
    @Element(name = "CNPJ", required = false)
    protected String cnpj;
    @Element(name = "CPF", required = false)
    protected String cpf;

    /**
     * @return Indicador da representação do emitente
     */
    public NFSeSefinNacionalEmitRepresIndicador getIndicadorRepresentacao() {
        return indicadorRepresentacao;
    }

    public NFSeSefinNacionalEmitRepres setIndicadorRepresentacao(NFSeSefinNacionalEmitRepresIndicador indicadorRepresentacao) {
        this.indicadorRepresentacao = indicadorRepresentacao;
        return this;
    }

    /**
     * @return CNPJ do representante, quando pessoa jurídica
     */
    public String getCNPJ() {
        return cnpj;
    }

    public NFSeSefinNacionalEmitRepres setCNPJ(String cnpj) {
        this.cnpj = cnpj;
        return this;
    }

    /**
     * @return CPF do representante, quando pessoa física
     */
    public String getCPF() {
        return cpf;
    }

    public NFSeSefinNacionalEmitRepres setCPF(String cpf) {
        this.cpf = cpf;
        return this;
    }

    @Override
    public String toString() {
        return "NFSeSefinNacionalEmitRepres{" +
                "indicadorRepresentacao=" + indicadorRepresentacao +
                ", cnpj='" + cnpj + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}
