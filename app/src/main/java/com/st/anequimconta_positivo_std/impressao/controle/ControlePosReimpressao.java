package com.st.anequimconta_positivo_std.impressao.controle;

import com.st.anequimconta_positivo_std.impressao.listener.OnControlePosReimpressao;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;
import com.st.anequimconta_positivo_std.pospag.PosReimpressao;
import com.st.anequimconta_positivo_std.pospag.paystore.PosReimpressaoPayStore;
import com.st.anequimconta_positivo_std.ui.FragmentListCartao;

public class ControlePosReimpressao {

    private final String TAG = "reimpressao" ;
    private FragmentListCartao ctx ;
    private PosReimpressao posReimpressao = null ;

    public ControlePosReimpressao(FragmentListCartao ctx) {
        this.ctx = ctx;
        posReimpressao = new PosReimpressaoPayStore(ctx.getActivity());
    }

    public void reimpressao(PosPagamentoView pag, OnControlePosReimpressao onControlePosReimpressao){
        posReimpressao.reimpressao(pag, onControlePosReimpressao);
    }
}
