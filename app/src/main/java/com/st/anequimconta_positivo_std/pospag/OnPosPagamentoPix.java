package com.st.anequimconta_positivo_std.pospag;


import com.st.anequimconta_positivo_std.entidade.ContaPag;

public interface OnPosPagamentoPix {

    void onPixSucess(ContaPag it) ;
    void onPixError(String msg) ;
}
