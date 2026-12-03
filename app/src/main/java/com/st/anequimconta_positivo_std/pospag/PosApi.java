package com.st.anequimconta_positivo_std.pospag;

public interface PosApi {
    void getList(PosFilter filter, OnListPagamentos listener) ;
    void getPixList(PosFilter filter, OnListPixPagamentos listener) ;
}
