package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.Modalidade;

import java.util.List;

public interface OnControleModalidade {
    void controleModalidadeOk(List<Modalidade> l) ;
    void controleModalidadeErro(String msg) ;
}
