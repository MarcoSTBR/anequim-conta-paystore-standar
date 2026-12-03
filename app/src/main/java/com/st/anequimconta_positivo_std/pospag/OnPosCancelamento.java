package com.st.anequimconta_positivo_std.pospag;

import com.st.anequimconta_positivo_std.entidade.ContaPag;

public interface OnPosCancelamento {
    void onCancelamentoSucess(ContaPag contaPag) ;
    void onCancelamentoErro(String msg) ;

}
