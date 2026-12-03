package com.st.anequimconta_positivo_std.controle.listeners;

import java.util.List;

import com.st.anequimconta_positivo_std.entidade.PedidoTiket;

public interface ListenerControleExportTicket {
    void ControleExportTicketOk(List<PedidoTiket> l) ;
    void ControleExportTicketErro(String msg) ;

}
