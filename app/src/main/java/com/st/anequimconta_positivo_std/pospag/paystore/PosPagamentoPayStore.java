package com.st.anequimconta_positivo_std.pospag.paystore;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import br.com.phoebus.android.payments.api.ApplicationInfo;
import br.com.phoebus.android.payments.api.ErrorData;
import br.com.phoebus.android.payments.api.PaymentClient;
import br.com.phoebus.android.payments.api.PaymentRequestV2;
import br.com.phoebus.android.payments.api.PaymentType;
import br.com.phoebus.android.payments.api.PaymentV2;
import br.com.phoebus.android.payments.api.ReversePayment;
import br.com.phoebus.android.payments.api.ReversePaymentRequestV2;
import br.com.phoebus.android.payments.api.client.Client;
import com.st.anequimconta_positivo_std.conexao.ConexaoRecebimentoEditPos;
import com.st.anequimconta_positivo_std.conexao.ConexaoRecebimentoPos;
import com.st.anequimconta_positivo_std.dao.ModalidadeDao;
import com.st.anequimconta_positivo_std.daoclass.DaoFilter;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.entidade.ContaPag;
import com.st.anequimconta_positivo_std.entidade.Modalidade;
import com.st.anequimconta_positivo_std.entidade.RecebimentoPos;
import com.st.anequimconta_positivo_std.pospag.OnPosCancelamento;
import com.st.anequimconta_positivo_std.pospag.OnPosPagamento;
import com.st.anequimconta_positivo_std.pospag.PosPagamento;
import com.st.anequimconta_positivo_std.pospag.TipoRecebimentoPos;
import com.st.anequimconta_positivo_std.pospag.paystore.utilis.CredentialsUtils;
import com.st.anequimconta_positivo_std.pospag.paystore.utilis.PosTypePaymentUtil;
import com.st.anequimconta_positivo_std.tipos.TipoModalidade;
import com.st.anequimconta_positivo_std.util.UtilSet;

public class PosPagamentoPayStore implements PosPagamento {
    private Activity ctx;
    private ContaPag contaPag;
    private RecebimentoPos recebimentoPos;
    private OnPosPagamento onPosPagamento;
    private OnPosCancelamento onPosCancelamento;
    private ReversePaymentRequestV2 reversePaymentRequestV2;
    private PaymentRequestV2  paymentRequestV2 ;
    private PaymentClient  paymentClient ;
    private Modalidade modalidade;

    public PosPagamentoPayStore(Activity ctx) {
        this.ctx = ctx;
    }

    @Override
    public void pagamento(ContaPag pag, OnPosPagamento onPosPagamento) {
        this.contaPag = pag;
        this.onPosPagamento = onPosPagamento;
        setModalidade();
        /* aqui */
        int id = ConfigPOS.getProximoPaymentId(ctx);
        recebimentoPos = new RecebimentoPos(0, UtilSet.getUUID(), id, String.valueOf(id), new Date(), pag.getUUID(), TipoRecebimentoPos.tr_pendete, 1, "");
        pagar();
    }

    @Override
    public void cancelamento(ContaPag pag, OnPosCancelamento onPosCancelamento) {
        this.contaPag = pag;
        this.onPosCancelamento = onPosCancelamento;
        setModalidade();
        setCancelamentoPos();
    }

    private void setCancelamentoPos() {
        try {
            setVariavelCancel();

        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            this.onPosCancelamento.onCancelamentoErro(e.getMessage());
        }
    }


    private void setVariavelCancel() throws  PackageManager.NameNotFoundException{
        DaoFilters f = new DaoFilters() ;
        f.add(new DaoFilter("CONTA_PAG_UUID", "=", contaPag.getUUID()));
        try {
            new ConexaoRecebimentoPos(ctx, f, "") {
                @Override
                public void recebimentoPosOk(List<RecebimentoPos> l) {
                    if (l.size() > 0) {
                        recebimentoPos = l.get(0);
                        setVariavelCancelCont();
                        starCancelamento();
                    } else  onPosCancelamento.onCancelamentoErro("Recebimento não encontrado!") ;
                }

                @Override
                public void recebimentoPosErro(String msg) {
                    onPosCancelamento.onCancelamentoErro(msg) ;
                }
            }.execute();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            onPosCancelamento.onCancelamentoErro(e.getMessage()) ;
        }
    }

