package com.st.anequimconta_positivo_std.controle.listeners;


import com.st.anequimconta_positivo_std.entidade.PedidoItem;

public interface ListenrControleVenda {
    void vendaOk(PedidoItem it) ;
    void vendaErro(String msg) ;

}
