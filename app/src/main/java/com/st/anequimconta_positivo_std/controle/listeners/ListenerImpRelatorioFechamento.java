package com.st.anequimconta_positivo_std.controle.listeners;

import android.graphics.Bitmap;

public interface ListenerImpRelatorioFechamento {
    void ImpRelatorioFechamentoOk(Bitmap bitmap) ;
    void ImpRelatorioFechamentoErro(String msg) ;

}
