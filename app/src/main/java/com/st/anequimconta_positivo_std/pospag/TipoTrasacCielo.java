package com.st.anequimconta_positivo_std.pospag;

public enum TipoTrasacCielo {

    DEBIT("DEBIT"), CREDIT("CREDIT"), PIX("PIX"), VOUCHER("VOUCHER");

    public String valor ;

    TipoTrasacCielo(String valor) {
        this.valor = valor;
    }
}
