
package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.*;

import java.math.BigDecimal;

@Root(name = "ValoresNFSe")
public class NFSeSefinNacionalValoresNFSe {
    // Leiaute 1.01, substituído no 1.02 (NT 009); mantido só para ler NFS-e/DPS 1.01 recebidas (ex.: distribuição do ADN).
    @Element(name = "vCalcDR", required = false)
    protected BigDecimal vCalcDR;
    @Element(name = "vCalcAjusteBCISSQN", required = false)
    protected BigDecimal vCalcAjusteBCISSQN;

    @Element(name = "tpBM", required = false)
    protected NFSeSefinNacionalValoresNFSeTipoBeneficioMunicipal tpBM;
    @Element(name = "vCalcBM", required = false)
    protected BigDecimal vCalcBM;
    @Element(name = "vBC", required = false)
    protected BigDecimal vbc;
    @Element(name = "pAliqAplic", required = false)
    protected BigDecimal pAliqAplic;
    @Element(name = "vISSQN", required = false)
    protected BigDecimal vissqn;
    @Element(name = "vTotalRet", required = false)
    protected BigDecimal vTotalRet;
    @Element(name = "vLiq")
    protected BigDecimal vLiq;
    /**
     * Uso da Administração Tributária Municipal. Só existe aqui no leiaute 1.00; a partir do 1.01 o campo fica em
     * {@link NFSeSefinNacionalInfNFSe}. Somente leitura.
     */
    @Deprecated
    @Element(name = "xOutInf", required = false)
    protected String xOutInf;


    /**
     * Valor calculado do ajuste da base de cálculo do ISSQN (NT SE/CGNFS-e 009; substitui o vCalcDR)
     */
    public BigDecimal getVCalcAjusteBCISSQN() {
        return vCalcAjusteBCISSQN;
    }

    public NFSeSefinNacionalValoresNFSe setVCalcAjusteBCISSQN(BigDecimal value) {
        this.vCalcAjusteBCISSQN = value;
        return this;
    }

    /**
     * Valor calculado da dedução/redução da base de cálculo, só em NFS-e do leiaute 1.01; no 1.02 veja
     * {@link #getVCalcAjusteBCISSQN()}
     */
    public BigDecimal getVCalcDR() {
        return vCalcDR;
    }

    public NFSeSefinNacionalValoresNFSeTipoBeneficioMunicipal getTpBM() {
        return tpBM;
    }

    public NFSeSefinNacionalValoresNFSe setTpBM(NFSeSefinNacionalValoresNFSeTipoBeneficioMunicipal value) {
        this.tpBM = value;
        return this;
    }

    public BigDecimal getVCalcBM() {
        return vCalcBM;
    }

    public NFSeSefinNacionalValoresNFSe setVCalcBM(BigDecimal value) {
        this.vCalcBM = value;
        return this;
    }

    public BigDecimal getVBC() {
        return vbc;
    }

    public NFSeSefinNacionalValoresNFSe setVBC(BigDecimal value) {
        this.vbc = value;
        return this;
    }

    public BigDecimal getPAliqAplic() {
        return pAliqAplic;
    }

    public NFSeSefinNacionalValoresNFSe setPAliqAplic(BigDecimal value) {
        this.pAliqAplic = value;
        return this;
    }

    public BigDecimal getVISSQN() {
        return vissqn;
    }

    public NFSeSefinNacionalValoresNFSe setVISSQN(BigDecimal value) {
        this.vissqn = value;
        return this;
    }

    public BigDecimal getVTotalRet() {
        return vTotalRet;
    }

    public NFSeSefinNacionalValoresNFSe setVTotalRet(BigDecimal value) {
        this.vTotalRet = value;
        return this;
    }

    public BigDecimal getVLiq() {
        return vLiq;
    }

    public NFSeSefinNacionalValoresNFSe setVLiq(BigDecimal value) {
        this.vLiq = value;
        return this;
    }

    /**
     * @return Informações de uso da Administração Tributária Municipal, só preenchido em NFS-e do leiaute 1.00. Prefira
     * {@link NFSeSefinNacionalInfNFSe#getInformacoesUsoAdministracaoTributaria()}, que já considera os dois leiautes.
     */
    @Deprecated
    public String getXOutInfLeiaute100() {
        return xOutInf;
    }

}
