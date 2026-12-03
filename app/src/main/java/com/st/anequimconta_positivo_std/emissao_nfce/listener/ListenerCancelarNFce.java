package com.st.anequimconta_positivo_std.emissao_nfce.listener;


import com.st.anequimconta_positivo_std.entidade.ContaMultNFCe;

public interface ListenerCancelarNFce {
    void ok(ContaMultNFCe nfCe) ;
    void erro(String msg) ;
}
