package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.ContaView;

import java.util.List;

public interface OnControleContasView {

    void controleContaViewOk(List<ContaView> contaViews) ;
    void controleContaViewErro(String msg) ;

}