    private void setVariavelCancelCont(){
        Log.i("payment_", "Big decimal vvl "+new DecimalFormat("#0.000").format(contaPag.getVALOR())) ;
        String vvl = new DecimalFormat("#0.000").format(contaPag.getVALOR()).replace(",", ".") ;
        Log.i("payment_", "Big decimal vvl "+vvl) ;
        BigDecimal vl = new BigDecimal(vvl).setScale(BigDecimal.ROUND_HALF_EVEN, 2) ;

        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.setCredentials(CredentialsUtils.getMyCredentials(ctx));
        applicationInfo.setSoftwareVersion("1.0");
        int id = ConfigPOS.getProximoPaymentId(ctx);
        reversePaymentRequestV2 = new ReversePaymentRequestV2()
                .withValue(vl)
                .withAppTransactionId(String.valueOf(recebimentoPos.getPagamento_id()))
                .withPaymentId(recebimentoPos.getPagamento_uuid())
                .withShowReceiptView(true)
                .withCredentials(CredentialsUtils.getMyCredentials(ctx));
        reversePaymentRequestV2.setPrintCustomerReceipt(true);
        reversePaymentRequestV2.setPrintMerchantReceipt(true);

        Log.i("payment_", "PaymentId "+recebimentoPos.getPagamento_id()) ;
        Log.i("payment_", "Venda_vista_pag_uuid "+recebimentoPos.getConta_pag_uuid()) ;
        Log.i("payment_", "to_uuid "+recebimentoPos.getPagamento_uuid()) ;
        Log.i("payment_", "Big decimal "+vl) ;

    }

