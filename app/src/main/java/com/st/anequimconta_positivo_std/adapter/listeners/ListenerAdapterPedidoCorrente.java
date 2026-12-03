package com.st.anequimconta_positivo_std.adapter.listeners;

import com.st.anequimconta_positivo_std.entidade.PedidoView;

public interface ListenerAdapterPedidoCorrente {
    void pedidoSelecionado(PedidoView pedidoView);
    void apagarPedido(PedidoView pedidoView);
}
