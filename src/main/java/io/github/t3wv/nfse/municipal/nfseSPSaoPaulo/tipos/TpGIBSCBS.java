package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

public class TpGIBSCBS {

    @Element(name = "cClassTrib")
    protected String cClassTrib;
    @Element(name = "gTribRegular", required = false)
    protected TpGTribRegular gTribRegular;
    @Element(name = "gEstornoCred", required = false)
    protected TpGEstornoCred gEstornoCred;

    public String getCClassTrib() {
        return cClassTrib;
    }

    public TpGIBSCBS setCClassTrib(String value) {
        this.cClassTrib = value;
        return this;
    }

    public TpGTribRegular getGTribRegular() {
        return gTribRegular;
    }

    public void setGTribRegular(TpGTribRegular value) {
        this.gTribRegular = value;
    }

    public TpGEstornoCred getGEstornoCred() {
        return gEstornoCred;
    }

    public TpGIBSCBS setGEstornoCred(TpGEstornoCred value) {
        this.gEstornoCred = value;
        return this;
    }

}
