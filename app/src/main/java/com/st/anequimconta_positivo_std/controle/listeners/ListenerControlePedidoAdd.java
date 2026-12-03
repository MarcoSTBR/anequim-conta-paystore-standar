package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.Pedido;

public interface ListenerControlePedidoAdd {

    void pedidoOk(Pedido pedido) ;
    void pedidoErro(String msg) ;

}
