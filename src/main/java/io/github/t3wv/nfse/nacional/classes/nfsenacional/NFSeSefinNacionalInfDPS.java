
package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

import java.time.LocalDate;
import java.time.ZonedDateTime;

@Root(name = "infDPS")
public class NFSeSefinNacionalInfDPS {

    @Element(name = "tpAmb")
    protected NFSeSefinNacionalTipoAmbiente tipoAmbiente;
    @Element(name = "dhEmi")
    protected ZonedDateTime dataHoraEmissao;
    @Element(name = "verAplic")
    protected String versaoApp;
    @Element(name = "serie")
    protected String serie;
    @Element(name = "nDPS")
    protected long numeroDPS;
    @Element(name = "dCompet")
    protected LocalDate dataInicioPrestacaoServico;
    @Element(name = "tpEmit")
    protected NFSeSefinNacionalInfDPSTipoEmitente tipoEmitente;
    @Element(name = "cMotivoEmisTI", required = false)
    protected NFSeSefinNacionalTSMotivoEmisTI motivoEmissaoTomadorIntermediario;
    // required = false só para ler DPS anteriores à NT 009, que não têm o campo aqui; como o
    // padrão é REGULAR, toda DPS nova sai com finNFSe.
    @Element(name = "finNFSe", required = false)
    protected NFSeSefinNacionalInfoIBSCBSFinNFSe finalidade = NFSeSefinNacionalInfoIBSCBSFinNFSe.REGULAR;
    // NT 009 v1.02, item 2.2 (notas de ajuste): ainda fora do XSD 1.02 de 08/12/2026; posição conforme a NT.
    @Element(name = "tpNFSeDebito", required = false)
    protected NFSeSefinNacionalInfDPSTipoNFSeDebito tipoNFSeDebito;
    @Element(name = "tpNFSeCredito", required = false)
    protected NFSeSefinNacionalInfDPSTipoNFSeCredito tipoNFSeCredito;
    @Element(name = "chNFSeRej", required = false)
    protected String chaveNFSeRejeitada;
    @Element(name = "cLocEmi")
    protected String codigoMunicipioEmissao;
    @Element(name = "subst", required = false)
    protected NFSeSefinNacionalSubstituicao substituicaoNfse;
    @Element(name = "prest")
    protected NFSeSefinNacionalInfoPrestador prestador;
    @Element(name = "toma", required = false)
    protected NFSeSefinNacionalInfoPessoa tomador;
    // Release 2 da NT 009 (XSD de produção restrita de 24/11/2026): indDest e dest saíram do grupo
    // IBSCBS para cá, logo depois de toma. O XSD exige indDest em toda DPS; required = false aqui só
    // para ler DPS anteriores, que o trazem dentro do IBSCBS. Sem valor padrão de propósito: a
    // validação contra o XSD recusa a DPS que não o informar.
    @Element(name = "indDest", required = false)
    protected NFSeSefinNacionalInfoIBSCBSIndDest indDest;
    @Element(name = "dest", required = false)
    protected NFSeSefinNacionalInfoIBSCBSInfoDest dest;
    @Element(name = "interm", required = false)
    protected NFSeSefinNacionalInfoPessoa intermediario;
    // serv e valores são 0-1 no Anexo VI da NT 009 v1.02: as notas de ajuste de débito 01, 02, 03 e 05 e de
    // crédito 05 não os informam. O XSD 1.02 ainda os exige, e é ele que recusa a DPS regular sem eles.
    @Element(name = "serv", required = false)
    protected NFSeSefinNacionalServ servicoPrestado;
    @Element(name = "valores", required = false)
    protected NFSeSefinNacionalInfoValores valores;
    @Element(name = "IBSCBS", required = false)
    protected NFSeSefinNacionalInfoIBSCBS infoIBSCBS;
    @Attribute(name = "Id", empty = "", required = false) //todo: implementar a validação da regra (método + teste unitário)
    protected String id;

    /**
     * Tipo de ambiente que está sendo transmitido a DPS
     *
     * @return tipo de ambiente
     */
    public NFSeSefinNacionalTipoAmbiente getTipoAmbiente() {
        return tipoAmbiente;
    }

    /**
     * Define o tipo de ambiente que está sendo transmitido a DPS.
     * todo: Verificar a relação entre o ambiente definido no xml, e a url da api usada para envio (se houver)
     *
     * @param tipoAmbiente tipo de ambiente
     */
    public NFSeSefinNacionalInfDPS setTipoAmbiente(NFSeSefinNacionalTipoAmbiente tipoAmbiente) {
        this.tipoAmbiente = tipoAmbiente;
        return this;
    }

