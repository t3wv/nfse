package io.github.t3wv.nfse.nacional.classes.nfsenacional;

/**
 * Tipo de NFS-e de ajuste de crédito (tpNFSeCredito, NT SE/CGNFS-e 009 v1.02, item 2.2). Só com finNFSe = 1.
 */
public enum NFSeSefinNacionalInfDPSTipoNFSeCredito {

    MULTA_JUROS("01", "Multa e juros"),
    TRANSFERENCIA_CREDITO_SUCESSAO("05", "Transferência de crédito na sucessão");

    private final String codigo;
    private final String descricao;

    NFSeSefinNacionalInfDPSTipoNFSeCredito(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static NFSeSefinNacionalInfDPSTipoNFSeCredito valueOfCodigo(final String codigo) {
        for (final NFSeSefinNacionalInfDPSTipoNFSeCredito tipo : NFSeSefinNacionalInfDPSTipoNFSeCredito.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }
}
