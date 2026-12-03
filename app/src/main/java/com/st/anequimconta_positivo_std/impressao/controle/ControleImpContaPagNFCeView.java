package com.st.anequimconta_positivo_std.impressao.controle;

import android.app.Activity;

import com.st.anequimconta_positivo_std.entidade.ContaViewPagView;
import com.st.anequimconta_positivo_std.impressao.listener.OnControleImpContaPagView;
import com.st.anequimconta_positivo_std.ui.FragmentContasPagas;
import com.st.anequimconta_positivo_std.ui.FragmentPagamento;

public class ControleImpContaPagNFCeView {

    private Activity ctx ;
    private OnControleImpContaPagView onControleImpContaPagView ;

    public ControleImpContaPagNFCeView(FragmentPagamento f, OnControleImpContaPagView onControleImpContaPagView) {
        this.ctx = f.getActivity();
        this.onControleImpContaPagView = onControleImpContaPagView;
    }

    public ControleImpContaPagNFCeView(FragmentContasPagas f, OnControleImpContaPagView onControleImpContaPagView) {
        this.ctx = f.getActivity();
        this.onControleImpContaPagView = onControleImpContaPagView;
    }

    public void imprimir(ContaViewPagView contaViewPagView){
        onControleImpContaPagView.controleImpContaPagViewErro("Sem contrato de serviço de NFCe!");
    }



}
