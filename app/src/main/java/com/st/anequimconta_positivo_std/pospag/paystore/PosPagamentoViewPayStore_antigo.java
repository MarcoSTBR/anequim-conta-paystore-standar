package com.st.anequimconta_positivo_std.pospag.paystore;
import java.util.Date;

import br.com.phoebus.android.payments.api.Payment;
import com.st.anequimconta_positivo_std.pospag.PosPagamentoView;

public class PosPagamentoViewPayStore_antigo implements PosPagamentoView {

    private Payment payment ;

    public PosPagamentoViewPayStore_antigo(Payment payment) {
        this.payment = payment;
    }

    @Override
    public String getId() {
        return payment.getPaymentId();
    }

    @Override
    public String getBandeiraNome() {
        return payment.getCard().getBrand();
    }

    @Override
    public String getDescricaoStatus() {
        return payment.getPaymentStatus().name();
    }

    @Override
    public String getLast4Digits() {
        return payment.getCard().getPanLast4Digits();
    }

    @Override
    public Date getData() {
        return payment.getPaymentDate();
    }

    @Override
    public Double getValor() {
        return payment.getValue().doubleValue();
    }
}
