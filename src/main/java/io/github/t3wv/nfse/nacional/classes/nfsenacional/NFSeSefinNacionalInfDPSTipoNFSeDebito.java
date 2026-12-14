package io.github.t3wv.nfse.nacional.classes.nfsenacional;

/**
 * Tipo de NFS-e de ajuste de débito (tpNFSeDebito, NT SE/CGNFS-e 009 v1.02, item 2.2). Só com finNFSe = 2.
 */
public enum NFSeSefinNacionalInfDPSTipoNFSeDebito {

    TRANSFERENCIA_CREDITOS_COOPERATIVAS("01", "Transferência de créditos para Cooperativas"),
    ANULACAO_CREDITO_SAIDAS_IMUNES_ISENTAS("02", "Anulação de Crédito por Saídas Imunes/Isentas"),
    DEBITOS_NOTAS_NAO_PROCESSADAS("03", "Débitos de notas fiscais não processadas na apuração"),
    MULTA_JUROS("04", "Multa e juros"),
    TRANSFERENCIA_CREDITO_SUCESSAO("05", "Transferência de crédito na sucessão"),
    PAGAMENTO_ANTECIPADO("06", "Pagamento Antecipado");

    private final String codigo;
    private final String descricao;

    NFSeSefinNacionalInfDPSTipoNFSeDebito(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static NFSeSefinNacionalInfDPSTipoNFSeDebito valueOfCodigo(final String codigo) {
        for (final NFSeSefinNacionalInfDPSTipoNFSeDebito tipo : NFSeSefinNacionalInfDPSTipoNFSeDebito.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }
}
