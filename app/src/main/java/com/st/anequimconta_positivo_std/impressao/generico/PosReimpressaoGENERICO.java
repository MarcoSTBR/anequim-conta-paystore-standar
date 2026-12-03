package com.st.anequimconta_positivo_std.impressao.generico;

import android.content.Context;

import com.st.anequimconta_positivo_std.impressao.listener.OnControlePosReimpressao;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;
import com.st.anequimconta_positivo_std.pospag.PosReimpressao;

public class PosReimpressaoGENERICO implements PosReimpressao {
    private Context ctx ;
    private PosPagamentoView posPagamentoView ;
    private OnControlePosReimpressao onControlePosReimpressao ;
    public PosReimpressaoGENERICO(Context ctx, PosPagamentoView posPagamentoView, OnControlePosReimpressao onControlePosReimpressao) {
        this.ctx = ctx;
        this.posPagamentoView = posPagamentoView;
        this.onControlePosReimpressao = onControlePosReimpressao;
    }
    @Override
    public void reimpressao(PosPagamentoView posPagamentoView, OnControlePosReimpressao onControlePosReimpressao) {
        onControlePosReimpressao.impressaoErro("Reimpressão não habilitada para este terminal!");
    }
}
