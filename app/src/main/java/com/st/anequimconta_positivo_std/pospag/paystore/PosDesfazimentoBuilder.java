package com.st.anequimconta_positivo_std.pospag.paystore;

import android.content.Context;
import com.st.anequimconta_positivo_std.pospag.OnPosDesfazimento;

public class PosDesfazimentoBuilder {
    private Context ctx ;

    private OnPosDesfazimento onPosDesfazimento ;

    public PosDesfazimentoBuilder(Context ctx, OnPosDesfazimento onPosDesfazimento) {
        this.ctx = ctx;
        this.onPosDesfazimento = onPosDesfazimento;
    }

    public PosDesfazimento getPosdesfazimento(){
        return new PosDesfazimentoPayStore(ctx, onPosDesfazimento) ;
    }
}
