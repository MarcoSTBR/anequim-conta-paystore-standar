package com.st.anequimconta_positivo_std.controle;

import android.app.Activity;

import com.st.anequimconta_positivo_std.conexao.ConexaoModalidadePos;
import com.st.anequimconta_positivo_std.controle.listeners.OnControleModalidade;
import com.st.anequimconta_positivo_std.entidade.Modalidade;

import java.util.List;

public class ControleGradeModalidade {

    private Activity ctx ;
    private OnControleModalidade onControleModalidade ;

    public ControleGradeModalidade(Activity ctx, OnControleModalidade onControleModalidade) {
        this.ctx = ctx;
        this.onControleModalidade = onControleModalidade;

    }

    public void executar(){
        new ConexaoModalidadePos(ctx) {
            @Override
            public void ok(List<Modalidade> l) {
                onControleModalidade.controleModalidadeOk(l);

            }

            @Override
            public void erro(String msg) {
                onControleModalidade.controleModalidadeErro(msg);
            }
        }.execute();
    }
}
