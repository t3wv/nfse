
package io.github.t3wv.nfse.nacional.classes.nfsenacional;

import org.simpleframework.xml.*;

/**
 * Grupo de informações relativas à valores do serviço prestado
 */

@Root(name = "infoValores")
public class NFSeSefinNacionalInfoValores {

    @Element(name="vServPrest")
    protected NFSeSefinNacionalVServPrest valoresServicoPrestado;
    @Element(name="vDescCondIncond", required = false)
    protected NFSeSefinNacionalVDescCondIncond valoresDescontosCondicionadosIncondicionados;
    @Element(name="vAjusteBC", required = false)
    protected NFSeSefinNacionalInfoAjusteBC valoresAjusteBaseCalculo;
    // Leiaute 1.01, substituído no 1.02 (NT 009); mantido só para ler NFS-e/DPS 1.01 recebidas (ex.: distribuição do ADN).
    @Element(name="vDedRed", required = false)
    protected NFSeSefinNacionalInfoDedRed valoresDeducaoBaseCalculo;
    // opcional no XSD 1.02 (obrigatório até o 1.01)
    @Element(name="trib", required = false)
    protected NFSeSefinNacionalInfoTributacao tributos;

    /**
     * @return Valores do Serviço Prestado
     */
    public NFSeSefinNacionalVServPrest getValoresServicoPrestado() {
        return valoresServicoPrestado;
    }

    /**
     * Define os Valores do Serviço Prestado
     *
     * @param valoresServicoPrestado Valores do Serviço Prestado
     */
    public NFSeSefinNacionalInfoValores setValoresServicoPrestado(NFSeSefinNacionalVServPrest valoresServicoPrestado) {
        this.valoresServicoPrestado = valoresServicoPrestado;
        return this;
    }

    /**
     * @return Valores dos Descontos Condicionados e Incondicionados
     */
    public NFSeSefinNacionalVDescCondIncond getValoresDescontosCondicionadosEIncondicionados() {
        return valoresDescontosCondicionadosIncondicionados;
    }

    /**
     * Define os Valores dos Descontos Condicionados e Incondicionados
     *
     * @param valoresDescontosCondicionadosIncondicionados Valores dos Descontos Condicionados e Incondicionados
     */
    public NFSeSefinNacionalInfoValores setValoresDescontosCondicionadosEIncondicionados(NFSeSefinNacionalVDescCondIncond valoresDescontosCondicionadosIncondicionados) {
        this.valoresDescontosCondicionadosIncondicionados = valoresDescontosCondicionadosIncondicionados;
        return this;
    }

    /**
     * @return Valores para ajuste da base de cálculo (vAjusteBC, NT SE/CGNFS-e 009; substitui o vDedRed)
     */
    public NFSeSefinNacionalInfoAjusteBC getValoresAjusteBaseCalculo() {
        return valoresAjusteBaseCalculo;
    }

    /**
     * Define os valores para ajuste da base de cálculo (vAjusteBC, NT SE/CGNFS-e 009; substitui o vDedRed)
     *
     * @param value valores para ajuste da base de cálculo
     */
    public NFSeSefinNacionalInfoValores setValoresAjusteBaseCalculo(NFSeSefinNacionalInfoAjusteBC value) {
        this.valoresAjusteBaseCalculo = value;
        return this;
    }

    /**
     * @return Dedução/redução da base de cálculo do ISSQN (vDedRed), só em DPS do leiaute 1.01; no 1.02 veja
     * {@link #getValoresAjusteBaseCalculo()}
     */
    public NFSeSefinNacionalInfoDedRed getValoresDeducaoBaseCalculo() {
        return valoresDeducaoBaseCalculo;
    }

    /**
     * @return tributos
     */
    public NFSeSefinNacionalInfoTributacao getTributos() {
        return tributos;
    }

    /**
     * @param value tributos
     */
    public NFSeSefinNacionalInfoValores setTributos(NFSeSefinNacionalInfoTributacao value) {
        this.tributos = value;
        return this;
    }

}
