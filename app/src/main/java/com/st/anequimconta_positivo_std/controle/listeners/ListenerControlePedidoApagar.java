package com.st.anequimconta_positivo_std.controle.listeners;

public interface ListenerControlePedidoApagar {

    void pedidoApagado(int quantidadeRestante) ;
    void pedidoApagarErro(String msg) ;

}
