package com.st.anequimconta_positivo_std.pospag;

public interface OnPosDesfazimento {
    void desfazimentoOK(PosPagamentoView pay) ;
    void desfazimentoErro(String msg) ;

}
