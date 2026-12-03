package com.st.anequimconta_positivo_std.pospag.paystore.utilis;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.List;

import br.com.phoebus.android.payments.api.PaymentType;
import com.st.anequimconta_positivo_std.tipos.TipoModalidade;

public class PosTypePaymentUtil {

    private final static String SUB_TAG = "PAG_";
    private final static String FLAG_INICIAL = "FLAG_INIT";

    public static List<PaymentTypeUnit> getList(Context ctx, TipoModalidade tm) {
        List<PaymentTypeUnit> l = new ArrayList<PaymentTypeUnit>();
        for (PaymentType tp : PaymentType.values()) {
            PaymentTypeUnit it = new PaymentTypeUnit(tp.name(), tp, tm,  false);
            it.setSelecionado(getCheck(ctx, it));
            l.add(it);
        }
        return l;
    }

    public static void iniciar(Context ctx){
        if (!getIniciou(ctx)) {
            for (TipoModalidade tm : TipoModalidade.values()) {
                for (PaymentType tp : PaymentType.values()) {
                    String chave = SUB_TAG + tm.valor + tp.name();
                    if (tm == TipoModalidade.pgCartao) {
                        if ((tp.name().equals("CREDIT")) || ((tp.name().equals("DEBIT"))))
                            setCheck(ctx, new PaymentTypeUnit("asd", tp, tm, true), true);
                    }
                    if ((tm == TipoModalidade.pgCredito) && (tp == PaymentType.CREDIT))
                        setCheck(ctx, new PaymentTypeUnit("asd", tp, tm, true), true);
                    if ((tm == TipoModalidade.pgDebito) && (tp == PaymentType.DEBIT))
                        setCheck(ctx, new PaymentTypeUnit("asd", tp, tm, true), true);
                }
            }
            setIniciou(ctx, true);
        }
    }

    public static boolean getIniciou(Context ctx){
        SharedPreferences preference = PreferenceManager.getDefaultSharedPreferences(ctx);
        return preference.getBoolean(FLAG_INICIAL, false);
    }

    public static void setIniciou(Context ctx, boolean flag){
        SharedPreferences preference = PreferenceManager.getDefaultSharedPreferences(ctx);
        SharedPreferences.Editor editor = preference.edit();
        editor.putBoolean(FLAG_INICIAL, flag);
        editor.commit();
    }

    public static boolean getCheck(Context ctx, PaymentTypeUnit tp) {
        String chave = SUB_TAG +  tp.getTipoModalidade().valor+tp.getPaymentType().name() ;
        SharedPreferences preference = PreferenceManager.getDefaultSharedPreferences(ctx);
        return preference.getBoolean(chave, false);
    }

    public static void setCheck(Context ctx, PaymentTypeUnit tp, boolean flag) {
        String chave = SUB_TAG +  tp.getTipoModalidade().valor+tp.getPaymentType().name() ;
        SharedPreferences preference = PreferenceManager.getDefaultSharedPreferences(ctx);
        SharedPreferences.Editor editor = preference.edit();
        editor.putBoolean(chave, flag);
        editor.commit();
    }

    public static class PaymentTypeUnit {
        private String descricao;
        private PaymentType paymentType;

        private TipoModalidade tipoModalidade ;
        private boolean selecionado;

        public PaymentTypeUnit(String descricao, PaymentType paymentType, TipoModalidade tipoModalidade, boolean selecionado) {
            this.descricao = descricao;
            this.paymentType = paymentType;
            this.tipoModalidade = tipoModalidade;
            this.selecionado = selecionado;
        }

        public String getDescricao() {
            return descricao;
        }

        public void setDescricao(String descricao) {
            this.descricao = descricao;
        }

        public PaymentType getPaymentType() {
            return paymentType;
        }

        public void setPaymentType(PaymentType paymentType) {
            this.paymentType = paymentType;
        }

        public TipoModalidade getTipoModalidade() {
            return tipoModalidade;
        }

        public void setTipoModalidade(TipoModalidade tipoModalidade) {
            this.tipoModalidade = tipoModalidade;
        }

        public boolean isSelecionado() {
            return selecionado;
        }

        public void setSelecionado(boolean selecionado) {
            this.selecionado = selecionado;
        }
    }

}
