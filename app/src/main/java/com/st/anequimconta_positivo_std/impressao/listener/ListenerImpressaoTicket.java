package com.st.anequimconta_positivo_std.impressao.listener;

import com.st.anequimconta_positivo_std.entidade.PedidoTiket;

public interface ListenerImpressaoTicket {
    void ticketOK(PedidoTiket vt) ;
    void ticketErro(int cod, String msg) ;
}
