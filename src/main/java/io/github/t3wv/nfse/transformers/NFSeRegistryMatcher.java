package io.github.t3wv.nfse.transformers;

import io.github.t3wv.nfse.municipal.nfseSCSaoJose.enums.NFSeSCSaoJosePessoaTipo;
import io.github.t3wv.nfse.municipal.nfseSCSaoJose.enums.NFSeSCSaoJoseSituacaoTributaria;
import io.github.t3wv.nfse.municipal.nfseSCSaoJose.enums.NFSeSCSaoJoseTipoPagamento;
import io.github.t3wv.nfse.municipal.nfseSCSaoJose.transformers.NFSeSCSaoJosePessoaTipoTransformer;
import io.github.t3wv.nfse.municipal.nfseSCSaoJose.transformers.NFSeSCSaoJoseSituacaoTributariaTransformer;
import io.github.t3wv.nfse.municipal.nfseSCSaoJose.transformers.NFSeSCSaoJoseTipoPagamentoTransformer;
import io.github.t3wv.nfse.municipal.nfseSPBarueri.enums.NFSeBarueriArquivoRetornoSituacaoArquivo;
import io.github.t3wv.nfse.municipal.nfseSPBarueri.transformers.NFSeBarueriArquivoRetornoSituacaoArquivoTransformer;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos.TpIndDest;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos.TpOpcaoSimplesNFe;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos.TpStatusNFe;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.tipos.TpTributacaoNFe;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.transformers.NFSeSPSaoPauloTpIndDestTransformer;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.transformers.NFSeSPSaoPauloTpOpcaoSimplesNFeTransformer;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.transformers.NFSeSPSaoPauloTpStatusNFeTransformer;
import io.github.t3wv.nfse.municipal.nfseSPSaoPaulo.transformers.NFSeSPSaoPauloTpTributacaoNFeTransformer;
import io.github.t3wv.nfse.nacional.classes.nfsenacional.*;
import io.github.t3wv.nfse.nacional.transformers.*;
import org.simpleframework.xml.transform.RegistryMatcher;

import java.time.*;

