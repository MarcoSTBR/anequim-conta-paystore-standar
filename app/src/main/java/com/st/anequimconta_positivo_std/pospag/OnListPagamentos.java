package com.st.anequimconta_positivo_std.pospag;

import java.util.List;

public interface OnListPagamentos {
    void OnSucess (List<PosPagamentoView> l) ;
    void OnErro (String msg) ;

}
