package com.st.anequimconta_positivo_std.pospag.paystore;

import android.content.Context;


public class PosClientBuilder {
    private Context ctx;

    public PosClientBuilder(Context ctx) {
        this.ctx = ctx;
    }

    public PosClient getPosClient() {
            return new PosClientPayStore(ctx);
    }


}
