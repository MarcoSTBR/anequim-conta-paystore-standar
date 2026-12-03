package com.st.anequimconta_positivo_std.impressao.controle;

import android.app.Activity;

import com.st.anequimconta_positivo_std.entidade.ContaViewPagView;
import com.st.anequimconta_positivo_std.impressao.ContaViewPagBitMap;
import com.st.anequimconta_positivo_std.impressao.l300.ImpressaoBitmapL300;
import com.st.anequimconta_positivo_std.impressao.listener.ListenerImpressaoBipMap;
import com.st.anequimconta_positivo_std.impressao.listener.OnControleImpContaPagView;
import com.st.anequimconta_positivo_std.impressao.listener.OnImpressaoBitMap;
import com.st.anequimconta_positivo_std.ui.FragmentContasPagas;
import com.st.anequimconta_positivo_std.ui.FragmentPagamento;

public class ControleImpContaPagView {

    private Activity ctx ;
    private OnControleImpContaPagView onControleImpContaPagView ;
    private OnImpressaoBitMap onImpressaoBitMap ;

    public ControleImpContaPagView(FragmentPagamento act, OnControleImpContaPagView onControleImpContaPagView) {
        this.ctx = act.getActivity();
        this.onControleImpContaPagView = onControleImpContaPagView;
        onImpressaoBitMap = new ImpressaoBitmapL300(act.getActivity(), new ListenerImpressaoBipMap() {
            @Override
            public void imprimirBitMapOk() {
                onControleImpContaPagView.controleImpContaPagViewOk();
            }

            @Override
            public void imprimirBitMapErro(String msg) {
                onControleImpContaPagView.controleImpContaPagViewErro(msg);
            }
        }) ;
    }

    public ControleImpContaPagView(FragmentContasPagas act, OnControleImpContaPagView onControleImpContaPagView) {
        this.ctx = act.getActivity();
        this.onControleImpContaPagView = onControleImpContaPagView;
        onImpressaoBitMap = new ImpressaoBitmapL300(act.getActivity(), new ListenerImpressaoBipMap() {
            @Override
            public void imprimirBitMapOk() {
                onControleImpContaPagView.controleImpContaPagViewOk();
            }

            @Override
            public void imprimirBitMapErro(String msg) {
                onControleImpContaPagView.controleImpContaPagViewErro(msg);
            }
        }) ;
    }



    public void imprimir(ContaViewPagView contaViewPagView){
        onImpressaoBitMap.imprimirBitMap(new ContaViewPagBitMap(ctx, contaViewPagView).getBitMap(350, 20));
    }

}
