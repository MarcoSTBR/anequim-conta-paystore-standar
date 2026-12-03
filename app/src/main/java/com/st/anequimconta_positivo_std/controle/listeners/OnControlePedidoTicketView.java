package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.PedidoTicketView;

import java.util.List;

public interface OnControlePedidoTicketView {
    void onControleContaTicketViewOk(List<PedidoTicketView> l) ;
    void onControleContaTicketViewErro(String msg) ;
}
