package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import io.github.t3wv.nfse.utils.NFSePersister;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.core.Persister;

import java.io.StringWriter;
import java.util.ArrayList;

/**
 * Grupo de valores do IBS e da CBS (TCRTCInfoValoresIBSCBS). Pela NT SE/CGNFS-e 009 o gReeRepRes
 * saiu daqui: os ajustes por documento foram unificados no vAjusteBC de infDPS/valores.
 */
public class NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS {

    // Leiaute 1.01, substituído no 1.02 (NT 009); mantido só para ler NFS-e/DPS 1.01 recebidas (ex.: distribuição do ADN).
    @ElementList(name = "gReeRepRes", entry = "documentos", required = false)
    protected ArrayList<NFSeSefinNacionalInfoIBSCBSListaDoc> gReeRepResLeiaute101;

    @Element(name = "trib")
    protected NFSeSefinNacionalInfoIBSCBSInfoTributos trib;

    /**
     * @return Reembolso, repasse e ressarcimento (gReeRepRes), só em DPS do leiaute 1.01; no 1.02 veja vAjusteBC
     * em {@link NFSeSefinNacionalInfoValores#getValoresAjusteBaseCalculo()}
     */
    public ArrayList<NFSeSefinNacionalInfoIBSCBSListaDoc> getgReeRepResLeiaute101() {
        return gReeRepResLeiaute101;
    }

    public NFSeSefinNacionalInfoIBSCBSInfoTributos getTrib() {
        return trib;
    }

    public NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS setTrib(NFSeSefinNacionalInfoIBSCBSInfoTributos trib) {
        this.trib = trib;
        return this;
    }

    @Override
    public String toString() {
        return "NFSeSefinNacionalInfoIBSCBSInfoValoresIBSCBS{" +
                "trib=" + trib +
                '}';
    }

    public String toXml() throws Exception {
        Persister serializer = new NFSePersister();
        StringWriter writer = new StringWriter();
        serializer.write(this, writer);
        return writer.toString();
    }
}
