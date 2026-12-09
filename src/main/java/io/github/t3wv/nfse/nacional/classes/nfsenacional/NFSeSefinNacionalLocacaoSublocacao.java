package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * Grupo de informações de locação, sublocação, arrendamento, direito de passagem ou permissão de uso de ferrovia,
 * rodovia, postes, cabos, dutos e condutos (TCLocacaoSublocacao, grupo {@code serv/lsadppu}).
 * <p>
 * Existe só no leiaute 1.00 e é mapeado apenas para leitura de NFS-e antigas. Não usar na emissão.
 */
@Root(name = "lsadppu")
public class NFSeSefinNacionalLocacaoSublocacao {

    @Element(name = "categ")
    protected String categoria;
    @Element(name = "objeto")
    protected String objeto;
    @Element(name = "extensao")
    protected String extensao;
    @Element(name = "nPostes")
    protected String numeroPostes;

    /**
     * @return Categoria do serviço: 1 - Locação; 2 - Sublocação; 3 - Arrendamento; 4 - Direito de passagem; 5 - Permissão de uso
     */
    public String getCategoria() {
        return categoria;
    }

    public NFSeSefinNacionalLocacaoSublocacao setCategoria(String categoria) {
        this.categoria = categoria;
        return this;
    }

    /**
     * @return Objeto da locação: 1 - Ferrovia; 2 - Rodovia; 3 - Postes; 4 - Cabos; 5 - Dutos; 6 - Condutos de qualquer natureza
     */
    public String getObjeto() {
        return objeto;
    }

    public NFSeSefinNacionalLocacaoSublocacao setObjeto(String objeto) {
        this.objeto = objeto;
        return this;
    }

    /**
     * @return Extensão total da ferrovia, rodovia, cabos, dutos ou condutos
     */
    public String getExtensao() {
        return extensao;
    }

    public NFSeSefinNacionalLocacaoSublocacao setExtensao(String extensao) {
        this.extensao = extensao;
        return this;
    }

    /**
     * @return Número total de postes
     */
    public String getNumeroPostes() {
        return numeroPostes;
    }

    public NFSeSefinNacionalLocacaoSublocacao setNumeroPostes(String numeroPostes) {
        this.numeroPostes = numeroPostes;
        return this;
    }
}
