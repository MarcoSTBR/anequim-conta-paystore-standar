package com.st.anequimconta_positivo_std.pospag;

import java.util.List;

public interface OnListPixPagamentos {
    void OnPixSucess (List<PosPagamentoPixView> l) ;
    void OnPixError (String msg) ;

}
