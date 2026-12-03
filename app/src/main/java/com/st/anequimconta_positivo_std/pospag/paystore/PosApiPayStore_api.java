package com.st.anequimconta_positivo_std.pospag.paystore;

import android.content.Context;
import android.content.pm.PackageManager;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import br.com.phoebus.android.payments.api.Payment;
import br.com.phoebus.android.payments.api.exception.ClientException;
import br.com.phoebus.android.payments.api.provider.PaymentProviderApi;
import br.com.phoebus.android.payments.api.provider.PaymentProviderRequest;
import com.st.anequimconta_positivo_std.pospag.OnListPagamentos;
import com.st.anequimconta_positivo_std.pospag.OnListPixPagamentos;
import com.st.anequimconta_positivo_std.pospag.PosApi;
import com.st.anequimconta_positivo_std.pospag.PosFilter;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;
import com.st.anequimconta_positivo_std.pospag.TipoRecebimentoPos;
import com.st.anequimconta_positivo_std.pospag.paystore.utilis.CredentialsUtils;
import com.st.anequimconta_positivo_std.pospag.paystore.utilis.PosTransformaStatusPag;

public class PosApiPayStore_api implements PosApi {

    private Context ctx ;
    private PaymentProviderApi api;
    private PaymentProviderRequest mPaymentRequest;
   // private SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", new Locale("pt", "BR"));

    public PosApiPayStore_api(Context ctx) {
        this.ctx = ctx;
        api = PaymentProviderApi.create(ctx);
    }

    @Override
    public void getList(PosFilter filter, OnListPagamentos listener) {
        try {

            List<PosPagamentoView> list = new ArrayList<>() ;
            mPaymentRequest = new PaymentProviderRequest(CredentialsUtils.getMyAppInfo(ctx, ctx.getPackageManager(), ctx.getPackageName()), new Date());

            if (filter.getDtaInicial() != null)
              mPaymentRequest.setStartDate(filter.getDtaInicial());
            if (filter.getDtaFinal() != null)
              mPaymentRequest.setFinishDate(filter.getDtaFinal());

            mPaymentRequest.setAllResults(true);
            if (filter.getPaymentId() != null){
                mPaymentRequest.setPaymentId(filter.getPaymentId());
            }
            if (filter.getTipoRecebimentoPos().size() > 0){
                List<TipoRecebimentoPos> tpl = filter.getTipoRecebimentoPos() ;
                mPaymentRequest.setStatus(PosTransformaStatusPag.getStatusPaymentStatus(tpl));
            }
            List<Payment> listPayments = api.findAll(mPaymentRequest);
            for (Payment p : listPayments){
                list.add(new PosPagamentoViewPayStore_antigo(p));
            }
            listener.OnSucess(list) ;

        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            listener.OnErro(e.getMessage());
        } catch (ClientException e) {
            e.printStackTrace();
            listener.OnErro(e.getMessage());
        }
    }

    @Override
    public void getPixList(PosFilter filter, OnListPixPagamentos listener) {

    }

}
