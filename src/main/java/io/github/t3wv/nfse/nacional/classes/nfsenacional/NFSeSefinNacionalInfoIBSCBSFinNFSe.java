package io.github.t3wv.nfse.nacional.classes.nfsenacional;

/**
 * Indicador da finalidade da emissão de NFS-e. Crédito e débito são as notas de ajuste da NT SE/CGNFS-e 009 v1.02
 * (item 2.2), que o XSD 1.02 de 08/12/2026 ainda não aceita.
 */
public enum NFSeSefinNacionalInfoIBSCBSFinNFSe {
    REGULAR("0", "NFS-e Regular"),
    CREDITO("1", "NFS-e de Crédito"),
    DEBITO("2", "NFS-e de Débito");

    private final String codigo;
    private final String descricao;

    NFSeSefinNacionalInfoIBSCBSFinNFSe(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static NFSeSefinNacionalInfoIBSCBSFinNFSe valueOfCodigo(final String codigo) {
        for (final NFSeSefinNacionalInfoIBSCBSFinNFSe tipo : NFSeSefinNacionalInfoIBSCBSFinNFSe.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }
}
