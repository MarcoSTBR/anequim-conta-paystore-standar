package com.st.anequimconta_positivo_std.pospag.paystore.utilis;

import java.util.ArrayList;
import java.util.List;

import br.com.phoebus.android.payments.api.PaymentStatus;
import com.st.anequimconta_positivo_std.pospag.TipoRecebimentoPos;

public class PosTransformaStatusPag {

    public static List<PaymentStatus> getStatusPaymentStatus(List<TipoRecebimentoPos> list){
        List<PaymentStatus> l = new ArrayList<>() ;
        for (TipoRecebimentoPos t : list)
            l.add(getStatus(t)) ;
       return l ;
    }
    public static List<TipoRecebimentoPos> getStatusTipoRecebimento(List<PaymentStatus> list){
        List<TipoRecebimentoPos> l = new ArrayList<>() ;
        for (PaymentStatus t : list)
            l.add(getStatus(t)) ;
        return l ;
    }

    public static TipoRecebimentoPos getStatus(PaymentStatus t) {
        switch (t){
            case PENDING : return TipoRecebimentoPos.tr_pendete;
            case CONFIRMED : return TipoRecebimentoPos.tr_confirmado  ;
            case CANCELLED : return TipoRecebimentoPos.tr_canelado ;
            case REVERSED :  return TipoRecebimentoPos.tr_revertido ;
            case DENIED   : return TipoRecebimentoPos.tr_negado ;
            case UNREACHABLE : return TipoRecebimentoPos.tr_inacessivel;
            case WAITING_VALIDATION : return TipoRecebimentoPos.tr_validando ;
            case WAITING_CAPTURE: return TipoRecebimentoPos.tr_capturando ;
            case PROCESSING: return TipoRecebimentoPos.tr_processando ;
            case REFUNDED_DEVOLUTION: return TipoRecebimentoPos.tr_reembolsado ;
            default: return null ;
        }
    }


    public static PaymentStatus getStatus(TipoRecebimentoPos t) {
        switch (t){
            case tr_pendete : return PaymentStatus.PENDING ;
            case tr_confirmado : return PaymentStatus.CONFIRMED ;
            case tr_canelado : return PaymentStatus.CANCELLED ;
            case tr_revertido : return PaymentStatus.REVERSED ;
            case tr_negado: return PaymentStatus.DENIED ;
            case tr_inacessivel: return PaymentStatus.UNREACHABLE ;
            case tr_validando: return PaymentStatus.WAITING_VALIDATION ;
            case tr_capturando: return PaymentStatus.WAITING_CAPTURE ;
            case tr_processando: return PaymentStatus.PROCESSING ;
            case tr_reembolsado: return PaymentStatus.REFUNDED_DEVOLUTION ;
            default: return null ;
        }
    }
}
