package com.st.anequimconta_positivo_std.pospag;


import com.st.anequimconta_positivo_std.entidade.ContaPag;

public interface OnPosCancelamentoPix {
    void onCancelamentoPixSucess(ContaPag it) ;
    void onCancelamentoPixError(String msg) ;
}
