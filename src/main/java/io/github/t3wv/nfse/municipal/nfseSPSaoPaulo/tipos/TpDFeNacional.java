package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

public class TpDFeNacional {

    @Element(name = "tipoChaveDFe")
    protected Integer tipoChaveDFe;
    @Element(name = "xTipoChaveDFe")
    protected String xTipoChaveDFe;
    @Element(name = "chaveDFe")
    protected String chaveDFe;

    public Integer getTipoChaveDFe() {
        return tipoChaveDFe;
    }

    public TpDFeNacional setTipoChaveDFe(Integer value) {
        this.tipoChaveDFe = value;
        return this;
    }

    public String getXTipoChaveDFe() {
        return xTipoChaveDFe;
    }

    public TpDFeNacional setXTipoChaveDFe(String value) {
        this.xTipoChaveDFe = value;
        return this;
    }

    public String getChaveDFe() {
        return chaveDFe;
    }

    public TpDFeNacional setChaveDFe(String value) {
        this.chaveDFe = value;
        return this;
    }

}
