package com.st.anequimconta_positivo_std.controle.listeners;

public interface ListenerControleLiberacaoAcesso {
    void acessoOk(int usuario_id) ;
    void acessoErro(String msg) ;
}
