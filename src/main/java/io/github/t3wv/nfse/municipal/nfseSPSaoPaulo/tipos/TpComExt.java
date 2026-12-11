package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

import java.math.BigDecimal;

public class TpComExt {

    @Element(name = "mdPrestacao")
    protected int mdPrestacao;

    @Element(name = "vincPrest")
    protected int vincPrest;

    @Element(name = "tpMoeda")
    protected String tpMoeda;

    @Element(name = "nFatura", required = false)
    protected String nFatura;

    @Element(name = "vFatura", required = false)
    protected BigDecimal vFatura;

    @Element(name = "mecAFComexP")
    protected int mecAFComexP;

    @Element(name = "mecAFComexT")
    protected int mecAFComexT;

    @Element(name = "movTempBens")
    protected int movTempBens;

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

    public int getMdPrestacao() {
        return mdPrestacao;
    }

    public TpComExt setMdPrestacao(int value) {
        this.mdPrestacao = value;
        return this;
    }

    public int getVincPrest() {
        return vincPrest;
    }

    public TpComExt setVincPrest(int value) {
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

    public int getMecAFComexP() {
        return mecAFComexP;
    }

    public TpComExt setMecAFComexP(int value) {
        this.mecAFComexP = value;
        return this;
    }

    public int getMecAFComexT() {
        return mecAFComexT;
    }

    public TpComExt setMecAFComexT(int value) {
        this.mecAFComexT = value;
        return this;
    }

    public int getMovTempBens() {
        return movTempBens;
    }

    public TpComExt setMovTempBens(int value) {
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
