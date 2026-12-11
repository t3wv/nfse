package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TpDocAjusteBC {

    @Element(name = "dFeNacional", required = false)
    protected TpDFeNacional dFeNacional;

    @Element(name = "docFiscalOutro", required = false)
    protected TpDocFiscalOutro docFiscalOutro;

    @Element(name = "docOutro", required = false)
    protected TpDocOutro docOutro;

    @Element(name = "fornec", required = false)
    protected TpFornecedor fornec;

    @Element(name = "dtEmiDoc", required = false)
    protected LocalDate dtEmiDoc;

    @Element(name = "dtCompDoc", required = false)
    protected LocalDate dtCompDoc;

    @Element(name = "tpAjusteBC")
    protected Integer tpAjusteBC;

    @Element(name = "xTpAjusteBC", required = false)
    protected String xTpAjusteBC;

    @Element(name = "vTotDoc")
    protected BigDecimal vTotDoc;

    @Element(name = "vAjusteAplic")
    protected BigDecimal vAjusteAplic;

    public TpDFeNacional getDFeNacional() {
        return dFeNacional;
    }

    public TpDocAjusteBC setDFeNacional(TpDFeNacional value) {
        this.dFeNacional = value;
        return this;
    }

    public TpDocFiscalOutro getDocFiscalOutro() {
        return docFiscalOutro;
    }

    public TpDocAjusteBC setDocFiscalOutro(TpDocFiscalOutro value) {
        this.docFiscalOutro = value;
        return this;
    }

    public TpDocOutro getDocOutro() {
        return docOutro;
    }

    public TpDocAjusteBC setDocOutro(TpDocOutro value) {
        this.docOutro = value;
        return this;
    }

    public TpFornecedor getFornec() {
        return fornec;
    }

    public TpDocAjusteBC setFornec(TpFornecedor value) {
        this.fornec = value;
        return this;
    }

    public LocalDate getDtEmiDoc() {
        return dtEmiDoc;
    }

    public TpDocAjusteBC setDtEmiDoc(LocalDate value) {
        this.dtEmiDoc = value;
        return this;
    }

    public LocalDate getDtCompDoc() {
        return dtCompDoc;
    }

    public TpDocAjusteBC setDtCompDoc(LocalDate value) {
        this.dtCompDoc = value;
        return this;
    }

    public Integer getTpAjusteBC() {
        return tpAjusteBC;
    }

    public TpDocAjusteBC setTpAjusteBC(Integer value) {
        this.tpAjusteBC = value;
        return this;
    }

    public String getXTpAjusteBC() {
        return xTpAjusteBC;
    }

    public TpDocAjusteBC setXTpAjusteBC(String value) {
        this.xTpAjusteBC = value;
        return this;
    }

    public BigDecimal getVTotDoc() {
        return vTotDoc;
    }

    public TpDocAjusteBC setVTotDoc(BigDecimal value) {
        this.vTotDoc = value;
        return this;
    }

    public BigDecimal getVAjusteAplic() {
        return vAjusteAplic;
    }

    public TpDocAjusteBC setVAjusteAplic(BigDecimal value) {
        this.vAjusteAplic = value;
        return this;
    }
}
