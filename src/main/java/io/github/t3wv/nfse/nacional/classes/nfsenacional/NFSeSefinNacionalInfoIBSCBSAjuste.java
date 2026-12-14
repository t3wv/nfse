package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;

/**
 * Valores de IBS e de CBS das NFS-e de ajuste (gIBSCBSAjuste, NT SE/CGNFS-e 009 v1.02, item 2.2). Pelo Anexo VI,
 * informado só com tpNFSeDebito 01, 02, 03 ou 05 ou com tpNFSeCredito 05; nesses casos os totais de IBS e de CBS
 * da NFS-e são os valores daqui, e não os da Calculadora.
 */
@Root(name = "gIBSCBSAjuste")
public class NFSeSefinNacionalInfoIBSCBSAjuste {
    @Element(name = "vIBS")
    protected BigDecimal vIBS;
    @Element(name = "vCBS")
    protected BigDecimal vCBS;

    /**
     * @return valor do IBS a ser ajustado
     */
    public BigDecimal getvIBS() {
        return vIBS;
    }

    /**
     * @param vIBS valor do IBS a ser ajustado
     * @return NFSeSefinNacionalInfoIBSCBSAjuste
     */
    public NFSeSefinNacionalInfoIBSCBSAjuste setvIBS(BigDecimal vIBS) {
        this.vIBS = vIBS;
        return this;
    }

    /**
     * @return valor da CBS a ser ajustado
     */
    public BigDecimal getvCBS() {
        return vCBS;
    }

    /**
     * @param vCBS valor da CBS a ser ajustado
     * @return NFSeSefinNacionalInfoIBSCBSAjuste
     */
    public NFSeSefinNacionalInfoIBSCBSAjuste setvCBS(BigDecimal vCBS) {
        this.vCBS = vCBS;
        return this;
    }

    @Override
    public String toString() {
        return "NFSeSefinNacionalInfoIBSCBSAjuste{" +
                "vIBS=" + vIBS +
                ", vCBS=" + vCBS +
                '}';
    }
}
