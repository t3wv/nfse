package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;

/**
 * Estorno de créditos do IBS e da CBS (gEstornoCred, Anexo VI da NT SE/CGNFS-e 009 v1.02). A obrigatoriedade ou a
 * vedação segue o indicador ind_gEstornoCred da tabela de cClassTrib (ex.: doação com anulação de crédito, 410026).
 */
@Root(name = "gEstornoCred")
public class NFSeSefinNacionalInfoIBSCBSEstornoCredito {
    @Element(name = "vIBSEstCred")
    protected BigDecimal vIBSEstCred;
    @Element(name = "vCBSEstCred")
    protected BigDecimal vCBSEstCred;

    /**
     * @return valor do IBS a ser estornado
     */
    public BigDecimal getvIBSEstCred() {
        return vIBSEstCred;
    }

    public NFSeSefinNacionalInfoIBSCBSEstornoCredito setvIBSEstCred(BigDecimal vIBSEstCred) {
        this.vIBSEstCred = vIBSEstCred;
        return this;
    }

    /**
     * @return valor da CBS a ser estornado
     */
    public BigDecimal getvCBSEstCred() {
        return vCBSEstCred;
    }

    public NFSeSefinNacionalInfoIBSCBSEstornoCredito setvCBSEstCred(BigDecimal vCBSEstCred) {
        this.vCBSEstCred = vCBSEstCred;
        return this;
    }

    @Override
    public String toString() {
        return "NFSeSefinNacionalInfoIBSCBSEstornoCredito{" +
                "vIBSEstCred=" + vIBSEstCred +
                ", vCBSEstCred=" + vCBSEstCred +
                '}';
    }
}
