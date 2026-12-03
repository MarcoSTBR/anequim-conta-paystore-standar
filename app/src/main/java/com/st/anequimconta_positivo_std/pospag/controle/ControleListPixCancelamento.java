package com.st.anequimconta_positivo_std.pospag.controle;

import android.app.Activity;

import com.st.anequimconta_positivo_std.conexao.ConexaoContaPag;
import com.st.anequimconta_positivo_std.conexao.ConexaoContaPagEdit;
import com.st.anequimconta_positivo_std.conexao.ConexaoRecebimentoPixPos;
import com.st.anequimconta_positivo_std.daoclass.DaoFilter;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.entidade.ContaPag;
import com.st.anequimconta_positivo_std.entidade.RecebimentoPosPix;
import com.st.anequimconta_positivo_std.pospag.OnPosCancelamentoPix;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoPix;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoPixView;
import com.st.anequimconta_positivo_std.pospag.paystore.PosPagamentoPixPayStore;
import com.st.anequimconta_positivo_std.ui.FragmentListPix;

import org.json.JSONException;

import java.net.MalformedURLException;
import java.util.List;

public abstract class ControleListPixCancelamento {

    private Activity ctx ;
    private PosPagamentoPixView pag ;
    private PosPagamentoPix posPagamento;

    public ControleListPixCancelamento(FragmentListPix f) {
        this.ctx = f.getActivity();
        posPagamento = new PosPagamentoPixPayStore(f.getActivity()) ;
    }

    public void executar(PosPagamentoPixView pag){
        this.pag = pag;
        verificaPermissao() ;
    }

    private void verificaPermissao(){
        startCancelamento() ;
    }

    private void startCancelamento(){
        DaoFilters f = new DaoFilters();
        f.add(new DaoFilter("PAGAMENTO_UUID", "=", pag.getTx_id()));

        try {
            new ConexaoRecebimentoPixPos(ctx, f, "") {
                @Override
                public void recebimentoPixPosOk(List<RecebimentoPosPix> l) {
                    if (l.size() > 0){
                        setContaPagamento(l.get(0)) ;
                    } else cancelamentoPixErro("Recebimento Não Encontrado!");
                }

                @Override
                public void recebimentoPixPosErro(String msg) {
                    cancelamentoPixErro(msg);
                }
            }.execute();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            cancelamentoPixErro(e.getMessage());
        }
    }

    private void setContaPagamento(RecebimentoPosPix recebimentoPosPix){
        DaoFilters f = new DaoFilters();
        f.add(new DaoFilter("CONTA_PAG_UUID", "=", recebimentoPosPix.getCONTA_PAG_UUID()));
        try {
            new ConexaoContaPag(ctx, f, "") {
                @Override
                public void conexaoContaPagOk(List<ContaPag> l) {
                    if (l.size() >0) {
                        controleCancelar(l.get(0)) ;
                    } else conexaoContaPagErro("Pagamento Não Encontrado!") ;
                }

                @Override
                public void conexaoContaPagErro(String msg) {
                    cancelamentoPixErro(msg);

                }
            }.executar();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            cancelamentoPixErro(e.getMessage());
        }
    }

    private void controleCancelar(ContaPag contaPag) {
        posPagamento.cancelamento(contaPag , new OnPosCancelamentoPix() {

            @Override
            public void onCancelamentoPixSucess(ContaPag it) {
                cancelarWeb(contaPag);
            }

            @Override
            public void onCancelamentoPixError(String msg) {
                cancelamentoPixErro(msg);
            }

        });

    }

    private void cancelarWeb(ContaPag contaPag) {
        contaPag.setSTATUS(0);
        try {
            new ConexaoContaPagEdit(ctx, contaPag) {
                @Override
                public void conexaoContaPagOk(ContaPag pag) {
                    cancelamentoPixOk();
                }

                @Override
                public void conexaoContaPagErro(String msg) {
                    cancelamentoPixErro(msg);
                }
            }.executar();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            cancelamentoPixErro(e.getMessage());
        } catch (JSONException e) {
            e.printStackTrace();
            cancelamentoPixErro(e.getMessage());
        }

    }

    public abstract void cancelamentoPixOk() ;
    public abstract void cancelamentoPixErro(String msg) ;
}
