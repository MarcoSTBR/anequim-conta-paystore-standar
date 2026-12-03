package com.st.anequimconta_positivo_std.pospag;

import com.st.anequimconta_positivo_std.entidade.ContaPag;

public interface PosPagamentoPix {

    void pagamento(ContaPag pag, OnPosPagamentoPix onPosPagamentoPix) ;
    void cancelamento(ContaPag pag, OnPosCancelamentoPix onPosCancelamentoPix) ;


}
