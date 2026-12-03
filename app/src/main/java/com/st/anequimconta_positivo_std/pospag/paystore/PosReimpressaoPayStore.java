package com.st.anequimconta_positivo_std.pospag.paystore;

import android.content.Context;
import android.content.pm.PackageManager;

import br.com.phoebus.android.payments.api.ErrorData;
import br.com.phoebus.android.payments.api.PaymentClient;
import br.com.phoebus.android.payments.api.ReprintRequest;
import br.com.phoebus.android.payments.api.client.Client;
import br.com.phoebus.android.payments.api.exception.ClientException;
import com.st.anequimconta_positivo_std.impressao.listener.OnControlePosReimpressao;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;
import com.st.anequimconta_positivo_std.pospag.PosReimpressao;
import com.st.anequimconta_positivo_std.pospag.paystore.utilis.CredentialsUtils;

public class PosReimpressaoPayStore implements PosReimpressao {

    private Context ctx ;
    private PaymentClient mPaymentClient ;
    private ReprintRequest reprintRequest ;
    private PosPagamentoView posPagamentoView ;
    private OnControlePosReimpressao onControlePosReimpressao ;

    public PosReimpressaoPayStore(Context ctx) {
        this.ctx = ctx;
    }

    public void reimpressao_api() {
        try {
            mPaymentClient = new PaymentClient();
            reprintRequest = new ReprintRequest();
            reprintRequest.setApplicationInfo(CredentialsUtils.getMyAppInfo(ctx, ctx.getPackageManager(), ctx.getPackageName()));            reprintRequest.setPaymentDate(posPagamentoView.getData());

            mPaymentClient.bind(ctx, new Client.OnConnectionCallback() {
                @Override
                public void onConnected() {
                    startImpressao() ;
                }

                @Override
                public void onDisconnected(boolean b) {
                    onControlePosReimpressao.impressaoErro("Desconectado");
                }
            }) ;

        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            onControlePosReimpressao.impressaoErro(e.getMessage());
        }
    }

    private void startImpressao(){
        try {
            mPaymentClient.reprint(reprintRequest, new PaymentClient.PaymentCallback<Void>() {
                @Override
                public void onSuccess(Void aVoid) {
                    onControlePosReimpressao.impressaoOk();

                }

                @Override
                public void onError(ErrorData errorData) {
                    onControlePosReimpressao.impressaoErro("Reimpressão " + errorData.getPaymentsResponseCode() + " / "
                            + errorData.getAcquirerResponseCode() + " = " + errorData.getResponseMessage());
                }
            });
        } catch (ClientException e) {
            e.printStackTrace();
            onControlePosReimpressao.impressaoErro(e.getMessage()) ;
        }
    }

    @Override
    public void reimpressao(PosPagamentoView posPagamentoView, OnControlePosReimpressao onControlePosReimpressao) {
        this.posPagamentoView = posPagamentoView;
        this.onControlePosReimpressao = onControlePosReimpressao;
        reimpressao_api() ;
    }
}
