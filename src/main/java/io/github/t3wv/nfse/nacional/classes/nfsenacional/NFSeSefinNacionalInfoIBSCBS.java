package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.ArrayList;
import java.util.List;

@Root(name = "IBSCBS")
public class NFSeSefinNacionalInfoIBSCBS {
    // Leiaute 1.01, substituído no 1.02 (NT 009); mantido só para ler NFS-e/DPS 1.01 recebidas (ex.: distribuição do ADN).
    // No 1.02 o finNFSe fica em infDPS.
    @Deprecated
    @Element(name="finNFSe", required = false)
    protected NFSeSefinNacionalInfoIBSCBSFinNFSe finNFSeLeiaute101;
    @Element(name="indFinal", required = false)
    protected Boolean indFinal;
    @Element(name="cIndOp", required = false)
    protected String cIndOp;
    // indZFMALC, indDoacao e gPgtoVinc: NT 009 v1.02 (Anexo VI), ainda fora do XSD 1.02 de 08/12/2026; posição conforme a NT.
    @Element(name="indZFMALC", required = false)
    protected Boolean indZFMALC;
    @Element(name="tpOper", required = false)
    protected NFSeSefinNacionalInfoIBSCBSTpOper tpOper;
    // ArrayList, e nao List: com o tipo declarado diferente do objeto, o persister grava o atributo "class", que o XSD recusa
    @ElementList(name="gRefNFSe", entry = "refNFSe", required = false)
    protected ArrayList<String> gRefNFSe;
    @Element(name="tpEnteGov", required = false)
    protected NFSeSefinNacionalInfoIBSCBSTpEnteGov tpEnteGov;
    @Element(name="indDoacao", required = false)
    protected Boolean indDoacao;
    // Até o release 1 da NT 009 indDest e dest ficavam aqui; desde o release 2 (XSD de 24/11/2026)
    // ficam em infDPS. Os campos ficam só para ler NFS-e anteriores: o XSD atual recusa a DPS que os
    // trouxer neste grupo.
    @Deprecated
    @Element(name="indDest", required = false)
    protected NFSeSefinNacionalInfoIBSCBSIndDest indDest;
    @Deprecated
    @Element(name="dest", required = false)
    protected NFSeSefinNacionalInfoIBSCBSInfoDest dest;
    @Element(name="imovel", required = false)
    protected NFSeSefinNacionalInfoIBSCBSInfoImovel imovel;
    @ElementList(name="bensMoveis", entry = "bensMoveis", inline = true, required = false)
    protected List<NFSeSefinNacionalInfoIBSCBSBensMoveis> bensMoveis;
    @Element(name="condominios", required = false)
    protected NFSeSefinNacionalInfoIBSCBSCondominios condominios;
    @Element(name="valores")
    protected NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS valores;
    @ElementList(name="gPgtoVinc", entry = "pgto", required = false)
    protected ArrayList<NFSeSefinNacionalInfoIBSCBSPagamentoVinculado> gPgtoVinc;




    /**
     * Indica operação de uso ou consumo pessoal (art. 57)
     * @return indFinal
     */
    public Boolean getIndFinal() {
        return indFinal;
    }

    /**
     * Indica operação de uso ou consumo pessoal (art. 57)
     * @param indFinal
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setIndFinal(Boolean indFinal) {
        this.indFinal = indFinal;
        return this;
    }

    /**
     * Código indicador da operação de fornecimento, conforme tabela <a href="https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/rtc-producao-restrita-piloto">"código indicador de operação - AnexoVII-IndOp_IBSCBS_V1.00.00 "</a>
     * @return cIndOp
     */
    public String getcIndOp() {
        return cIndOp;
    }

    /**
     * Código indicador da operação de fornecimento, conforme tabela <a href="https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/rtc-producao-restrita-piloto">"código indicador de operação - AnexoVII-IndOp_IBSCBS_V1.00.00 "</a>
     * @param cIndOp
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setcIndOp(String cIndOp) {
        this.cIndOp = cIndOp;
        return this;
    }

    /**
     * Tipo de Operação com Entes Governamentais ou outros serviços sobre bens imóveis
     * @return tpOper
     */
    public NFSeSefinNacionalInfoIBSCBSTpOper getTpOper() {
        return tpOper;
    }

