package com.st.anequimconta_positivo_std.adapter.listeners;


import com.st.anequimconta_positivo_std.entidade.Produto;

public interface ListenerAdapterProduto {
    void OnAddProduto(Produto produto) ;
    void OnChange(Produto produto) ;
    void OnProdutoErro(String msg) ;
}
