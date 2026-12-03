package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.Conta;
import com.st.anequimconta_positivo_std.entidade.ContaPag;

import java.util.List;

public interface OnControlePagamento {
    void contasList(List<Conta> l) ;
    void pagamentoList(List<ContaPag> l) ;
    void total(Double total, Double totalApagar, Double TotalPago) ;
    void pagamentoErro(String msg) ;
}
