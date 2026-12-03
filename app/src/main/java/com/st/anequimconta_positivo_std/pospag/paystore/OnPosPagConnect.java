package com.st.anequimconta_positivo_std.pospag.paystore;

import com.st.anequimconta_positivo_std.pospag.PosPagType;

public interface OnPosPagConnect {
    void connected(PosPagType tipo) ;
    void erro(String msg) ;
}
