package com.st.anequimconta_positivo_std.emissao_nfce.listener;

import com.st.anequimconta_positivo_std.entidade.ContaMultNFCe;

public interface ListenerClienteDestinatario {

    void ok(ContaMultNFCe contaMultNFCe);
    void cancelar(String msg) ;
}
