package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.ContaView;

import java.util.List;

public interface OnControleContasAbertas {
    void contaViewOk(List<ContaView> contaViews) ;
    void contaViewErro(String msg);
}
