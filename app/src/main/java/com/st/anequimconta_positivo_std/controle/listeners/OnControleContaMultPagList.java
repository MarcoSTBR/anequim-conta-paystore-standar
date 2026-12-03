package com.st.anequimconta_positivo_std.controle.listeners;

import java.util.List;

import com.st.anequimconta_positivo_std.controle.ControleContaMultPagList;

public interface OnControleContaMultPagList {

    void ok(List<ControleContaMultPagList.PagamentoView> ls) ;
    void erro(String msg) ;
}
