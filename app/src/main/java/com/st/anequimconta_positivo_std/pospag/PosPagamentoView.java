package com.st.anequimconta_positivo_std.pospag;

import java.util.Date;

public interface PosPagamentoView {
    String getId();
    String getBandeiraNome();
    String getDescricaoStatus();
    String getLast4Digits();
    Date getData();
    Double getValor();
}