public class NFSeRegistryMatcher extends RegistryMatcher {
    public NFSeRegistryMatcher() {
        super.bind(LocalDate.class, new NFSeLocalDateTransformer());
        super.bind(LocalTime.class, new NFSeLocalTimeTransformer());
        super.bind(ZonedDateTime.class, new NFSeDateTimeTransformer());
        super.bind(LocalDateTime.class, new NFSeLocalDateTimeTransformer());
        super.bind(YearMonth.class, new NFSeYearMonthTransformer());
        super.bind(ZonedDateTime.class, new NFSeZonedDateTimeTransformer());
        super.bind(Boolean.class, new NFSeBooleanTransformer());

        // NFSe
        super.bind(NFSeSefinNacionalTipoAmbiente.class, new NFSeSefinNacionalTipoAmbienteTransformer());
        super.bind(NFSeSefinNacionalInfDPSTipoEmitente.class, new NFSeSefinNacionalInfDPSTipoEmitenteTransformer());
        super.bind(NFSeSefinNacionalTSCodJustSubst.class, new NFSeSefinNacionalTSCodJustSubstTransformer());
        super.bind(NFSeSefinNacionalInfoPrestadorCodigoNaoNIF.class, new NFSeSefinNacionalInfoPrestadorCodigoNaoNIFTransformer());
        super.bind(NFSeSefinNacionalRegimeTributarioSituacaoSimplesNacional.class, new NFSeSefinNacionalRegimeTributarioSituacaoSimplesNacionalTransformer());
        super.bind(NFSeSefinNacionalRegimeTributarioApuracaoAposLimiteSimples.class, new NFSeSefinNacionalRegimeTributarioApuracaoAposLimiteSimplesTransformer());
        super.bind(NFSeSefinNacionalRegimeTributarioApuracaoIBSCBSSimples.class, new NFSeSefinNacionalRegimeTributarioApuracaoIBSCBSSimplesTransformer());
        super.bind(NFSeSefinNacionalCServAtividadeSimplesNacional.class, new NFSeSefinNacionalCServAtividadeSimplesNacionalTransformer());
        super.bind(NFSeSefinNacionalRegimeTributarioRegimeEspecialTributacao.class, new NFSeSefinNacionalRegimeTributarioRegimeEspecialTributacaoTransformer());
        super.bind(NFSeSefinNacionalComercioExteriorModoPrestacao.class, new NFSeSefinNacionalComercioExteriorModoPrestacaoTransformer());
        super.bind(NFSeSefinNacionalComercioExteriorVinculoEntrePartes.class, new NFSeSefinNacionalComercioExteriorVinculoEntrePartesTransformer());
        super.bind(NFSeSefinNacionalComercioExteriorMecanismoApoioPrestador.class, new NFSeSefinNacionalComercioExteriorMecanismoApoioPrestadorTransformer());
        super.bind(NFSeSefinNacionalComercioExteriorMecanismoApoioTomador.class, new NFSeSefinNacionalComercioExteriorMecanismoApoioTomadorTransformer());
        super.bind(NFSeSefinNacionalComercioExteriorMovimentacaoTemporariaBens.class, new NFSeSefinNacionalComercioExteriorMovimentacaoTemporariaBensTransformer());
        super.bind(NFSeSefinNacionalComercioExteriorCompartilharComMDIC.class, new NFSeSefinNacionalComercioExteriorCompartilharComMDICTransformer());
        super.bind(NFSeSefinNacionalDocAjusteBCTipoAjuste.class, new NFSeSefinNacionalDocAjusteBCTipoAjusteTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSImovelTipoAjusteBC.class, new NFSeSefinNacionalInfoIBSCBSImovelTipoAjusteBCTransformer());
        super.bind(NFSeSefinNacionalTribMunicipalTributacaoISSQN.class, new NFSeSefinNacionalTribMunicipalTributacaoISSQNTransformer());
        super.bind(NFSeSefinNacionalValoresNFSeTipoBeneficioMunicipal.class, new NFSeSefinNacionalValoresNFSeTipoBeneficioMunicipalTransformer());
        super.bind(NFSeSefinNacionalExigSuspensaTipoSuspensao.class, new NFSeSefinNacionalExigSuspensaTipoSuspensaoTransformer());
        super.bind(NFSeSefinNacionalTribMunicipalTipoImunidade.class, new NFSeSefinNacionalTribMunicipalTipoImunidadeTransformer());
        super.bind(NFSeSefinNacionalTribMunicipalTipoRetencaoISSQN.class, new NFSeSefinNacionalTribMunicipalTipoRetencaoISSQNTransformer());
        super.bind(NFSeSefinNacionalTribOutrosPisCofinsSituacaoTributaria.class, new NFSeSefinNacionalTribOutrosPisCofinsSituacaoTributariaTransformer());
        super.bind(NFSeSefinNacionalTribOutrosPisCofinsTipoRetencao.class, new NFSeSefinNacionalTribOutrosPisCofinsTipoRetencaoTransformer());
        super.bind(NFSeSefinNacionalInfEventoAmbienteGeracao.class, new NFSeSefinNacionalInfEventoAmbienteGeracaoTransformer());
        super.bind(NFSeSefinNacionalInfNFSeTipoEmissao.class, new NFSeSefinNacionalInfNFSeTipoEmissaoTransformer());
        super.bind(NFSeSefinNacionalInfNFSeProcessoEmissao.class, new NFSeSefinNacionalInfNFSeProcessoEmissaoTransformer());
        super.bind(NFSeSefinNacionalInfNFSeSituacao.class, new NFSeSefinNacionalInfNFSeSituacaoTransformer());
        super.bind(NFSeSefinNacionalInfNFSeAmbienteGeracao.class, new NFSeSefinNacionalInfNFSeAmbienteGeracaoTransformer());
        super.bind(NFSeSefinNacionalTSCodJustAnaliseFiscalCanc.class, new NFSeSefinNacionalTSCodJustAnaliseFiscalCancTransformer());
        super.bind(NFSeSefinNacionalTSCodigoEventoNFSe.class, new NFSeSefinNacionalTSCodigoEventoNFSeTransformer());
        super.bind(NFSeSefinNacionalTSCodJustCanc.class, new NFSeSefinNacionalTSCodJustCancTransformer());
        super.bind(NFSeSefinNacionalTSCodJustAnaliseFiscalCancIndef.class, new NFSeSefinNacionalTSCodJustAnaliseFiscalCancIndefTransformer());
        super.bind(NFSeSefinNacionalTSCodJustAnaliseFiscalCancDef.class, new NFSeSefinNacionalTSCodJustAnaliseFiscalCancDefTransformer());
        super.bind(NFSeSefinNacionalTSMotivoEmisTI.class, new NFSeSefinNacionalTSMotivoEmisTITransformer());
        super.bind(NFSeSefinNacionalTSCodMotivoRejeicao.class, new NFSeSefinNacionalTSCodMotivoRejeicaoTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSFinNFSe.class, new NFSeSefinNacionalInfoIBSCBSFinNFSeTransformer());
        super.bind(NFSeSefinNacionalInfDPSTipoNFSeDebito.class, new NFSeSefinNacionalInfDPSTipoNFSeDebitoTransformer());
        super.bind(NFSeSefinNacionalInfDPSTipoNFSeCredito.class, new NFSeSefinNacionalInfDPSTipoNFSeCreditoTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSMeioPagamento.class, new NFSeSefinNacionalInfoIBSCBSMeioPagamentoTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSTpOper.class, new NFSeSefinNacionalInfoIBSCBSTpOperTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSTpEnteGov.class, new NFSeSefinNacionalInfoIBSCBSTpEnteGovTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSIndDest.class, new NFSeSefinNacionalInfoIBSCBSIndDestTransformer());
        super.bind(NFSeSefinNacionalEmitRepresIndicador.class, new NFSeSefinNacionalEmitRepresIndicadorTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSCondominioTipoCobranca.class, new NFSeSefinNacionalInfoIBSCBSCondominioTipoCobrancaTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSCondominioTipoDesconto.class, new NFSeSefinNacionalInfoIBSCBSCondominioTipoDescontoTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSTipoChaveDFe.class, new NFSeSefinNacionalInfoIBSCBSTipoChaveDFeTransformer());
        // leiaute 1.01 (vDedRed e gReeRepRes), só leitura
        super.bind(NFSeSefinNacionalDocDedRedTipoDeducaoReducao.class, new NFSeSefinNacionalDocDedRedTipoDeducaoReducaoTransformer());
        super.bind(NFSeSefinNacionalInfoIBSCBSTpReeRepRes.class, new NFSeSefinNacionalInfoIBSCBSTpReeRepResTransformer());

        // NFSe São Paulo
        super.bind(TpOpcaoSimplesNFe.class, new NFSeSPSaoPauloTpOpcaoSimplesNFeTransformer());
        super.bind(TpTributacaoNFe.class, new NFSeSPSaoPauloTpTributacaoNFeTransformer());
        super.bind(TpIndDest.class, new NFSeSPSaoPauloTpIndDestTransformer());
        super.bind(TpStatusNFe.class, new NFSeSPSaoPauloTpStatusNFeTransformer());

        // NFSe Barueri
        super.bind(NFSeBarueriArquivoRetornoSituacaoArquivo.class, new NFSeBarueriArquivoRetornoSituacaoArquivoTransformer());

        // NFSe São José-SC
        super.bind(NFSeSCSaoJosePessoaTipo.class, new NFSeSCSaoJosePessoaTipoTransformer());
        super.bind(NFSeSCSaoJoseSituacaoTributaria.class, new NFSeSCSaoJoseSituacaoTributariaTransformer());
        super.bind(NFSeSCSaoJoseTipoPagamento.class, new NFSeSCSaoJoseTipoPagamentoTransformer());

    }
}