    /**
     * @return data e hora com fuso da emissão do DPS
     */
    public ZonedDateTime getDataHoraEmissao() {
        return dataHoraEmissao;
    }

    /**
     * @param dataHoraEmissao data e hora da emissão do DPS
     */
    public NFSeSefinNacionalInfDPS setDataHoraEmissao(ZonedDateTime dataHoraEmissao) {
        this.dataHoraEmissao = dataHoraEmissao;
        return this;
    }

    /**
     * @return Versão do aplicativo que gerou o DPS.
     */
    public String getVersaoApp() {
        return versaoApp;
    }

    /**
     * @param versaoApp Versão do aplicativo que gerou o DPS.
     */
    public NFSeSefinNacionalInfDPS setVersaoApp(String versaoApp) {
        //todo: Validar se pode ser qualquer coisa definida pelo emissor/sistema gerador
        this.versaoApp = versaoApp;
        return this;
    }

    /**
     * Número do equipamento emissor do DPS ou série do DPS
     */
    public String getSerie() {
        return serie;
    }

    /**
     * @param serie Número do equipamento emissor do DPS ou série do DPS
     */
    public NFSeSefinNacionalInfDPS setSerie(String serie) {
        this.serie = serie;
        return this;
    }

    /**
     * @return Número do DPS
     */
    public long getNumeroDPS() {
        return numeroDPS;
    }

    /**
     * @param numeroDPS Número do Documento de Prestação de Serviço - DPS
     */
    public NFSeSefinNacionalInfDPS setNumeroDPS(long numeroDPS) {
        this.numeroDPS = numeroDPS;
        return this;
    }

    public LocalDate getDataInicioPrestacaoServico() {
        return dataInicioPrestacaoServico;
    }

    /**
     * Data descrita como a data de inicio da prestação do serviço
     *
     * @param dataInicioPrestacaoServico Data de competência do DPS
     */
    public NFSeSefinNacionalInfDPS setDataInicioPrestacaoServico(LocalDate dataInicioPrestacaoServico) {
        this.dataInicioPrestacaoServico = dataInicioPrestacaoServico;
        return this;
    }

    /**
     * @return Tipo de emitente do DPS
     */
    public NFSeSefinNacionalInfDPSTipoEmitente getTipoEmitente() {
        return tipoEmitente;
    }

    /**
     * @param tipoEmitente Tipo de emitente do DPS
     */
    public NFSeSefinNacionalInfDPS setTipoEmitente(NFSeSefinNacionalInfDPSTipoEmitente tipoEmitente) {
        this.tipoEmitente = tipoEmitente;
        return this;
    }

    /**
     * @return motivo da emissão da DPS pelo Tomador/Intermediário
     */
    public NFSeSefinNacionalTSMotivoEmisTI getMotivoEmissaoTomadorIntermediario() {
        return motivoEmissaoTomadorIntermediario;
    }

    /**
     * @param motivoEmissaoTomadorIntermediario motivo da emissão da DPS pelo Tomador/Intermediário
     */
    public NFSeSefinNacionalInfDPS setMotivoEmissaoTomadorIntermediario(NFSeSefinNacionalTSMotivoEmisTI motivoEmissaoTomadorIntermediario) {
        this.motivoEmissaoTomadorIntermediario = motivoEmissaoTomadorIntermediario;
        return this;
    }

    /**
     * Indicador da finalidade da emissão de NFS-e (NT SE/CGNFS-e 009: saiu do grupo IBSCBS para o infDPS)
     *
     * @return finalidade da emissão
     */
    public NFSeSefinNacionalInfoIBSCBSFinNFSe getFinalidade() {
        // DPS 1.01 lida: o finNFSe vem dentro do IBSCBS e aqui fica só o padrão REGULAR
        if (infoIBSCBS != null && infoIBSCBS.getFinNFSeLeiaute101() != null) {
            return infoIBSCBS.getFinNFSeLeiaute101();
        }
        return finalidade;
    }

    /**
     * @param finalidade finalidade da emissão de NFS-e
     */
    public NFSeSefinNacionalInfDPS setFinalidade(NFSeSefinNacionalInfoIBSCBSFinNFSe finalidade) {
        this.finalidade = finalidade;
        return this;
    }

    /**
     * @return tipo da NFS-e de ajuste de débito (tpNFSeDebito), informado só com finNFSe = 2
     */
    public NFSeSefinNacionalInfDPSTipoNFSeDebito getTipoNFSeDebito() {
        return tipoNFSeDebito;
    }

