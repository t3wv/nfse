package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

import java.math.BigDecimal;

public class TpGEstornoCred {

    @Element(name = "vIBSEstCred")
    protected BigDecimal vIBSEstCred;

    @Element(name = "vCBSEstCred")
    protected BigDecimal vCBSEstCred;

    public BigDecimal getVIBSEstCred() {
        return vIBSEstCred;
    }

    public TpGEstornoCred setVIBSEstCred(BigDecimal value) {
        this.vIBSEstCred = value;
        return this;
    }

    public BigDecimal getVCBSEstCred() {
        return vCBSEstCred;
    }

    public TpGEstornoCred setVCBSEstCred(BigDecimal value) {
        this.vCBSEstCred = value;
        return this;
    }
}
