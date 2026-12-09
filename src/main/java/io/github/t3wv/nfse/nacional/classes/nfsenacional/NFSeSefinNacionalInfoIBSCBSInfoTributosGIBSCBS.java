package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;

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

    @Override
    public String toString() {
        return "NFSeSefinNacionalInfoIBSCBSInfoTributosGIBSCBS{" +
                "cCredPres='" + cCredPres + '\'' +
                ", gTribRegular=" + gTribRegular +
                ", gDif=" + gDif +
                '}';
    }
}