    private void starCancelamento() {
        paymentClient = new PaymentClient();
        paymentClient.bind(ctx, new Client.OnConnectionCallback() {
            @Override
            public void onConnected() {
                startCancelamentoPOS();
            }

            @Override
            public void onDisconnected(boolean b) {
                onPosCancelamento.onCancelamentoErro("Client desconectado!");
            }
        });
    }
    private void startCancelamentoPOS() {
        try {
            paymentClient.reversePaymentV2(reversePaymentRequestV2, new PaymentClient.PaymentCallback<ReversePayment>() {
                @Override
                public void onSuccess(ReversePayment reversePayment) {
                    onPosCancelamento.onCancelamentoSucess(contaPag);
                }

                @Override
                public void onError(ErrorData errorData) {
                    onPosCancelamento.onCancelamentoErro("Cancel " + errorData.getPaymentsResponseCode() + " / "
                            + errorData.getAcquirerResponseCode() + " = " + errorData.getResponseMessage()+
                            "\n"+recebimentoPos.getPagamento_uuid());

                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onPosCancelamento.onCancelamentoErro(e.getMessage());
        }
    }

    private void setModalidade() {
        modalidade = ModalidadeDao.getModalidadeDao(ctx).getModalidade(String.valueOf(contaPag.getMODALIDADE_ID()));
    }

    private void pagar() {
        BigDecimal vl = BigDecimal.valueOf(contaPag.getVALOR());
        paymentRequestV2 = new PaymentRequestV2();
        paymentRequestV2.setValue(vl);
        try {
            setPagamentoVariables();
            startPagamento();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            onPosPagamento.onError("Pagar " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            onPosPagamento.onError(e.getMessage());
        }
    }

    private void setPagamentoVariables() throws PackageManager.NameNotFoundException, Exception {
        paymentRequestV2.setAppTransactionId(String.valueOf(recebimentoPos.getPagamento_id()));
        paymentRequestV2.setPaymentTypes(getPaymentType(modalidade.getTipoModalidade()));
        paymentRequestV2.setAppInfo(CredentialsUtils.getMyAppInfo(ctx, ctx.getPackageManager(), ctx.getPackageName()));
        paymentRequestV2.setShowReceiptView(true);
        paymentRequestV2.setTokenizeCard(false);
        paymentRequestV2.setOperationMethodAllowed(99);
    }

    private void startPagamento() {
        paymentClient = new PaymentClient();
        paymentClient.bind(ctx, new Client.OnConnectionCallback() {
            @Override
            public void onConnected() {
                startRecebimento();
            }

            @Override
            public void onDisconnected(boolean b) {
                onPosPagamento.onError("Client desconectado!");

            }
        });

    }

    private void startRecebimento() {
        try {
            paymentClient.startPaymentV2(paymentRequestV2, new PaymentClient.PaymentCallback<PaymentV2>() {
                @Override
                public void onSuccess(PaymentV2 paymentV2) {
                    try {
                        salvaRecebimento(paymentV2);

                    } catch (JSONException e) {
                        e.printStackTrace();
                        onPosPagamento.onError(e.getMessage());
                    }
                }

                @Override
                public void onError(ErrorData errorData) {
                    onPosPagamento.onError("Start " + errorData.getPaymentsResponseCode() + " / "
                            + errorData.getAcquirerResponseCode() + " = " + errorData.getResponseMessage());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onPosPagamento.onError("Start " + e.getMessage());
        }
    }

    private void confirmarPagamento(PaymentV2 paymentV2) {
        try {
            paymentClient.confirmPayment(paymentV2.getPaymentId(), new PaymentClient.PaymentCallback<PaymentV2>() {
                @Override
                public void onSuccess(PaymentV2 payV2) {
                    sucessoPayment(payV2);
                }

                @Override
                public void onError(ErrorData errorData) {
                    onPosPagamento.onError("Confirmação: " + errorData.getPaymentsResponseCode() + " / "
                            + errorData.getAcquirerResponseCode() + " = " + errorData.getResponseMessage());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            onPosPagamento.onError("Confirmar " + e.getMessage());
        }
    }

    private void sucessoPayment(PaymentV2 payV2){
        recebimentoPos.setStatus_rec(TipoRecebimentoPos.tr_confirmado);
        try {
            new ConexaoRecebimentoEditPos(ctx, recebimentoPos) {
                @Override
                public void recebimentoEditPosOk(RecebimentoPos r) {
                    recebimentoPos = r;
                    onPosPagamento.onSucess(contaPag);
                }

                @Override
                public void recebimentoEditPosErro(String msg) {
                    onPosPagamento.onError(msg);

                }
            }.execute();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            onPosPagamento.onError(e.getMessage());
        } catch (JSONException e) {
            e.printStackTrace();
            onPosPagamento.onError(e.getMessage());
        }
    }

    private void salvaRecebimento(PaymentV2 paymentV2) throws JSONException {

        Log.i("payment_", "getPaymentId() "+paymentV2.getPaymentId()) ;
        Log.i("payment_", "PaymentId "+recebimentoPos.getPagamento_id()) ;
        Log.i("payment_", "Venda_vista_pag_uuid "+recebimentoPos.getConta_pag_uuid()) ;
        Log.i("payment_", "to_uuid "+recebimentoPos.getPagamento_uuid()) ;
        try {
            JSONObject j = new JSONObject() ;
            j.put("PaymentId", paymentV2.getPaymentId()) ;
            j.put("OriginalValue", paymentV2.getOriginalValue()) ;
            j.put("Value", paymentV2.getValue()) ;
            j.put("Acquirer", paymentV2.getAcquirer()) ;
            j.put("AcquirerNsu", paymentV2.getAcquirerNsu()) ;
            j.put("CardBin", paymentV2.getCard().getBin()) ;
            j.put("CardBrand", paymentV2.getCard().getBrand()) ;
            j.put("PaymentTypeId", paymentV2.getPaymentType().getId()) ;
            j.put("NsuTerminal", paymentV2.getNsuTerminal()) ;

            recebimentoPos.setPagamento_uuid(paymentV2.getPaymentId().trim());
            recebimentoPos.setData(paymentV2.getPaymentDate());
           // recebimentoPos.setNsu(paymentV2.getNsuTerminal());
            recebimentoPos.setRecibo(j.toString());
            new ConexaoRecebimentoEditPos(ctx, recebimentoPos) {
                @Override
                public void recebimentoEditPosOk(RecebimentoPos r) {
                    recebimentoPos = r ;
                    confirmarPagamento(paymentV2);
                }

                @Override
                public void recebimentoEditPosErro(String msg) {
                    onPosPagamento.onError(msg);
                }
            }.execute();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            onPosPagamento.onError(e.getMessage());
        }

    }

    private List<PaymentType> getPaymentType(TipoModalidade tipoModalidade) throws Exception {
        List<PaymentType> l = new ArrayList<>();
        switch (tipoModalidade){
            case pgCartao : {
                for (PosTypePaymentUtil.PaymentTypeUnit tp : PosTypePaymentUtil.getList(ctx, tipoModalidade)) {
                    if (tp.getPaymentType() != PaymentType.PIX) {
                        Log.i("PaymentType", tp.getPaymentType().name() + " " + tp.getTipoModalidade().valor);
                        l.add(tp.getPaymentType());
                    }
                }
            }
            break;
            case pgDebito : l.add(PaymentType.DEBIT);
            break;
            case pgCredito : {
                l.add(PaymentType.CREDIT);
                l.add(PaymentType.CREDIT_STORE);
                l.add(PaymentType.CREDIT_ADMIN);
            }
            break;
            case pgPIX : l.add(PaymentType.PIX);
            break;
            case pgCreditoP : {
                l.add(PaymentType.CREDIT_STORE);
                l.add(PaymentType.CREDIT_ADMIN);
            }
            break;
            default: throw new Exception("Tipo ["+tipoModalidade.valor+"] não configurado!") ;
        }
         for (PaymentType p : l)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Log.i("PaymentType", p.name() + " " + p.getId());
            }

        return l;
    }
}
