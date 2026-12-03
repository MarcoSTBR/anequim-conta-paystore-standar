package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.ContaView;

public interface OnControleContaView {

    void controleContaViewOk(ContaView contaView) ;
    void controleContaViewErro(String msg) ;

}
