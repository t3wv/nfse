package io.github.t3wv.nfse.nacional.danfse;

/**
 * Opções de impressão do DANFSe. Por padrão o DANFSe sai com o canhoto e sem marca d'água.
 */
public class DanfseOpcoes {

    private boolean canhoto = true;
    private DanfseSituacao situacao = DanfseSituacao.NORMAL;
    private Float margemSegurancaCm;
    private boolean removerQuebrasDeLinhaDescricao;

    /** Margem de segurança sugerida para impressoras que cortam o texto, parecida com a da DANFE. */
    public static final Float MARGEM_SEGURANCA_SUGERIDA_CM = 0.70f;

    /**
     * @return true se o DANFSe é impresso com o canhoto (bloco opcional, item 2.1.13 da NT 008)
     */
    public boolean isCanhoto() {
        return canhoto;
    }

    /**
     * Define se o DANFSe é impresso com o canhoto. Sem ele, as informações complementares ocupam o espaço do bloco (item 2.3.3).
     *
     * @param canhoto true para imprimir o canhoto
     * @return as próprias opções
     */
    public DanfseOpcoes setCanhoto(final boolean canhoto) {
        this.canhoto = canhoto;
        return this;
    }

    /**
     * @return situação da NFS-e, que define a marca d'água
     */
    public DanfseSituacao getSituacao() {
        return situacao;
    }

    /**
     * Define a situação da NFS-e: canceladas e substituídas saem com a marca d'água "CANCELADA" ou "SUBSTITUÍDA" (itens 2.5.1 e
     * 2.5.2 da NT 008).
     *
     * @param situacao situação da NFS-e; null equivale a {@link DanfseSituacao#NORMAL}
     * @return as próprias opções
     */
    public DanfseOpcoes setSituacao(final DanfseSituacao situacao) {
        this.situacao = situacao == null ? DanfseSituacao.NORMAL : situacao;
        return this;
    }

    /**
     * @return distância, em cm, entre a borda do DANFSe e a beira do papel; null (ou zero) segue o leiaute exato da NT 008
     */
    public Float getMargemSegurancaCm() {
        return margemSegurancaCm;
    }

    /**
     * Define a margem de segurança de impressão: a distância entre a borda do DANFSe e a beira do papel, para que a impressora
     * não corte o texto. O DANFSe é reduzido proporcionalmente para caber. O padrão é null, que (assim como zero) mantém o
     * leiaute exato da NT 008 (borda a 0,18 cm do papel); {@link #MARGEM_SEGURANCA_SUGERIDA_CM} (0,70 cm) costuma evitar cortes na
     * impressão.
     *
     * @param margemSegurancaCm margem em cm, de zero a 3; null segue o leiaute da NT 008
     * @return as próprias opções
     * @throws IllegalArgumentException se a margem for negativa, maior que 3 cm ou não for um número
     */
    public DanfseOpcoes setMargemSegurancaCm(final Float margemSegurancaCm) {
        if (margemSegurancaCm != null && !(margemSegurancaCm >= 0f && margemSegurancaCm <= 3f)) {
            throw new IllegalArgumentException("A margem de segurança deve estar entre 0 e 3 cm");
        }
        this.margemSegurancaCm = margemSegurancaCm;
        return this;
    }

    /**
     * @return true se as quebras de linha da descrição do serviço são trocadas por espaço
     */
    public boolean isRemoverQuebrasDeLinhaDescricao() {
        return removerQuebrasDeLinhaDescricao;
    }

    /**
     * Define se as quebras de linha da descrição do serviço (xDescServ) são trocadas por espaço, como no DANFSe gerado pelo
     * Sistema Nacional. Por padrão (false) as quebras são mantidas: cada linha da descrição começa numa nova linha do DANFSe,
     * como está no XML. O limite de 1300 caracteres vale para a descrição inteira nos dois casos.
     *
     * @param removerQuebrasDeLinhaDescricao true para juntar as linhas da descrição, false para mantê-las
     * @return as próprias opções
     */
    public DanfseOpcoes setRemoverQuebrasDeLinhaDescricao(final boolean removerQuebrasDeLinhaDescricao) {
        this.removerQuebrasDeLinhaDescricao = removerQuebrasDeLinhaDescricao;
        return this;
    }
}
