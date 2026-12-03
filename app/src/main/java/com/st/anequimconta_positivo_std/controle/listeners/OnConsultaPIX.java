package com.st.anequimconta_positivo_std.controle.listeners;

import java.util.List;

import com.st.anequimconta_positivo_std.pospag.PosPagamentoPixView;

public interface OnConsultaPIX {

    void ConsultaPix(List<PosPagamentoPixView> l) ;
    void ConsultaPixErro(String msg) ;

}
