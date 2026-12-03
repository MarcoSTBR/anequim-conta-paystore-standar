package com.st.anequimconta_positivo_std.pospag;

import com.st.anequimconta_positivo_std.entidade.ContaPag;

public interface PosPagamento {
    void pagamento(ContaPag pag, OnPosPagamento onPosPagamento) ;
    void cancelamento(ContaPag pag, OnPosCancelamento onPosCancelamento ) ;

}
