package com.st.anequimconta_positivo_std.pospag.services;

public interface OnCrachaLidoListener {
    void onCrachaDetectado(String codigoUid);
    void onCrachaErro(String msg) ;
    void onCrachaChange(String msg) ;

}
