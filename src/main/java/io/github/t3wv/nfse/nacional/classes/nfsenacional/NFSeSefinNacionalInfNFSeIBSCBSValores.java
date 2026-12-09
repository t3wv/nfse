package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;

import java.math.BigDecimal;

public class NFSeSefinNacionalInfNFSeIBSCBSValores {
    @Element(name = "vBC", required = false)
    private BigDecimal vBC;

    // Leiaute 1.01, substituído no 1.02 (NT 009); mantido só para ler NFS-e/DPS 1.01 recebidas (ex.: distribuição do ADN).
    @Element(name = "vCalcReeRepRes", required = false)
    private BigDecimal vCalcReeRepRes;

    @Element(name = "vCalcAjusteBCLocImoveis", required = false)
    private BigDecimal vCalcAjusteBCLocImoveis;

    @Element(name = "vCalcAjusteBCIBSCBS", required = false)
    private BigDecimal vCalcAjusteBCIBSCBS;

    @Element(name = "vReceitaBrutaSN", required = false)
    private BigDecimal vReceitaBrutaSN;

    // a Sefin pode omitir ou gerar vazios os grupos uf/mun/fed quando não há alíquota (ex.: CST 410), apesar do XSD
    @Element(name = "uf", required = false)
    private NFSeSefinNacionalInfNFSeIBSCBSValoresUF uf;

    @Element(name = "mun", required = false)
    private NFSeSefinNacionalInfNFSeIBSCBSValoresMun mun;

    @Element(name = "fed", required = false)
    private NFSeSefinNacionalInfNFSeIBSCBSValoresFed fed;

    public BigDecimal getvBC() {
        return vBC;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValores setvBC(BigDecimal vBC) {
        this.vBC = vBC;
        return this;
    }

    /**
     * Valor calculado do ajuste da base de cálculo do IBS/CBS na locação de imóveis (NT SE/CGNFS-e 009)
     */
    public BigDecimal getvCalcAjusteBCLocImoveis() {
        return vCalcAjusteBCLocImoveis;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValores setvCalcAjusteBCLocImoveis(BigDecimal vCalcAjusteBCLocImoveis) {
        this.vCalcAjusteBCLocImoveis = vCalcAjusteBCLocImoveis;
        return this;
    }

    /**
     * Valor calculado do ajuste da base de cálculo do IBS/CBS por documentos (NT SE/CGNFS-e 009; substitui o vCalcReeRepRes)
     */
    public BigDecimal getvCalcAjusteBCIBSCBS() {
        return vCalcAjusteBCIBSCBS;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValores setvCalcAjusteBCIBSCBS(BigDecimal vCalcAjusteBCIBSCBS) {
        this.vCalcAjusteBCIBSCBS = vCalcAjusteBCIBSCBS;
        return this;
    }

    /**
     * @return Valor calculado do reembolso/repasse/ressarcimento, só em NFS-e do leiaute 1.01; no 1.02 veja
     * {@link #getvCalcAjusteBCIBSCBS()}
     */
    public BigDecimal getvCalcReeRepRes() {
        return vCalcReeRepRes;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValoresUF getUf() {
        return uf;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValores setUf(NFSeSefinNacionalInfNFSeIBSCBSValoresUF uf) {
        this.uf = uf;
        return this;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValoresMun getMun() {
        return mun;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValores setMun(NFSeSefinNacionalInfNFSeIBSCBSValoresMun mun) {
        this.mun = mun;
        return this;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValoresFed getFed() {
        return fed;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValores setFed(NFSeSefinNacionalInfNFSeIBSCBSValoresFed fed) {
        this.fed = fed;
        return this;
    }

    /**
     * @return Valor da receita bruta para os optantes do Simples Nacional (vReceitaBrutaSN, NT SE/CGNFS-e 009, item 2.4)
     */
    public BigDecimal getvReceitaBrutaSN() {
        return vReceitaBrutaSN;
    }

    public NFSeSefinNacionalInfNFSeIBSCBSValores setvReceitaBrutaSN(BigDecimal vReceitaBrutaSN) {
        this.vReceitaBrutaSN = vReceitaBrutaSN;
        return this;
    }
}
