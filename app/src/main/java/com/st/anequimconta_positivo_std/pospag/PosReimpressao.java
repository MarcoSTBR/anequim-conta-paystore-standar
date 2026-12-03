package com.st.anequimconta_positivo_std.pospag;

import com.st.anequimconta_positivo_std.impressao.listener.OnControlePosReimpressao;

public interface PosReimpressao {
    void reimpressao(PosPagamentoView posPagamentoView, OnControlePosReimpressao onControlePosReimpressao) ;
}
