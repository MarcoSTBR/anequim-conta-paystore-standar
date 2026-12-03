package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.ContaViewPagView;

import java.util.List;

public interface OnControleContasPagas {

    void onControleContasPagasOk(List<ContaViewPagView> l) ;
    void onControleContasPagasErro(String msg) ;
}
