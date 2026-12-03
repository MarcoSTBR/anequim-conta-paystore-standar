package com.st.anequimconta_positivo_std.pospag.paystore;

import java.util.ArrayList;
import java.util.List;

import com.st.anequimconta_positivo_std.controle.ControleCaixa;
import com.st.anequimconta_positivo_std.controle.ControleConsultaPIX;
import com.st.anequimconta_positivo_std.controle.ControleContaMultPagList;
import com.st.anequimconta_positivo_std.controle.listeners.OnConsultaPIX;
import com.st.anequimconta_positivo_std.controle.listeners.OnControleContaMultPagList;
import com.st.anequimconta_positivo_std.entidade.Caixa;
import com.st.anequimconta_positivo_std.pospag.OnListPagamentos;
import com.st.anequimconta_positivo_std.pospag.OnListPixPagamentos;
import com.st.anequimconta_positivo_std.pospag.PosApi;
import com.st.anequimconta_positivo_std.pospag.PosFilter;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoPixView;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;
import com.st.anequimconta_positivo_std.tipos.TipoModalidade;
import com.st.anequimconta_positivo_std.ui.FragmentListCartao;
import com.st.anequimconta_positivo_std.ui.FragmentListPix;
import com.st.anequimconta_positivo_std.util.UtilSet;

public class PosApiPay implements PosApi {

    private FragmentListCartao ctx ;
    private FragmentListPix ctxPix ;

    public PosApiPay(FragmentListCartao ctx) {
        this.ctx = ctx;
    }

    public PosApiPay(FragmentListPix ctxPix) {
        this.ctxPix = ctxPix;
    }

    @Override
    public void getList(PosFilter filter, OnListPagamentos listener) {
        new ControleCaixa(ctx.getActivity()) {
            @Override
            public void caixaAberto(Caixa c) {
                new ControleContaMultPagList(ctx.getActivity(), new OnControleContaMultPagList() {
                    @Override
                    public void ok(List<ControleContaMultPagList.PagamentoView> ls) {
                        List<PosPagamentoView> l = new ArrayList<PosPagamentoView>();
                        for (ControleContaMultPagList.PagamentoView p : ls){
                            l.add(new PosPagamentoViewPayStore(p.getContaPag(), p.getModalidade())) ;
                        }
                        listener.OnSucess(l);
                    }

                    @Override
                    public void erro(String msg) {
                        listener.OnErro(msg);
                    }
                }).getCaixa(c);
            }

            @Override
            public void caixaFechado() {
                listener.OnErro("Caixa Fechado!");
            }

            @Override
            public void caixaErro(String msg) {
                listener.OnErro(msg);
            }
        }.getCaixaAberto(UtilSet.getUsuarioId(ctx.getActivity()));
        // listenerPix.OnPixSucess();
    }

    @Override
    public void getPixList(PosFilter filter, OnListPixPagamentos listener) {
        new ControleCaixa(ctxPix.getActivity()) {
            @Override
            public void caixaAberto(Caixa c) {
                new ControleContaMultPagList(ctxPix.getActivity(), new OnControleContaMultPagList() {
                    @Override
                    public void ok(List<ControleContaMultPagList.PagamentoView> ls) {
                        List<ControleContaMultPagList.PagamentoView> somentePix = new ArrayList<>() ;
                        for (ControleContaMultPagList.PagamentoView p : ls){
                            if (p.getModalidade().getTipoModalidade() == TipoModalidade.pgPIX)
                               somentePix.add(p) ;

                        }
                        setpagamentoPix(somentePix, listener) ;
                    }

                    @Override
                    public void erro(String msg) {
                        listener.OnPixError(msg);
                    }
                }).getCaixa(c);
            }

            @Override
            public void caixaFechado() {
                listener.OnPixError("Caixa Fechado!");
            }

            @Override
            public void caixaErro(String msg) {
                listener.OnPixError(msg);
            }
        }.getCaixaAberto(UtilSet.getUsuarioId(ctxPix.getActivity()));
       // listenerPix.OnPixSucess();
    }

    private void setpagamentoPix(List<ControleContaMultPagList.PagamentoView> ls, OnListPixPagamentos listener) {
        new ControleConsultaPIX(ctxPix.getActivity(), ls, new OnConsultaPIX() {
            @Override
            public void ConsultaPix(List<PosPagamentoPixView> l) {
                listener.OnPixSucess(l);

            }

            @Override
            public void ConsultaPixErro(String msg) {
                listener.OnPixError(msg);

            }
        }).executar();
    }






}
