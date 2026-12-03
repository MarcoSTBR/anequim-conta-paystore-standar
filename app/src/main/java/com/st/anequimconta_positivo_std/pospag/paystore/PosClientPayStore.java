package com.st.anequimconta_positivo_std.pospag.paystore;

import android.content.Context;

import br.com.phoebus.android.payments.api.PaymentClient;
import br.com.phoebus.android.payments.api.client.Client;
import com.st.anequimconta_positivo_std.pospag.OnPosPagPendencias;
import com.st.anequimconta_positivo_std.pospag.PosPagType;


public class PosClientPayStore implements PosClient, OnPosPagPendencias {
    private Context ctx ;

    private PaymentClient paymentClient ;

    private OnPosPagConnect onPosPagConnect ;
    public PosClientPayStore(Context ctx) {
        this.ctx = ctx;
    }

    @Override
    public void conected(OnPosPagConnect onPosPagConnect) {
        this.onPosPagConnect = onPosPagConnect ;
        paymentClient = new PaymentClient();
        try {

        paymentClient.bind(ctx, new Client.OnConnectionCallback() {
            @Override
            public void onConnected() {
                verificaPendencias();
            }

            @Override
            public void onDisconnected(boolean b) {
                onPosPagConnect.erro("PayStore Não Conectado");
            }
        }) ;
        } catch (RuntimeException e){
            e.printStackTrace();
            onPosPagConnect.erro("PayStore Não Instalado!");
        }

    }

    private void verificaPendencias() {
        new PosPendencias(ctx, new PosApiPayStore_api(ctx), this).pendencias();
    }


    @Override
    public void pendenciasOk() {
        onPosPagConnect.connected(PosPagType.posStore) ;
    }

    @Override
    public void erroPendencias(String msg) {
        onPosPagConnect.erro(msg);
    }
}
