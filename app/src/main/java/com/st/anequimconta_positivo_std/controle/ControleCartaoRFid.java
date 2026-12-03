package com.st.anequimconta_positivo_std.controle;

import android.app.Activity;

import java.net.MalformedURLException;

import com.st.anequimconta_positivo_std.conexao.ConexaoCartaoRFid;
import com.st.anequimconta_positivo_std.controle.listeners.OnControleCartaoRFid;
import com.st.anequimconta_positivo_std.entidade.CartaoRFid;

public class ControleCartaoRFid {

    private Activity ctx ;
    private OnControleCartaoRFid onControleCartaoRFid ;

    public ControleCartaoRFid(Activity ctx, OnControleCartaoRFid onControleCartaoRFid) {
        this.ctx = ctx;
        this.onControleCartaoRFid = onControleCartaoRFid;
    }


    public void pesquisar(String rfid){
        try {
            new ConexaoCartaoRFid(ctx, rfid) {
                @Override
                public void ok(CartaoRFid rFid) {
                    if (rFid.getSTATUS() == 1) {
                        onControleCartaoRFid.OnControleRFid(rFid);
                    } else {
                        onControleCartaoRFid.OnControleRFidErro("["+rFid.getSTATUS()+"] "+rFid.getMOTIVO());
                    }
                }

                @Override
                public void erro(String msg) {
                    onControleCartaoRFid.OnControleRFidErro(msg);
                }
            }.execute();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            onControleCartaoRFid.OnControleRFidErro(e.getMessage());
        }


    }
}
