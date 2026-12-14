package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;

import java.util.ArrayList;
import java.util.List;

public class NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS {
    // Leiaute 1.01, substituído no 1.02 (NT 009); mantido só para ler NFS-e/DPS 1.01 recebidas (ex.: distribuição do ADN).
    // No 1.02 CST e cClassTrib ficam direto em trib (NFSeSefinNacionalInfoIBSCBSInfoTributos).
    @Element(name = "CST", required = false)
    protected String cstLeiaute101;
    @Element(name = "cClassTrib", required = false)
    protected String cClassTribLeiaute101;
    @Element(name = "cCredPres", required = false)
    protected String cCredPres;
    @Element(name = "gTribRegular", required = false)
    protected NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBSGTribRegular gTribRegular;
    @Element(name = "gDif", required = false)
    protected NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBSGDif gDif;
    // gEstornoCred e gPagAntecipado: Anexo VI da NT 009 v1.02, ainda fora do XSD 1.02 de 08/12/2026; posição conforme o Anexo.
    @Element(name = "gEstornoCred", required = false)
    protected NFSeSefinNacionalInfoIBSCBSEstornoCredito gEstornoCred;
    // ArrayList, e não List: com o tipo declarado diferente do objeto, o persister grava o atributo "class"
    @ElementList(name = "gPagAntecipado", entry = "refNFSe", required = false)
    protected ArrayList<String> gPagAntecipado;

    /**
     * @return CST do IBS/CBS como vem em DPS do leiaute 1.01; no 1.02 veja {@link NFSeSefinNacionalInfoIBSCBSInfoTributos}
     */
    public String getCSTLeiaute101() {
        return cstLeiaute101;
    }

    /**
     * @return cClassTrib como vem em DPS do leiaute 1.01; no 1.02 veja {@link NFSeSefinNacionalInfoIBSCBSInfoTributos}
     */
    public String getcClassTribLeiaute101() {
        return cClassTribLeiaute101;
    }

    public String getcCredPres() {
        return cCredPres;
    }

    public NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS setcCredPres(String cCredPres) {
        this.cCredPres = cCredPres;
        return this;
    }

    public NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBSGTribRegular getgTribRegular() {
        return gTribRegular;
    }

    public NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS setgTribRegular(NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBSGTribRegular gTribRegular) {
        this.gTribRegular = gTribRegular;
        return this;
    }

    public NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBSGDif getgDif() {
        return gDif;
    }

    public NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS setgDif(NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBSGDif gDif) {
        this.gDif = gDif;
        return this;
    }

    /**
     * @return estorno de créditos do IBS e da CBS (gEstornoCred)
     */
    public NFSeSefinNacionalInfoIBSCBSEstornoCredito getgEstornoCred() {
        return gEstornoCred;
    }

    /**
     * Estorno de créditos do IBS e da CBS, conforme o ind_gEstornoCred do cClassTrib (Anexo VI da NT SE/CGNFS-e
     * 009 v1.02). Ainda não consta do XSD 1.02 de 08/12/2026.
     *
     * @param gEstornoCred valores do estorno
     * @return NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS setgEstornoCred(NFSeSefinNacionalInfoIBSCBSEstornoCredito gEstornoCred) {
        this.gEstornoCred = gEstornoCred;
        return this;
    }

    /**
     * @return chaves das NFS-e de pagamento antecipado referenciadas (gPagAntecipado)
     */
    public List<String> getgPagAntecipado() {
        return gPagAntecipado;
    }

    /**
     * NFS-e de pagamento antecipado referenciadas para abatimento, até 99 (Anexo VI da NT SE/CGNFS-e 009 v1.02).
     * Ainda não consta do XSD 1.02 de 08/12/2026.
     *
     * @param gPagAntecipado chaves de NFS-e (50 posições)
     * @return NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS
     */
    public NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS setgPagAntecipado(List<String> gPagAntecipado) {
        // Lista vazia vira null: <gPagAntecipado/> sem refNFSe não vale (1-99).
        this.gPagAntecipado = gPagAntecipado == null || gPagAntecipado.isEmpty() ? null : new ArrayList<>(gPagAntecipado);
        return this;
    }

    @Override
    public String toString() {
        return "NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS{" +
                "cCredPres='" + cCredPres + '\'' +
                ", gTribRegular=" + gTribRegular +
                ", gDif=" + gDif +
                ", gEstornoCred=" + gEstornoCred +
                ", gPagAntecipado=" + gPagAntecipado +
                '}';
    }
}
