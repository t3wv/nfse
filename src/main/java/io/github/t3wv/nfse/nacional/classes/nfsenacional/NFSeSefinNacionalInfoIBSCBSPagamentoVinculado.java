package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * Pagamento vinculado à NFS-e (gPgtoVinc/pgto, NT SE/CGNFS-e 009 v1.02, item 2.8). Até 99 por NFS-e.
 */
@Root(name = "pgto")
public class NFSeSefinNacionalInfoIBSCBSPagamentoVinculado {
    @Element(name = "nPag")
    protected Integer nPag;
    @Element(name = "idTransacao")
    protected String idTransacao;
    @Element(name = "tpMeioPgto")
    protected NFSeSefinNacionalInfoIBSCBSMeioPagamento tpMeioPgto;
    @Element(name = "CNPJReceb")
    protected String CNPJReceb;
    @Element(name = "CNPJBasePSP")
    protected String CNPJBasePSP;

    /**
     * @return numerador único do pagamento (até 3 dígitos)
     */
    public Integer getnPag() {
        return nPag;
    }

    public NFSeSefinNacionalInfoIBSCBSPagamentoVinculado setnPag(Integer nPag) {
        this.nPag = nPag;
        return this;
    }

    /**
     * @return identificador da transação financeira (2 a 35 caracteres), sem repetir dentro do grupo
     */
    public String getIdTransacao() {
        return idTransacao;
    }

    public NFSeSefinNacionalInfoIBSCBSPagamentoVinculado setIdTransacao(String idTransacao) {
        this.idTransacao = idTransacao;
        return this;
    }

    /**
     * @return meio de pagamento
     */
    public NFSeSefinNacionalInfoIBSCBSMeioPagamento getTpMeioPgto() {
        return tpMeioPgto;
    }

    public NFSeSefinNacionalInfoIBSCBSPagamentoVinculado setTpMeioPgto(NFSeSefinNacionalInfoIBSCBSMeioPagamento tpMeioPgto) {
        this.tpMeioPgto = tpMeioPgto;
        return this;
    }

    /**
     * @return CNPJ completo de quem recebe o pagamento do adquirente (pode ser diferente do prestador)
     */
    public String getCNPJReceb() {
        return CNPJReceb;
    }

    public NFSeSefinNacionalInfoIBSCBSPagamentoVinculado setCNPJReceb(String CNPJReceb) {
        this.CNPJReceb = CNPJReceb;
        return this;
    }

    /**
     * @return CNPJ base (8 posições) da instituição financeira ou de pagamento usada pelo recebedor
     */
    public String getCNPJBasePSP() {
        return CNPJBasePSP;
    }

    public NFSeSefinNacionalInfoIBSCBSPagamentoVinculado setCNPJBasePSP(String CNPJBasePSP) {
        this.CNPJBasePSP = CNPJBasePSP;
        return this;
    }

    @Override
    public String toString() {
        return "NFSeSefinNacionalInfoIBSCBSPagamentoVinculado{" +
                "nPag=" + nPag +
                ", idTransacao='" + idTransacao + '\'' +
                ", tpMeioPgto=" + tpMeioPgto +
                ", CNPJReceb='" + CNPJReceb + '\'' +
                ", CNPJBasePSP='" + CNPJBasePSP + '\'' +
                '}';
    }
}
