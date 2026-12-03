package com.st.anequimconta_positivo_std.impressao;

import java.util.List;

import com.st.anequimconta_positivo_std.entidade.PedidoTiket;
import com.st.anequimconta_positivo_std.impressao.listener.ListenerImpressaoListTicket;


public interface ImpressoraListTicket {
     void imprimirTickets(List<PedidoTiket> tickets, ListenerImpressaoListTicket listenerImpressaoListTicket) ;

}
