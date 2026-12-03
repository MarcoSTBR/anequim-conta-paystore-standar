package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.ContaMult;

public interface OnControleFechamentoContas {

    void controleFechamentoContasOk(ContaMult contaMult) ;
    void controleFechamentoContasErro(String msg) ;

}
