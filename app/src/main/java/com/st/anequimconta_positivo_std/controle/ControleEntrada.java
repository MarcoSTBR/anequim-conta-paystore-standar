package com.st.anequimconta_positivo_std.controle;

import android.app.Activity;
import android.util.Log;

import com.st.anequimconta_positivo_std.conexao.ConexaoConfTerminal;
import com.st.anequimconta_positivo_std.conexao.ConexaoRefreshToken;
import com.st.anequimconta_positivo_std.controle.listeners.ListenerControleRefreshToken;
import com.st.anequimconta_positivo_std.entidade.Terminal;
import com.st.anequimconta_positivo_std.util.TokenSet;
import com.st.anequimconta_positivo_std.util.UtilSet;

import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class ControleEntrada {

    private final String TAG = "entrada_" ;
    private final String DATA_PRODUTOS = "DATA_PRODUTOS" ;
    private Activity ctx;

    public ControleEntrada(Activity ctx) {
        this.ctx = ctx;
    }

    public void executar() {
        Log.i(TAG, "executar") ;
        if (verificaTokenVazio()) {
            Log.i(TAG, "autenticacao") ;
            autenticacao();
        } else {
            Log.i(TAG, "refreshToken") ;
            refreshToken();
        }
    }


    private void refreshToken() {
        Log.i(TAG, "refreshToken()") ;
        new ConexaoRefreshToken(ctx, new ListenerControleRefreshToken() {
            @Override
            public void ok() {
                Log.i(TAG, "refreshToken ok") ;
                verificarTerminal();

            }

            @Override
            public void erro(int cod, String msg) {
                Log.i(TAG, "refreshToken erro "+cod) ;
                if (cod != 0) {
                    UtilSet.gravaParamString(ctx, DATA_PRODUTOS, "") ;
                    Log.i(TAG, "autenticacao ") ;
                    autenticacao();
                } else {
                    Log.i(TAG, "entradaErro COD: " + cod + " " + msg) ;
                    entradaErro("COD: " + cod + " " + msg);
                }

            }
        }).executar();
    }

    private void verificarTerminal() {
        Log.i(TAG, "verificarTerminal() ") ;
        new ConexaoConfTerminal(ctx, UtilSet.getSerialNumberMAC(ctx)) {
            @Override
            public void ok(Terminal t) {
                if (UtilSet.getUsuarioId(ctx) == 0) {
                    Log.i(TAG, "login") ;
                    login();
                } else
                  Log.i(TAG, "atualizarDados") ;
                  atualizarDados() ;
            }

            @Override
            public void erroMsg(int cod, String msg) {
                Log.i(TAG, "erroMsg terminal()"+"erroMsg "+msg) ;
                terminal();
            }
        }.executar();
    }

    private void atualizarDados(){
        final String d = new SimpleDateFormat("yyyy-MM-dd").format(new Date()) ;
        Log.i(TAG, "atualizarDados "+d) ;
        if (!UtilSet.lerParamString(ctx, DATA_PRODUTOS).equals(d)) {
            new ControleAtualizar(ctx) {
                @Override
                public void atualizacaoOk() {
                    UtilSet.gravaParamString(ctx, DATA_PRODUTOS, d) ;
                    Log.i(TAG, "venda") ;
                    venda();
                }

                @Override
                public void atualizacaoErro(String msg) {
                    Log.i(TAG, "entradaErro "+msg) ;
                    entradaErro(msg);
                }
            }.executar();
        } else venda() ;

    }

    private Boolean verificaTokenVazio() {
        Log.i(TAG, "Token: " + UtilSet.getToken(ctx));
        String t = UtilSet.getToken(ctx);
        if (t.isEmpty())
            return true;
        else return false;
    }

    private Boolean verificaValidade() {
        try {
            if (false)  // eliminar data de validade
                TokenSet.validate(ctx);
            return true;
        } catch (TokenSet.ExceptionTokenExpirado e) {
            // e.getMessage() ;
            return false;
        }
    }

    public abstract void venda();

    public abstract void entradaErro(String msg);

    public abstract void autenticacao();

    public abstract void login();

    public abstract void terminal();


}
