
package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.*;

/**
 * Grupo de informações do DPS relativas ao Serviço Prestado
 */

@Root(name = "serv")
public class NFSeSefinNacionalServ {

    @Element(name = "locPrest")
    protected NFSeSefinNacionalLocPrest localPrestacao;
    @Element(name = "cServ")
    protected NFSeSefinNacionalCServ codigoServico;
    @Element(name = "comExt", required = false)
    protected NFSeSefinNacionalComercioExterior comercioExterior;
    @Element(name = "obra", required = false)
    protected NFSeSefinNacionalInfoObra obra;
    @Element(name = "atvEvento", required = false)
    protected NFSeSefinNacionalAtvEvento evento;
    @Element(name = "infoCompl", required = false)
    protected NFSeSefinNacionalInfoCompl informacoesComplementares;

    // Leiaute 1.00: grupos sem equivalente no 1.01, mapeados só para leitura de NFS-e antigas
    @Element(name = "lsadppu", required = false)
    protected NFSeSefinNacionalLocacaoSublocacao locacaoSublocacao;
    @Element(name = "explRod", required = false)
    protected NFSeSefinNacionalExploracaoRodoviaria exploracaoRodoviaria;

    public NFSeSefinNacionalLocPrest getLocalPrestacao() {
        return localPrestacao;
    }

    public NFSeSefinNacionalServ setLocalPrestacao(NFSeSefinNacionalLocPrest value) {
        this.localPrestacao = value;
        return this;
    }

    public NFSeSefinNacionalCServ getCServ() {
        return codigoServico;
    }

    public NFSeSefinNacionalServ setCServ(NFSeSefinNacionalCServ value) {
        this.codigoServico = value;
        return this;
    }

    public NFSeSefinNacionalComercioExterior getComercioExterior() {
        return comercioExterior;
    }

    public NFSeSefinNacionalServ setComercioExterior(NFSeSefinNacionalComercioExterior value) {
        this.comercioExterior = value;
        return this;
    }

    public NFSeSefinNacionalInfoObra getObra() {
        return obra;
    }

    public NFSeSefinNacionalServ setObra(NFSeSefinNacionalInfoObra value) {
        this.obra = value;
        return this;
    }

    public NFSeSefinNacionalAtvEvento getEvento() {
        return evento;
    }

    public NFSeSefinNacionalServ setEvento(NFSeSefinNacionalAtvEvento value) {
        this.evento = value;
        return this;
    }

    public NFSeSefinNacionalInfoCompl getInformacoesComplementares() {
        return informacoesComplementares;
    }

    public NFSeSefinNacionalServ setInformacoesComplementares(NFSeSefinNacionalInfoCompl value) {
        this.informacoesComplementares = value;
        return this;
    }

    /**
     * @return Locação, sublocação, arrendamento, direito de passagem ou permissão de uso; só preenchido em NFS-e do leiaute 1.00
     */
    public NFSeSefinNacionalLocacaoSublocacao getLocacaoSublocacao() {
        return locacaoSublocacao;
    }

    /**
     * Somente leiaute 1.00. Não usar na emissão.
     */
    public NFSeSefinNacionalServ setLocacaoSublocacao(NFSeSefinNacionalLocacaoSublocacao value) {
        this.locacaoSublocacao = value;
        return this;
    }

    /**
     * @return Informações de pedágio; só preenchido em NFS-e do leiaute 1.00
     */
    public NFSeSefinNacionalExploracaoRodoviaria getExploracaoRodoviaria() {
        return exploracaoRodoviaria;
    }

    /**
     * Somente leiaute 1.00. Não usar na emissão.
     */
    public NFSeSefinNacionalServ setExploracaoRodoviaria(NFSeSefinNacionalExploracaoRodoviaria value) {
        this.exploracaoRodoviaria = value;
        return this;
    }

}
