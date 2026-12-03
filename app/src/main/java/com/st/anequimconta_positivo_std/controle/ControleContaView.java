package com.st.anequimconta_positivo_std.controle;

import android.app.Activity;

import com.st.anequimconta_positivo_std.conexao.ConexaoContaView;
import com.st.anequimconta_positivo_std.controle.listeners.OnControleContaView;
import com.st.anequimconta_positivo_std.daoclass.DaoFilter;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.entidade.ContaView;

import java.net.MalformedURLException;
import java.util.List;

public class ControleContaView {

    private Activity ctx ;
    private OnControleContaView onControleContaView ;

    public ControleContaView(Activity ctx, OnControleContaView onControleContaView) {
        this.ctx = ctx;
        this.onControleContaView = onControleContaView;
    }

    public void getContaView(String uuid) {
        DaoFilters f = new DaoFilters();
        f.add(new DaoFilter("UUID", "=", uuid));
        try {
            new ConexaoContaView(ctx, f, "") {
                @Override
                public void contaViewOk(List<ContaView> l) {
                    if (l.size() > 0)
                        onControleContaView.controleContaViewOk(l.get(0));
                    else onControleContaView.controleContaViewErro("Conta Não Encontrada!");
                }

                @Override
                public void contaViewErro(String msg) {
                    onControleContaView.controleContaViewErro(msg);
                }
            }.executar();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            onControleContaView.controleContaViewErro(e.getMessage());
        }
    }



}
