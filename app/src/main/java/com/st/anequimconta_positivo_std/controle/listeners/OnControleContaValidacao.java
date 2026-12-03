package com.st.anequimconta_positivo_std.controle.listeners;

public interface OnControleContaValidacao {
    void contaValidOk() ;
    void contaValidFechada() ;
    void contaValidErro(String msg) ;

}
