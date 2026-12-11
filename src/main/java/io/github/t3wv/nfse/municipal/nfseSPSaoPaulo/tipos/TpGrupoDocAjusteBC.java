package io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;

import java.util.ArrayList;
import java.util.List;

public class TpGrupoDocAjusteBC {

    @ElementList(name = "docAjusteBC", inline = true)
    protected List<TpDocAjusteBC> docAjusteBC;

    public List<TpDocAjusteBC> getDocAjusteBC() {
        if (docAjusteBC == null) {
            docAjusteBC = new ArrayList<>();
        }
        return docAjusteBC;
    }
}
