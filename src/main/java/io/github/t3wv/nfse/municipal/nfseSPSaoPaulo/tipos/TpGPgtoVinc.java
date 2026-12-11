package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;

import java.util.ArrayList;
import java.util.List;

public class TpGPgtoVinc {

    @ElementList(name = "pgto", inline = true)
    protected List<TpPgtoVinc> pgto;

    public List<TpPgtoVinc> getPgto() {
        if (pgto == null) {
            pgto = new ArrayList<>();
        }
        return pgto;
    }
}
