package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * Grupo de informações de pedágio (TCExploracaoRodoviaria, grupo {@code serv/explRod}).
 * <p>
 * Existe só no leiaute 1.00 e é mapeado apenas para leitura de NFS-e antigas. Não usar na emissão.
 */
@Root(name = "explRod")
public class NFSeSefinNacionalExploracaoRodoviaria {

    @Element(name = "categVeic")
    protected String categoriaVeiculo;
    @Element(name = "nEixos")
    protected String numeroEixos;
    @Element(name = "rodagem")
    protected String rodagem;
    @Element(name = "sentido")
    protected String sentido;
    @Element(name = "placa")
    protected String placa;
    @Element(name = "codAcessoPed")
    protected String codigoAcessoPedagio;
    @Element(name = "codContrato")
    protected String codigoContrato;

    /**
     * @return Categoria do veículo para cobrança: 00 - não informado na nota de origem; 01 - Automóvel, caminhonete e
     * furgão; 02 - Caminhão leve, ônibus, caminhão trator e furgão; 03 - Automóvel e caminhonete com semirreboque;
     * 04 - Caminhão, caminhão-trator, caminhão-trator com semirreboque e ônibus; 05 - Automóvel e caminhonete com reboque;
     * 06 - Caminhão com reboque; 07 - Caminhão trator com semirreboque; 08 - Motocicletas, motonetas e bicicletas
     * motorizadas; 09 - Veículo especial; 10 - Veículo isento
     */
    public String getCategoriaVeiculo() {
        return categoriaVeiculo;
    }

    public NFSeSefinNacionalExploracaoRodoviaria setCategoriaVeiculo(String categoriaVeiculo) {
        this.categoriaVeiculo = categoriaVeiculo;
        return this;
    }

    /**
     * @return Número de eixos para fins de cobrança
     */
    public String getNumeroEixos() {
        return numeroEixos;
    }

    public NFSeSefinNacionalExploracaoRodoviaria setNumeroEixos(String numeroEixos) {
        this.numeroEixos = numeroEixos;
        return this;
    }

    /**
     * @return Tipo de rodagem: 1 - Simples; 2 - Dupla
     */
    public String getRodagem() {
        return rodagem;
    }

    public NFSeSefinNacionalExploracaoRodoviaria setRodagem(String rodagem) {
        this.rodagem = rodagem;
        return this;
    }

    /**
     * @return Orientação de passagem do veículo: ângulo em graus (0 a 359) a partir do norte geográfico, em sentido horário
     */
    public String getSentido() {
        return sentido;
    }

    public NFSeSefinNacionalExploracaoRodoviaria setSentido(String sentido) {
        this.sentido = sentido;
        return this;
    }

    /**
     * @return Placa do veículo
     */
    public String getPlaca() {
        return placa;
    }

    public NFSeSefinNacionalExploracaoRodoviaria setPlaca(String placa) {
        this.placa = placa;
        return this;
    }

    /**
     * @return Código de acesso gerado automaticamente pelo sistema emissor da concessionária
     */
    public String getCodigoAcessoPedagio() {
        return codigoAcessoPedagio;
    }

    public NFSeSefinNacionalExploracaoRodoviaria setCodigoAcessoPedagio(String codigoAcessoPedagio) {
        this.codigoAcessoPedagio = codigoAcessoPedagio;
        return this;
    }

    /**
     * @return Código de contrato gerado automaticamente pelo sistema nacional no cadastro da concessionária
     */
    public String getCodigoContrato() {
        return codigoContrato;
    }

    public NFSeSefinNacionalExploracaoRodoviaria setCodigoContrato(String codigoContrato) {
        this.codigoContrato = codigoContrato;
        return this;
    }
}