    /**
     * Tipo da NFS-e de ajuste de débito (NT SE/CGNFS-e 009 v1.02, item 2.2). Obrigatório quando a finalidade é
     * {@link NFSeSefinNacionalInfoIBSCBSFinNFSe#DEBITO}. Ainda não consta do XSD 1.02 de 08/12/2026.
     *
     * @param tipoNFSeDebito tipo da NFS-e de débito
     * @return NFSeSefinNacionalInfDPS
     */
    public NFSeSefinNacionalInfDPS setTipoNFSeDebito(NFSeSefinNacionalInfDPSTipoNFSeDebito tipoNFSeDebito) {
        this.tipoNFSeDebito = tipoNFSeDebito;
        return this;
    }

    /**
     * @return tipo da NFS-e de ajuste de crédito (tpNFSeCredito), informado só com finNFSe = 1
     */
    public NFSeSefinNacionalInfDPSTipoNFSeCredito getTipoNFSeCredito() {
        return tipoNFSeCredito;
    }

    /**
     * Tipo da NFS-e de ajuste de crédito (NT SE/CGNFS-e 009 v1.02, item 2.2). Obrigatório quando a finalidade é
     * {@link NFSeSefinNacionalInfoIBSCBSFinNFSe#CREDITO}. Ainda não consta do XSD 1.02 de 08/12/2026.
     *
     * @param tipoNFSeCredito tipo da NFS-e de crédito
     * @return NFSeSefinNacionalInfDPS
     */
    public NFSeSefinNacionalInfDPS setTipoNFSeCredito(NFSeSefinNacionalInfDPSTipoNFSeCredito tipoNFSeCredito) {
        this.tipoNFSeCredito = tipoNFSeCredito;
        return this;
    }

    /**
     * @return chave de acesso da NFS-e rejeitada pelo Tomador/Intermediário
     */
    public String getChaveNFSeRejeitada() {
        return chaveNFSeRejeitada;
    }

    /**
     * @param chaveNFSeRejeitada chave de acesso da NFS-e rejeitada pelo Tomador/Intermediário
     */
    public NFSeSefinNacionalInfDPS setChaveNFSeRejeitada(String chaveNFSeRejeitada) {
        this.chaveNFSeRejeitada = chaveNFSeRejeitada;
        return this;
    }

    /**
     * <a href="https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/documentacao-atual">Documentações e anexos</a>
     *
     * @return código do município de emissão na tabela do IBGE
     */
    public String getCodigoMunicipioEmissao() {
        return codigoMunicipioEmissao;
    }

    /**
     * <p> O código de município utilizado pelo Sistema Nacional NFS-e é o código definido para cada município pertencente ao
     * "Anexo V – Tabela de Código de Municípios do IBGE"", que consta ao final do Manual de Orientação ao Contribuinte do ISSQN para a Sefin Nacional NFS-e.</p>
     *
     * <p>O município emissor da NFS-e é aquele município em que o emitente da DPS está cadastrado e autorizado a "emitir uma NFS-e",
     * ou seja, emitir uma DPS para que o sistema nacional valide as informações nela prestadas e gere a NFS-e correspondente para o emitente. </p>
     *
     * <p>Para que o sistema nacional emita a NFS-e o município emissor deve ser conveniado e estar ativo no sistema nacional.
     * Além disso o convênio do município deve permitir que os contribuintes do município utilizem os emissores públicos do Sistema Nacional NFS-e.</p>
     *
     * <a href="https://www.gov.br/nfse/pt-br/biblioteca/documentacao-tecnica/documentacao-atual">Documentações e anexos</a>
     *
     * @param codigoMunicipioEmissao código do município de emissão na tabela do IBGE
     */
    public NFSeSefinNacionalInfDPS setCodigoMunicipioEmissao(String codigoMunicipioEmissao) {
        this.codigoMunicipioEmissao = codigoMunicipioEmissao;
        return this;
    }

    /**
     * @return dados da NFS-e a ser substituída
     */
    public NFSeSefinNacionalSubstituicao getSubstituicaoNfse() {
        return substituicaoNfse;
    }

    /**
     * @param substituicaoNfse dados da NFS-e a ser substituída
     */
    public void setSubstituicao(NFSeSefinNacionalSubstituicao substituicaoNfse) {
        this.substituicaoNfse = substituicaoNfse;
    }

    public NFSeSefinNacionalInfoPrestador getPrestador() {
        return prestador;
    }

    /**
     * @param prestador informações do prestador de serviço
     */
    public NFSeSefinNacionalInfDPS setPrestador(NFSeSefinNacionalInfoPrestador prestador) {
        this.prestador = prestador;
        return this;
    }

