package com.st.anequimconta_positivo_std.controle.listeners;

import android.graphics.Bitmap;

public interface OnControleTicket {

    void impTicketOk() ;
    void impTicketChange(String msg, Bitmap bitMap);
    void impTicketErro(String msg) ;
}
