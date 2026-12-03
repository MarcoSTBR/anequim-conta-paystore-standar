package com.st.anequimconta_positivo_std.emissao_nfce.listener;

import java.util.Date;

public interface ListenerCloudNFCeCertificado {
    void ok(String msg, Date validade) ;
    void erro(int cod, String msg) ;
}
