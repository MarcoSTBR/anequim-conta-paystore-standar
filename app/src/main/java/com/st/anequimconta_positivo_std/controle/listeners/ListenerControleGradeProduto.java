package com.st.anequimconta_positivo_std.controle.listeners;


import com.st.anequimconta_positivo_std.entidade.Produto;

public interface ListenerControleGradeProduto {

    void OnProdutoAdd(Produto p) ;
    void OnErro(String msg) ;
}
