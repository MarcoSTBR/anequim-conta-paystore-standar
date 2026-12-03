package com.st.anequimconta_positivo_std.pospag;

public enum PosPagType {

    posNenhum("Nenhum"), posStore("PayStore") ;

    public String valor;

    public static PosPagType getValor(String s){
        for (PosPagType p : PosPagType.values()){
            if (p.valor.equals(s))
            return p ;
        }
        throw new IllegalArgumentException() ;
    }
    PosPagType(String valor) {
        this.valor = valor;
    }
}
