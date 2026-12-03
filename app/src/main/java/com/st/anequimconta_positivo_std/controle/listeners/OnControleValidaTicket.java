package com.st.anequimconta_positivo_std.controle.listeners;


import android.content.Intent;

import androidx.annotation.Nullable;

public interface OnControleValidaTicket {
    void startActivityForResult(int requestCode, int resultCode, @Nullable Intent data);

    void ticketRecebido(String obs) ;
    void ticketInvalido(String msg) ;
    void ticketErro(String msg) ;
}
