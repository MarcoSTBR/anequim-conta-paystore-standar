package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.ContaMultView;

public interface OnControleContaMultView {

    void ControleContaMultViewOk(ContaMultView vc) ;
    void ControleContaMultViewErro(String msg) ;
}
