package io.github.t3wv.nfse.nacional.classes.nfsenacional;

/**
 * Meio de pagamento da transação vinculada à NFS-e (tpMeioPgto, NT SE/CGNFS-e 009 v1.02, item 2.8)
 */
public enum NFSeSefinNacionalInfoIBSCBSMeioPagamento {

    BOLETO("15", "Boleto"),
    PIX_QRCODE_DINAMICO("17", "Pix QRCode dinâmico"),
    TED("18", "TED"),
    PIX_CHAVE_OU_QRCODE_ESTATICO("20", "PIX chave ou QRCode estático"),
    PIX_AUTOMATICO("23", "Pix automático"),
    TEF_BOOKTRANSFER("24", "TEF / booktransfer");

    private final String codigo;
    private final String descricao;

    NFSeSefinNacionalInfoIBSCBSMeioPagamento(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static NFSeSefinNacionalInfoIBSCBSMeioPagamento valueOfCodigo(final String codigo) {
        for (final NFSeSefinNacionalInfoIBSCBSMeioPagamento tipo : NFSeSefinNacionalInfoIBSCBSMeioPagamento.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }
}
