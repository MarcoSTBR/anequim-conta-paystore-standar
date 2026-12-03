package com.st.anequimconta_positivo_std.controle.listeners;

import android.graphics.Bitmap;

public interface OnControleComandaRemota {
    void comandaOk() ;
    void comandaChange(String msg, Bitmap bitmap) ;
    void comandaErro(String msg) ;

}
