
package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.*;

import java.math.BigDecimal;

@Root(name = "BeneficioMunicipal")
public class NFSeSefinNacionalBeneficioMunicipal {

    /**
     * Leiaute 1.00: tipo do benefício municipal (1 - Alíquota Diferenciada; 2 - Redução da BC; 3 - Isenção). Não existe no
     * 1.01 e não deve ser usado na emissão.
     */
    @Element(name = "tpBM", required = false)
    protected String tipoBeneficioLeiaute100;

    @Element(name = "nBM")
    protected String numeroBeneficio;
    @Element(name = "vRedBCBM", required = false)
    protected BigDecimal valorReducaoBaseCalculoBeneficioMunicipal;
    @Element(name = "pRedBCBM", required = false)
    protected BigDecimal percentualReducaoBaseCalculoBeneficioMunicipal;

    /**
     * @return Tipo do benefício municipal no leiaute 1.00 (1 - Alíquota Diferenciada; 2 - Redução da BC; 3 - Isenção), ou
     * null em NFS-e do leiaute 1.01
     */
    public String getTipoBeneficioLeiaute100() {
        return tipoBeneficioLeiaute100;
    }

    /**
     * Somente leiaute 1.00. Não usar na emissão.
     */
    public NFSeSefinNacionalBeneficioMunicipal setTipoBeneficioLeiaute100(String tipoBeneficioLeiaute100) {
        this.tipoBeneficioLeiaute100 = tipoBeneficioLeiaute100;
        return this;
    }

    /**
     * Identificador do benefício municipal parametrizado pelo município.
     * @return numeroBeneficio
     */
    public String getNumeroBeneficio() {
        return numeroBeneficio;
    }

    /**
     * Identificador do benefício municipal parametrizado pelo município.
     *
     * @param numeroBeneficio numeroBeneficio
     */
    public NFSeSefinNacionalBeneficioMunicipal setNumeroBeneficio(String numeroBeneficio) {
        this.numeroBeneficio = numeroBeneficio;
        return this;
    }

    /**
     * Valor monetário informado pelo emitente para redução da base de cálculo (BC) do ISSQN devido a um Benefício Municipal (BM)
     * @return valorReducaoBaseCalculoBeneficioMunicipal
     */
    public BigDecimal getValorReducaoBaseCalculoBeneficioMunicipal() {
        return valorReducaoBaseCalculoBeneficioMunicipal;
    }

    /**
     * Valor monetário informado pelo emitente para redução da base de cálculo (BC) do ISSQN devido a um Benefício Municipal (BM)
     *
     * @param valorReducaoBaseCalculoBeneficioMunicipal valorReducaoBaseCalculoBeneficioMunicipal
     */
    public NFSeSefinNacionalBeneficioMunicipal setValorReducaoBaseCalculoBeneficioMunicipal(BigDecimal valorReducaoBaseCalculoBeneficioMunicipal) {
        this.valorReducaoBaseCalculoBeneficioMunicipal = valorReducaoBaseCalculoBeneficioMunicipal;
        return this;
    }

    /**
     * Valor percentual informado pelo emitente para redução da base de cálculo (BC) do ISSQN devido a um Benefício Municipal (BM)
     * @return percentualReducaoBaseCalculoBeneficioMunicipal
     */
    public BigDecimal getPercentualReducaoBaseCalculoBeneficioMunicipal() {
        return percentualReducaoBaseCalculoBeneficioMunicipal;
    }

    /**
     * Valor percentual informado pelo emitente para redução da base de cálculo (BC) do ISSQN devido a um Benefício Municipal (BM)
     *
     * @param percentualReducaoBaseCalculoBeneficioMunicipal percentualReducaoBaseCalculoBeneficioMunicipal
     */
    public NFSeSefinNacionalBeneficioMunicipal setPercentualReducaoBaseCalculoBeneficioMunicipal(BigDecimal percentualReducaoBaseCalculoBeneficioMunicipal) {
        this.percentualReducaoBaseCalculoBeneficioMunicipal = percentualReducaoBaseCalculoBeneficioMunicipal;
        return this;
    }

}
