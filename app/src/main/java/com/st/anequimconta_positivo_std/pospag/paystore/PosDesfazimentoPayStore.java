package com.st.anequimconta_positivo_std.pospag.paystore;

import android.content.Context;
import android.content.pm.PackageManager;

import br.com.phoebus.android.payments.api.ErrorData;
import br.com.phoebus.android.payments.api.PaymentClient;
import br.com.phoebus.android.payments.api.PaymentRequestV2;
import br.com.phoebus.android.payments.api.PaymentV2;
import br.com.phoebus.android.payments.api.client.Client;
import br.com.phoebus.android.payments.api.exception.ClientException;
import com.st.anequimconta_positivo_std.pospag.OnPosDesfazimento;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;
import com.st.anequimconta_positivo_std.pospag.paystore.utilis.CredentialsUtils;

public class PosDesfazimentoPayStore implements PosDesfazimento {

    private Context ctx;
    private OnPosDesfazimento onPosDesfazimento;

    private PaymentRequestV2 paymentRequestV2;
    private PaymentClient paymentClient ;
    private PosPagamentoView posPagamentoView ;


    public PosDesfazimentoPayStore(Context ctx, OnPosDesfazimento onPosDesfazimento) {
        this.ctx = ctx;
        this.onPosDesfazimento = onPosDesfazimento;
    }


    @Override
    public void desfazerPayment(PosPagamentoView p) {
        posPagamentoView = p ;
        try {
            paymentRequestV2 = new PaymentRequestV2();
            paymentRequestV2.setAppTransactionId(String.valueOf(p.getId()));
            paymentRequestV2.setAppInfo(CredentialsUtils.getMyAppInfo(ctx, ctx.getPackageManager(), ctx.getPackageName()));
            paymentRequestV2.setShowReceiptView(true);
            paymentRequestV2.setTokenizeCard(false);
            paymentRequestV2.setOperationMethodAllowed(99);
            startDesfazimento() ;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            onPosDesfazimento.desfazimentoErro(e.getMessage());
        }
    }

    private void startDesfazimento(){
            paymentClient = new PaymentClient();
            paymentClient.bind(ctx, new Client.OnConnectionCallback() {
                @Override
                public void onConnected() {
                    startConfirmarDesfazimento();
                }

                @Override
                public void onDisconnected(boolean b) {
                    onPosDesfazimento.desfazimentoErro("Client desconectado!");

                }
            });

     }

   private void startConfirmarDesfazimento() {
       try {
           paymentClient.cancelPayment(posPagamentoView.getId(), new PaymentClient.PaymentCallback<PaymentV2>() {
               @Override
               public void onSuccess(PaymentV2 paymentV2) {
                   onPosDesfazimento.desfazimentoOK(posPagamentoView);
               }

               @Override
               public void onError(ErrorData errorData) {
                   onPosDesfazimento.desfazimentoErro("Start " + errorData.getPaymentsResponseCode() + " / "
                           + errorData.getAcquirerResponseCode() + " = " + errorData.getResponseMessage());

               }
           });
       } catch (ClientException e) {
           e.printStackTrace();
           onPosDesfazimento.desfazimentoErro(e.getMessage());
       }
   }

}