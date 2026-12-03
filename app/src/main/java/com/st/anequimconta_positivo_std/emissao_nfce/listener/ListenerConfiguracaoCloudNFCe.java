package com.st.anequimconta_positivo_std.emissao_nfce.listener;

public interface ListenerConfiguracaoCloudNFCe {

    void ok(String token) ;
    void erro(int cod, String msg) ;
}
