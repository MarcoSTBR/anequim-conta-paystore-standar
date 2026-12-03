package com.st.anequimconta_positivo_std.pospag.controle;

import android.content.Context;

import com.st.anequimconta_positivo_std.pospag.paystore.OnPosPagConnect;
import com.st.anequimconta_positivo_std.pospag.paystore.PosClientBuilder;
import com.st.anequimconta_positivo_std.pospag.paystore.PosClient;

public class ControlePosConected {

    private static ControlePosConected controlePosConected;

    public static ControlePosConected getControlePagConected(Context ctx) {
        if (controlePosConected == null) {
            controlePosConected = new ControlePosConected(ctx);
            return controlePosConected;
        } else return controlePosConected;
    }

    private Context ctx;

    public ControlePosConected(Context ctx) {
        this.ctx = ctx;
    }

    public void executar(OnPosPagConnect onPosPagConnect) {
        PosClient posClient = new PosClientBuilder(ctx).getPosClient() ;
        posClient.conected(onPosPagConnect);
    }

}
