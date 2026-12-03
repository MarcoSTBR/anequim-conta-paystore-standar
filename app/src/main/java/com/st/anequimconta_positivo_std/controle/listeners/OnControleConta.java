package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.Conta;

import java.util.List;

public interface OnControleConta {
    void contasOk(List<Conta> l) ;
    void contaErro(String msg) ;
}
