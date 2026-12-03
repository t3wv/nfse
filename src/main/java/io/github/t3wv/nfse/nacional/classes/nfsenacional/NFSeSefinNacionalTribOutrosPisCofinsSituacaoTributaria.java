package io.github.t3wv.nfse.nacional.classes.nfsenacional;

public enum NFSeSefinNacionalTribOutrosPisCofinsSituacaoTributaria {

    NENHUM("00", "Nenhum"),
    BASICA("01", "Operação Tributável com Alíquota Básica"),
    DIFERENCIADA("02", "Operação Tributável com Alíquota Diferenciada"),
    UNIDADE_MEDIDA_PRODUTO("03", "Operação Tributável com Alíquota por Unidade de Medida de Produto"),
    MONOFASICA("04", "Operação Tributável monofásica (Revenda a Alíquota Zero)"),
    SUBSTITUICAO("05", "Operação Tributável por Substituição Tributária"),
    ALIQUOTA_ZERO("06", "Operação Tributável a Alíquota Zero"),
    ISENTA_CONTRIBUICAO("07", "Operação Isenta da Contribuição"),
    CONTRIBUICAO_SEM_INCIDENCIA("08", "Operação sem Incidência da Contribuição"),
    SUSPENSAO_CONTRIBUICAO("09", "Operação com Suspensão da Contribuição"),
    OUTRAS_OPERACOES_SAIDA("49", "Outras Operações de Saída"),
    CREDITO_RECEITA_TRIBUTADA_MERCADO_INTERNO("50", "Operação com Direito a Crédito – Vinculada Exclusivamente a Receita Tributada no Mercado Interno"),
    CREDITO_RECEITA_NAO_TRIBUTADA_MERCADO_INTERNO("51", "Operação com Direito a Crédito – Vinculada Exclusivamente a Receita Não-Tributada no Mercado Interno"),
    CREDITO_RECEITA_EXPORTACAO("52", "Operação com Direito a Crédito – Vinculada Exclusivamente a Receita de Exportação"),
    CREDITO_RECEITAS_TRIBUTADAS_NAO_TRIBUTADAS_MERCADO_INTERNO("53", "Operação com Direito a Crédito – Vinculada a Receitas Tributadas e Não-Tributadas no Mercado Interno"),
    CREDITO_RECEITAS_TRIBUTADAS_MERCADO_INTERNO_EXPORTACAO("54", "Operação com Direito a Crédito – Vinculada a Receitas Tributadas no Mercado Interno e de Exportação"),
    CREDITO_RECEITAS_NAO_TRIBUTADAS_MERCADO_INTERNO_EXPORTACAO("55", "Operação com Direito a Crédito – Vinculada a Receitas Não Tributadas no Mercado Interno e de Exportação"),
    CREDITO_RECEITAS_TRIBUTADAS_NAO_TRIBUTADAS_MERCADO_INTERNO_EXPORTACAO("56", "Operação com Direito a Crédito – Vinculada a Receitas Tributadas e Não-Tributadas no Mercado Interno e de Exportação"),
    CREDITO_PRESUMIDO_RECEITA_TRIBUTADA_MERCADO_INTERNO("60", "Crédito Presumido – Operação de Aquisição Vinculada Exclusivamente a Receita Tributada no Mercado Interno"),
    CREDITO_PRESUMIDO_RECEITA_NAO_TRIBUTADA_MERCADO_INTERNO("61", "Crédito Presumido – Operação de Aquisição Vinculada Exclusivamente a Receita Não-Tributada no Mercado Interno"),
    CREDITO_PRESUMIDO_RECEITA_EXPORTACAO("62", "Crédito Presumido – Operação de Aquisição Vinculada Exclusivamente a Receita de Exportação"),
    CREDITO_PRESUMIDO_RECEITAS_TRIBUTADAS_NAO_TRIBUTADAS_MERCADO_INTERNO("63", "Crédito Presumido – Operação de Aquisição Vinculada a Receitas Tributadas e Não-Tributadas no Mercado Interno"),
    CREDITO_PRESUMIDO_RECEITAS_TRIBUTADAS_MERCADO_INTERNO_EXPORTACAO("64", "Crédito Presumido – Operação de Aquisição Vinculada a Receitas Tributadas no Mercado Interno e de Exportação"),
    CREDITO_PRESUMIDO_RECEITAS_NAO_TRIBUTADAS_MERCADO_INTERNO_EXPORTACAO("65", "Crédito Presumido – Operação de Aquisição Vinculada a Receitas Não-Tributadas no Mercado Interno e de Exportação"),
    CREDITO_PRESUMIDO_RECEITAS_TRIBUTADAS_NAO_TRIBUTADAS_MERCADO_INTERNO_EXPORTACAO("66", "Crédito Presumido – Operação de Aquisição Vinculada a Receitas Tributadas e Não-Tributadas no Mercado Interno e de Exportação"),
    CREDITO_PRESUMIDO_OUTRAS_OPERACOES("67", "Crédito Presumido – Outras Operações"),
    AQUISICAO_SEM_DIREITO_CREDITO("70", "Operação de Aquisição sem Direito a Crédito"),
    AQUISICAO_ISENCAO("71", "Operação de Aquisição com Isenção"),
    AQUISICAO_SUSPENSAO("72", "Operação de Aquisição com Suspensão"),
    AQUISICAO_ALIQUOTA_ZERO("73", "Operação de Aquisição a Alíquota Zero"),
    AQUISICAO_SEM_INCIDENCIA_CONTRIBUICAO("74", "Operação de Aquisição sem Incidência da Contribuição"),
    AQUISICAO_SUBSTITUICAO_TRIBUTARIA("75", "Operação de Aquisição por Substituição Tributária"),
    OUTRAS_OPERACOES_ENTRADA("98", "Outras Operações de Entrada"),
    OUTRAS_OPERACOES("99", "Outras Operações");

    private final String codigo;
    private final String descricao;

    NFSeSefinNacionalTribOutrosPisCofinsSituacaoTributaria(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static NFSeSefinNacionalTribOutrosPisCofinsSituacaoTributaria valueOfCodigo(final String codigo) {
        for (final NFSeSefinNacionalTribOutrosPisCofinsSituacaoTributaria tipo : NFSeSefinNacionalTribOutrosPisCofinsSituacaoTributaria.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }
}