    /**
     * Tipo de Operação com Entes Governamentais ou outros serviços sobre bens imóveis
     * @param tpOper
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setTpOper(NFSeSefinNacionalInfoIBSCBSTpOper tpOper) {
        this.tpOper = tpOper;
        return this;
    }

    /**
     * Grupo de NFS-e referenciadas
     * @return gRefNFSe
     */
    public List<String> getgRefNFSe() {
        return gRefNFSe;
    }

    /**
     * Grupo de NFS-e referenciadas
     * @param gRefNFSe Lista de chaves de nfs-e referenciadas
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setgRefNFSe(List<String> gRefNFSe) {
        // Lista vazia vira null: <gRefNFSe/> sem refNFSe nao passa no XSD.
        this.gRefNFSe = gRefNFSe == null || gRefNFSe.isEmpty() ? null : new ArrayList<>(gRefNFSe);
        return this;
    }

    /**
     * Tipo de ente governamental
     * @return tpEnteGov
     */
    public NFSeSefinNacionalInfoIBSCBSTpEnteGov getTpEnteGov() {
        return tpEnteGov;
    }

    /**
     * Tipo de ente governamental
     * @see NFSeSefinNacionalInfoIBSCBSTpEnteGov
     * @param tpEnteGov tipo ente governamental
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setTpEnteGov(NFSeSefinNacionalInfoIBSCBSTpEnteGov tpEnteGov) {
        this.tpEnteGov = tpEnteGov;
        return this;
    }

    /**
     * @return finNFSe como vem em DPS do leiaute 1.01; no 1.02 use {@link NFSeSefinNacionalInfDPS#getFinalidade()}
     */
    @Deprecated
    public NFSeSefinNacionalInfoIBSCBSFinNFSe getFinNFSeLeiaute101() {
        return finNFSeLeiaute101;
    }

    /**
     * A respeito do Destinatário dos serviços
     * @return indDest
     */
    @Deprecated
    public NFSeSefinNacionalInfoIBSCBSIndDest getIndDest() {
        return indDest;
    }

    /**
     * A respeito do Destinatário dos serviços
     * @see NFSeSefinNacionalInfoIBSCBSIndDest
     * @param indDest
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    @Deprecated
    public NFSeSefinNacionalInfoIBSCBS setIndDest(NFSeSefinNacionalInfoIBSCBSIndDest indDest) {
        this.indDest = indDest;
        return this;
    }

    /**
     * Dados do destinatário dos serviços
     * @return dest
     */
    @Deprecated
    public NFSeSefinNacionalInfoIBSCBSInfoDest getDest() {
        return dest;
    }

    /**
     * Dados do destinatário dos serviços
     * @param dest
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    @Deprecated
    public NFSeSefinNacionalInfoIBSCBS setDest(NFSeSefinNacionalInfoIBSCBSInfoDest dest) {
        this.dest = dest;
        return this;
    }

    /**
     * Grupo de informações de operações relacionadas a bens imóveis, exceto obras
     * @return
     */
    public NFSeSefinNacionalInfoIBSCBSInfoImovel getImovel() {
        return imovel;
    }

    /**
     * Grupo de informações de operações relacionadas a bens imóveis, exceto obras
     * @param imovel
     * @return
     */
    public NFSeSefinNacionalInfoIBSCBS setImovel(NFSeSefinNacionalInfoIBSCBSInfoImovel imovel) {
        this.imovel = imovel;
        return this;
    }

    /**
     * Grupo de informações de bens móveis (NCM) no fornecimento (até 1.000 registros)
     * @return bensMoveis
     */
    public List<NFSeSefinNacionalInfoIBSCBSBensMoveis> getBensMoveis() {
        return bensMoveis;
    }

