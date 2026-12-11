package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

import java.math.BigDecimal;

public class TpComExt {

    @Element(name = "mdPrestacao")
    protected Integer mdPrestacao;

    @Element(name = "vincPrest")
    protected Integer vincPrest;

    @Element(name = "tpMoeda")
    protected String tpMoeda;

    @Element(name = "nFatura", required = false)
    protected String nFatura;

    @Element(name = "vFatura", required = false)
    protected BigDecimal vFatura;

    @Element(name = "mecAFComexP")
    protected Integer mecAFComexP;

    @Element(name = "mecAFComexT")
    protected Integer mecAFComexT;

    @Element(name = "movTempBens")
    protected Integer movTempBens;

    @Element(name = "nDUIMP", required = false)
    protected String nDUIMP;

    @Element(name = "nDUE", required = false)
    protected String nDUE;

    @Element(name = "mdic", required = false)
    protected Integer mdic;

    @Element(name = "nContCambio", required = false)
    protected String nContCambio;

    @Element(name = "vAjusteBCIBSCBSComE", required = false)
    protected BigDecimal vAjusteBCIBSCBSComE;

    public Integer getMdPrestacao() {
        return mdPrestacao;
    }

    public TpComExt setMdPrestacao(Integer value) {
        this.mdPrestacao = value;
        return this;
    }

    public Integer getVincPrest() {
        return vincPrest;
    }

    public TpComExt setVincPrest(Integer value) {
        this.vincPrest = value;
        return this;
    }

    public String getTpMoeda() {
        return tpMoeda;
    }

    public TpComExt setTpMoeda(String value) {
        this.tpMoeda = value;
        return this;
    }

    public String getNFatura() {
        return nFatura;
    }

    public TpComExt setNFatura(String value) {
        this.nFatura = value;
        return this;
    }

    public BigDecimal getVFatura() {
        return vFatura;
    }

    public TpComExt setVFatura(BigDecimal value) {
        this.vFatura = value;
        return this;
    }

    public Integer getMecAFComexP() {
        return mecAFComexP;
    }

    public TpComExt setMecAFComexP(Integer value) {
        this.mecAFComexP = value;
        return this;
    }

    public Integer getMecAFComexT() {
        return mecAFComexT;
    }

    public TpComExt setMecAFComexT(Integer value) {
        this.mecAFComexT = value;
        return this;
    }

    public Integer getMovTempBens() {
        return movTempBens;
    }

    public TpComExt setMovTempBens(Integer value) {
        this.movTempBens = value;
        return this;
    }

    public String getNDUIMP() {
        return nDUIMP;
    }

    public TpComExt setNDUIMP(String value) {
        this.nDUIMP = value;
        return this;
    }

    public String getNDUE() {
        return nDUE;
    }

    public TpComExt setNDUE(String value) {
        this.nDUE = value;
        return this;
    }

    public Integer getMdic() {
        return mdic;
    }

    public TpComExt setMdic(Integer value) {
        this.mdic = value;
        return this;
    }

    public String getNContCambio() {
        return nContCambio;
    }

    public TpComExt setNContCambio(String value) {
        this.nContCambio = value;
        return this;
    }

    public BigDecimal getVAjusteBCIBSCBSComE() {
        return vAjusteBCIBSCBSComE;
    }

    public TpComExt setVAjusteBCIBSCBSComE(BigDecimal value) {
        this.vAjusteBCIBSCBSComE = value;
        return this;
    }
}
