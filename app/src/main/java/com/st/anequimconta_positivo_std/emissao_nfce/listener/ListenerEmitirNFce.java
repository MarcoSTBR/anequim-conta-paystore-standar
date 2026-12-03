package com.st.anequimconta_positivo_std.emissao_nfce.listener;

import com.st.anequimconta_positivo_std.entidade.ContaMultNFCe;

public interface ListenerEmitirNFce {
    void ok(ContaMultNFCe vnfc) ;
    void erro(String msg) ;
}
