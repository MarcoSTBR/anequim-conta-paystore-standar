package com.st.anequimconta_positivo_std.controle.listeners;

import com.st.anequimconta_positivo_std.entidade.PedidoView;

import org.json.JSONArray;

import java.util.List;

public interface OnControleEnvioPedidos {
    void envioOk(JSONArray req, List<PedidoView> l) ;
    void envioChange(String msg) ;
    void envioErro(String msg) ;
}
