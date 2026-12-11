package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

public class TpDocFiscalOutro {
    @Element(name = "cMunDocFiscal")
    protected Integer cMunDocFiscal;
    @Element(name = "nDocFiscal")
    protected String nDocFiscal;
    @Element(name = "xDocFiscal")
    protected String xDocFiscal;

    public Integer getCMunDocFiscal() {
        return cMunDocFiscal;
    }

    public TpDocFiscalOutro setCMunDocFiscal(Integer value) {
        this.cMunDocFiscal = value;
        return this;
    }

    public String getNDocFiscal() {
        return nDocFiscal;
    }

    public TpDocFiscalOutro setNDocFiscal(String value) {
        this.nDocFiscal = value;
        return this;
    }

    public String getXDocFiscal() {
        return xDocFiscal;
    }

    public TpDocFiscalOutro setXDocFiscal(String value) {
        this.xDocFiscal = value;
        return this;
    }

}
