package io.github.t3wv.nfse.nacional.classes.nfsenacional;

/**
 * Indicador da representação do emitente (indRepresentacao, leiaute 1.02 / NT SE/CGNFS-e 009)
 */
public enum NFSeSefinNacionalEmitRepresIndicador {
    REPRESENTANTE_LEGAL("1", "Emissão por Representante Legal"),
    CNPJ_RAIZ("2", "Emissão por CNPJ Raiz"),
    PROCURADOR("3", "Emissão por Procurador");

    private final String codigo;
    private final String descricao;

    NFSeSefinNacionalEmitRepresIndicador(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static NFSeSefinNacionalEmitRepresIndicador valueOfCodigo(final String codigo) {
        for (final NFSeSefinNacionalEmitRepresIndicador tipo : NFSeSefinNacionalEmitRepresIndicador.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }
}
