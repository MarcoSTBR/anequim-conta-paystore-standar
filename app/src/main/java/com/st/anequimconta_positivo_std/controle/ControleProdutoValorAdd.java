package com.st.anequimconta_positivo_std.controle;

import android.app.Activity;

import com.st.anequimconta_positivo_std.entidade.Produto;


public abstract class ControleProdutoValorAdd {
    private Activity ctx;

    public ControleProdutoValorAdd(Activity ctx) {
        this.ctx = ctx;
    }

    public void addProduto(Produto p) {
        ok(p, 1.0);
    }

    public abstract void ok(Produto p, Double quantidade);

    public abstract void erro(String msg);
}
