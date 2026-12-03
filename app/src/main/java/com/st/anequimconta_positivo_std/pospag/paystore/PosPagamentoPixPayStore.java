package com.st.anequimconta_positivo_std.pospag.paystore;

import android.app.Activity;
import android.util.Log;

import androidx.annotation.Nullable;

import com.phoebus.pix.sdk.PixClient;

import org.json.JSONException;
import org.json.JSONObject;

import java.net.MalformedURLException;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;

import com.st.anequimconta_positivo_std.conexao.ConexaoRecebimentoPixEditPos;
import com.st.anequimconta_positivo_std.conexao.ConexaoRecebimentoPixPos;
import com.st.anequimconta_positivo_std.daoclass.DaoFilter;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.entidade.ContaPag;
import com.st.anequimconta_positivo_std.entidade.RecebimentoPosPix;
import com.st.anequimconta_positivo_std.pospag.OnPosCancelamentoPix;
import com.st.anequimconta_positivo_std.pospag.OnPosPagamentoPix;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoPix;
import com.st.anequimconta_positivo_std.util.UtilSet;

public class PosPagamentoPixPayStore implements PosPagamentoPix {

    private static final String TAG = "PIX_CLIENT";
    private Activity ctx;
    private OnPosPagamentoPix onPosPagamentoPix;
    private OnPosCancelamentoPix onPosCancelamentoPix;
    private ContaPag contaPag;
    private PixClient pixClient;
    private RecebimentoPosPix recebimentoPosPix;

    public PosPagamentoPixPayStore(Activity ctx) {
        this.ctx = ctx;
    }

    @Override
    public void pagamento(ContaPag pag, OnPosPagamentoPix onPosPagamentoPix) {
        this.contaPag = pag;
        this.onPosPagamentoPix = onPosPagamentoPix;
        pixClient = PosPixClient.getPixClient(ctx);
        if (!pixClient.isBound()) {
            pixClient.bind(new PixClient.BindCallback() {
                @Override
                public void onServiceConnected() {
                    Log.i(TAG, "Pix Conectado");
                    pagamentoPix();
                }

                @Override
                public void onServiceDisconnected() {
                    Log.i(TAG, "Pix Desconectado");
                    onPosPagamentoPix.onPixError("Pix Desconectado!");
                }
            });
        } else pagamentoPix();
    }
    private void pagamentoPix() {
        String request = getParametros();
        pixClient.startPixPayment(request, new PixClient.StartPixPaymentCallback() {
            @Override
            public void onSuccess(@Nullable String s) {
                Log.i(TAG, "pagmanento Pix " + s);
                pago(s);
            }

            @Override
            public void onError(@Nullable String s) {
                Log.i(TAG, "pagmanento Pix Erro " + s);
                try {
                    JSONObject j = new JSONObject(s) ;
                    onPosPagamentoPix.onPixError(j.getString("error_message"));
                } catch (JSONException e) {
                    e.printStackTrace();
                    onPosPagamentoPix.onPixError("Erro " + s);
                }
            }
        });
    }
    private void pago(String s) {
        try {
/*
            "tx_id": "b849b36b-7846-48f8-81ce-a8dbf2530f42",
                    "cob_value": "20.00",
                    "status": "CONCLUIDA",
*/
            JSONObject j = new JSONObject(s) ;
            if (j.getString("status").equals("CONCLUIDA")){
                PosPagamentoPixView resp = new PosPagamentoPixView(
                        j.getString("tx_id"),
                        j.getDouble("cob_value"),
                        j.getString("status"),

                recebimentoPosPix.getUUID()) ;
                recebimentoPosPix.setPAGAMENTO_UUID(resp.getTx_id());
                recebimentoPosPix.setSTATUS(1);
                recebimentoPosPix.setRECIBO(s);
                new ConexaoRecebimentoPixEditPos(ctx, recebimentoPosPix) {
                    @Override
                    public void recebimentoEditPixPosOk(RecebimentoPosPix r) {
                        recebimentoPosPix = r ;
                        contaPag.setVALOR(resp.getCob_value());
                        onPosPagamentoPix.onPixSucess(contaPag);
                    }

                    @Override
                    public void recebimentoEditPixPosErro(String msg) {
                        onPosPagamentoPix.onPixError(msg) ;
                    }
                }.execute();
            } else onPosPagamentoPix.onPixError(j.getString("status"));
        } catch (JSONException e) {
            e.printStackTrace();
            onPosPagamentoPix.onPixError("Retorno: "+e.getMessage()+"\n"+s);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            onPosPagamentoPix.onPixError(e.getMessage());
        }
    }
    private String getParametros() {
        String uuid = UtilSet.getUUID();
        recebimentoPosPix = new RecebimentoPosPix(uuid, new Date(), uuid, contaPag.getUUID(), 0, "");
        JSONObject j = new JSONObject();
        try {
            j.put("cob_value", new DecimalFormat("#0.00").format(contaPag.getVALOR()).replace(",", "."));
            j.put("pix_client_id", UtilSet.getUUID());
            j.put("print_customer_receipt", true);
            j.put("print_merchant_receipt", true);
        } catch (JSONException e) {
            e.printStackTrace();
            return e.getMessage();
        }
        return j.toString();
    }


