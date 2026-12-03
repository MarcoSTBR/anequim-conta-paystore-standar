package com.st.anequimconta_positivo_std.pospag.paystore;


import com.st.anequimconta_positivo_std.entidade.ContaPag;
import com.st.anequimconta_positivo_std.entidade.Modalidade;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;

import java.util.Date;

public class PosPagamentoViewPayStore implements PosPagamentoView {

    private ContaPag contaPag;
    private Modalidade modaldide ;

    public PosPagamentoViewPayStore(ContaPag contaPag, Modalidade modaldide) {
        this.contaPag = contaPag;
        this.modaldide = modaldide ;
    }

    @Override
    public String getId() {
        return contaPag.getUUID();
    }

    @Override
    public String getBandeiraNome() {
        return modaldide.getDescricao();
    }

    @Override
    public String getDescricaoStatus() {
        if (contaPag.getSTATUS() == 1)
           return "RECEBIDO";
        else return "CANCELADO";
    }

    @Override
    public String getLast4Digits() {
        return contaPag.getUUID().substring(1, 4) ;
    }

    @Override
    public Date getData() {
        return new Date();
    }

    @Override
    public Double getValor() {
        return contaPag.getVALOR();
    }
}
