
package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.*;

import java.util.ArrayList;
import java.util.List;

@Root(name = "ListaDocDedRed")
public class NFSeSefinNacionalListaDocDedRed {

    @ElementList(entry = "docDedRed", inline = true)
    protected List<NFSeSefinNacionalDocDedRed> docDedRed;

    public List<NFSeSefinNacionalDocDedRed> getDocDedRed() {
        if (docDedRed == null) {
            docDedRed = new ArrayList<NFSeSefinNacionalDocDedRed>();
        }
        return this.docDedRed;
    }

}
