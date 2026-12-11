package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;

public class TpPgtoVinc {

    @Element(name = "nPag")
    protected String nPag;

    @Element(name = "idTransacao")
    protected String idTransacao;

    @Element(name = "tpMeioPgto")
    protected Integer tpMeioPgto;

    @Element(name = "CNPJReceb")
    protected String CNPJReceb;

    @Element(name = "CNPJBasePSP")
    protected String CNPJBasePSP;

    public String getNPag() {
        return nPag;
    }

    public TpPgtoVinc setNPag(String value) {
        this.nPag = value;
        return this;
    }

    public String getIdTransacao() {
        return idTransacao;
    }

    public TpPgtoVinc setIdTransacao(String value) {
        this.idTransacao = value;
        return this;
    }

    public Integer getTpMeioPgto() {
        return tpMeioPgto;
    }

    public TpPgtoVinc setTpMeioPgto(Integer value) {
        this.tpMeioPgto = value;
        return this;
    }

    public String getCNPJReceb() {
        return CNPJReceb;
    }

    public TpPgtoVinc setCNPJReceb(String value) {
        this.CNPJReceb = value;
        return this;
    }

    public String getCNPJBasePSP() {
        return CNPJBasePSP;
    }

    public TpPgtoVinc setCNPJBasePSP(String value) {
        this.CNPJBasePSP = value;
        return this;
    }
}
