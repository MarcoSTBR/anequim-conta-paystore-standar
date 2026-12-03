package com.st.anequimconta_positivo_std.daoclass;

public enum DaoPrimaryKeyTipo {
    tpkNormal("normal"), tpkMax("max"), tpkSerial("serial"), tpkUUID("uuid");

    public String descricao;

    DaoPrimaryKeyTipo(String d) {
        descricao = d ;
    }

}
