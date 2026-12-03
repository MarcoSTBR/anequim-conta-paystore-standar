package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.Conta;

public interface OnControleAddPedido {

    void numeroPedidoLiberado(String num) ;
    void numeroPedidoTravado(Conta conta) ;
    void numeroPedidoErro(String msg) ;
}
