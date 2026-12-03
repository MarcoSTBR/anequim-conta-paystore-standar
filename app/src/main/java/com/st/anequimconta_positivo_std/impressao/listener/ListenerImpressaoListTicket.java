package com.st.anequimconta_positivo_std.impressao.listener;

import java.util.List;


import com.st.anequimconta_positivo_std.entidade.PedidoTiket;

public interface ListenerImpressaoListTicket {
    void ticketOK(List<PedidoTiket> listTickets) ;
    void ticketErro(int cod, String msg) ;
}