    @Override
    public void cancelamento(ContaPag pag, OnPosCancelamentoPix onPosCancelamentoPix) {
        this.contaPag = pag;
        this.onPosCancelamentoPix = onPosCancelamentoPix;
        try {
            pixClient = PosPixClient.getPixClient(ctx);
            if (!pixClient.isBound()) {
                pixClient.bind(new PixClient.BindCallback() {
                    @Override
                    public void onServiceConnected() {
                        Log.i(TAG, "Pix Conectado");
                        cancelamentoPix();
                    }

                    @Override
                    public void onServiceDisconnected() {
                        Log.i(TAG, "Pix Desconectado");
                        onPosCancelamentoPix.onCancelamentoPixError("Pix Desconectado!");
                    }
                });
            } else {
                Log.i(TAG, "if isBoundPix Conectado");
                cancelamentoPix();
            }
        }catch (RuntimeException e){
            e.printStackTrace();
            this.onPosCancelamentoPix.onCancelamentoPixError(e.getMessage());
        }
    }
    private void cancelamentoPix() throws RuntimeException {
        DaoFilters f = new DaoFilters();
        f.add(new DaoFilter("CONTA_PAG_UUID", "=", contaPag.getUUID()));
        try {
            new ConexaoRecebimentoPixPos(ctx, f, "") {
                @Override
                public void recebimentoPixPosOk(List<RecebimentoPosPix> l) {
                    if (l.size() > 0) {
                        recebimentoPosPix = l.get(0) ;

                        pixClient.refundPixPayment(getStringCancelamento(), new PixClient.RefundPixPaymentCallback() {
                            @Override
                            public void onSuccess(@Nullable String s) {
                                Log.i(TAG, "Cancelamento PIX onSuccess "+s) ;
                                onPosCancelamentoPix.onCancelamentoPixSucess(contaPag);
                            }

                            @Override
                            public void onError(@Nullable String s) {
                                Log.i(TAG, "Erro Cancelamento PIX onError "+s) ;
                                try {
                                    JSONObject j = new JSONObject(s) ;
                                    onPosCancelamentoPix.onCancelamentoPixError(j.getString("error_message"));
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                    onPosCancelamentoPix.onCancelamentoPixError(s);
                                }

                            }
                        });
                    } else onPosCancelamentoPix.onCancelamentoPixError("Recebimento Não Encontrado!");
                }

                @Override
                public void recebimentoPixPosErro(String msg) {
                    onPosCancelamentoPix.onCancelamentoPixError(msg) ;
                }
            }.execute();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            onPosCancelamentoPix.onCancelamentoPixError(e.getMessage()) ;
        }
    }

    private String getStringCancelamento() {
        JSONObject j = new JSONObject();
        try {
            j.put("tx_id", recebimentoPosPix.getPAGAMENTO_UUID());
            j.put("print_customer_receipt", true);
            j.put("print_merchant_receipt", true);
            Log.i(TAG, "get String cancelamento " + j.toString());
            return j.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            Log.i(TAG, "get Erro String cancelamento " + e.getMessage());
            return "" ;
        }
    }

}