    /**
     * Grupo de informações de bens móveis (NCM) no fornecimento (até 1.000 registros)
     * @param bensMoveis
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setBensMoveis(List<NFSeSefinNacionalInfoIBSCBSBensMoveis> bensMoveis) {
        this.bensMoveis = bensMoveis;
        return this;
    }

    /**
     * Grupo de informações das operações de condomínios (só para o subitem 99.05 do cTribNac)
     * @return condominios
     */
    public NFSeSefinNacionalInfoIBSCBSCondominios getCondominios() {
        return condominios;
    }

    public NFSeSefinNacionalInfoIBSCBS setCondominios(NFSeSefinNacionalInfoIBSCBSCondominios condominios) {
        this.condominios = condominios;
        return this;
    }

    /**
     * Grupo de informações relativas aos valores do serviço prestado para IBS e CBS
     * @return
     */
    public NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS getValores() {
        return valores;
    }

    /**
     * Grupo de informações relativas aos valores do serviço prestado para IBS e CBS
     * @param valores
     * @return
     */
    public NFSeSefinNacionalInfoIBSCBS setValores(NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS valores) {
        this.valores = valores;
        return this;
    }

    /**
     * @return se a operação tem alíquota zero de CBS na ZFM/ALC (indZFMALC)
     */
    public Boolean getIndZFMALC() {
        return indZFMALC;
    }

    /**
     * Operação de fornecimento favorecida com alíquota zero de CBS (arts. 451 e 466 da LC 214/2025), só para os
     * cIndOp listados no Anexo VI da NT SE/CGNFS-e 009 v1.02. Ainda não consta do XSD 1.02 de 08/12/2026.
     *
     * @param indZFMALC true = 1 (sim), false = 0 (não)
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setIndZFMALC(Boolean indZFMALC) {
        this.indZFMALC = indZFMALC;
        return this;
    }

    /**
     * @return se é uma operação de doação (indDoacao)
     */
    public Boolean getIndDoacao() {
        return indDoacao;
    }

    /**
     * Operação de doação sem contraprestação (Anexo VI da NT SE/CGNFS-e 009 v1.02); na doação com contraprestação o
     * campo não é informado. Ainda não consta do XSD 1.02 de 08/12/2026.
     *
     * @param indDoacao true = 1
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setIndDoacao(Boolean indDoacao) {
        this.indDoacao = indDoacao;
        return this;
    }

    /**
     * @return pagamentos vinculados à NFS-e (gPgtoVinc)
     */
    public List<NFSeSefinNacionalInfoIBSCBSPagamentoVinculado> getgPgtoVinc() {
        return gPgtoVinc;
    }

    /**
     * Pagamentos vinculados à NFS-e, até 99 (NT SE/CGNFS-e 009 v1.02, item 2.8). Ainda não consta do XSD 1.02 de 08/12/2026.
     *
     * @param gPgtoVinc pagamentos
     * @return NFSeSefinNacionalInfoIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBS setgPgtoVinc(List<NFSeSefinNacionalInfoIBSCBSPagamentoVinculado> gPgtoVinc) {
        // Lista vazia vira null: <gPgtoVinc/> sem pgto não vale (1-99).
        this.gPgtoVinc = gPgtoVinc == null || gPgtoVinc.isEmpty() ? null : new ArrayList<>(gPgtoVinc);
        return this;
    }

    @Override
    public String toString() {
        return "NFSeSefinNacionalInfoIBSCBS{" +
                "indFinal=" + indFinal +
                ", cIndOp='" + cIndOp + '\'' +
                ", indZFMALC=" + indZFMALC +
                ", tpOper=" + tpOper +
                ", gRefNFSe='" + gRefNFSe + '\'' +
                ", tpEnteGov=" + tpEnteGov +
                ", indDoacao=" + indDoacao +
                ", indDest=" + indDest +
                ", dest=" + dest +
                ", imovel=" + imovel +
                ", bensMoveis=" + bensMoveis +
                ", valores=" + valores +
                ", gPgtoVinc=" + gPgtoVinc +
                '}';
    }
}
