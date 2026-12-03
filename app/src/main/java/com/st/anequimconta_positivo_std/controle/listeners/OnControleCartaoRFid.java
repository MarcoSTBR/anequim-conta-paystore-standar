package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.CartaoRFid;

public interface OnControleCartaoRFid {
    void OnControleRFid(CartaoRFid rfid) ;
    void OnControleRFidErro(String msg) ;
}