    /**
     * @return informações do tomador de serviço
     */
    public NFSeSefinNacionalInfoPessoa getTomador() {
        return tomador;
    }

    /**
     * @param tomador informações do tomador de serviço
     */
    public NFSeSefinNacionalInfDPS setTomador(NFSeSefinNacionalInfoPessoa tomador) {
        this.tomador = tomador;
        return this;
    }

    /**
     * A respeito do Destinatário dos serviços (obrigatório em toda DPS desde o release 2 da NT 009).
     *
     * @return indDest
     */
    public NFSeSefinNacionalInfoIBSCBSIndDest getIndDest() {
        // DPS 1.01 lida: indDest vem dentro do IBSCBS
        if (indDest == null && infoIBSCBS != null) {
            return infoIBSCBS.getIndDest();
        }
        return indDest;
    }

    /**
     * A respeito do Destinatário dos serviços (obrigatório em toda DPS desde o release 2 da NT 009).
     *
     * @param indDest indicador do destinatário
     * @see NFSeSefinNacionalInfoIBSCBSIndDest
     */
    public NFSeSefinNacionalInfDPS setIndDest(NFSeSefinNacionalInfoIBSCBSIndDest indDest) {
        this.indDest = indDest;
        return this;
    }

    /**
     * Grupo de informações relativas ao Destinatário, quando ele não é o próprio tomador.
     *
     * @return dest
     */
    public NFSeSefinNacionalInfoIBSCBSInfoDest getDest() {
        // DPS 1.01 lida: dest vem dentro do IBSCBS
        if (dest == null && infoIBSCBS != null) {
            return infoIBSCBS.getDest();
        }
        return dest;
    }

    /**
     * Grupo de informações relativas ao Destinatário, quando ele não é o próprio tomador.
     *
     * @param dest destinatário
     */
    public NFSeSefinNacionalInfDPS setDest(NFSeSefinNacionalInfoIBSCBSInfoDest dest) {
        this.dest = dest;
        return this;
    }

    /**
     * @return informações do intermediário de serviço
     */
    public NFSeSefinNacionalInfoPessoa getIntermediario() {
        return intermediario;
    }

    /**
     * @param intermediario informações do intermediário de serviço
     */
    public NFSeSefinNacionalInfDPS setIntermediario(NFSeSefinNacionalInfoPessoa intermediario) {
        this.intermediario = intermediario;
        return this;
    }

    /**
     * @return informações do serviço prestado
     */
    public NFSeSefinNacionalServ getServicoPrestado() {
        return servicoPrestado;
    }

    /**
     * @param servicoPrestado informações do serviço prestado
     */
    public NFSeSefinNacionalInfDPS setServicoPrestado(NFSeSefinNacionalServ servicoPrestado) {
        this.servicoPrestado = servicoPrestado;
        return this;
    }

    public NFSeSefinNacionalInfDPS setSubstituicaoNfse(NFSeSefinNacionalSubstituicao substituicaoNfse) {
        this.substituicaoNfse = substituicaoNfse;
        return this;
    }

    public NFSeSefinNacionalInfoIBSCBS getInfoIBSCBS() {
        return infoIBSCBS;
    }

    public NFSeSefinNacionalInfDPS setInfoIBSCBS(NFSeSefinNacionalInfoIBSCBS infoIBSCBS) {
        this.infoIBSCBS = infoIBSCBS;
        return this;
    }

    /**
     * @return informações dos valores do serviço prestado
     */
    public NFSeSefinNacionalInfoValores getValores() {
        return valores;
    }

    /**
     * @param value informações dos valores do serviço prestado
     */
    public NFSeSefinNacionalInfDPS setValores(NFSeSefinNacionalInfoValores value) {
        this.valores = value;
        return this;
    }

    /**
     * @return ID da DPS no formato:
     * "DPS" + Cód.Mun (7) + Tipo de Inscrição Federal (1) + Inscrição Federal (14 - CPF completar com 000 à esquerda) + Série DPS (5)+ Núm. DPS (15)
     */
    public String getId() {
        return this.id;
    }

    /**
     * Define o ID da DPS no formato:
     * "DPS" + Cód.Mun (7) + Tipo de Inscrição Federal (1) + Inscrição Federal (14 - CPF completar com 000 à esquerda) + Série DPS (5)+ Núm. DPS (15)
     *
     * @param id ID da DPS
     * @return
     */
    public NFSeSefinNacionalInfDPS setId(String id) {
        this.id = id;
        return this;
    }
}
