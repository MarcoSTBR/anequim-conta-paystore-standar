package com.st.anequimconta_positivo_std.pospag.paystore;

import org.json.JSONException;
import org.json.JSONObject;

public class PosPagamentoPixView {

    private String tx_id;
    private Double cob_value;
    private String status;
    private String pix_client_id;

    public PosPagamentoPixView(String tx_id, Double cob_value, String status, String pix_client_id) {
        this.tx_id = tx_id;
        this.cob_value = cob_value;
        this.status = status;
        this.pix_client_id = pix_client_id;
    }

    public PosPagamentoPixView(JSONObject j) throws JSONException {
        tx_id = j.getString("tx_id");
        cob_value = j.getDouble("cob_value");
        status = j.getString("status");
        pix_client_id = j.getString("pix_client_id");
    }

    public String getTx_id() {
        return tx_id;
    }

    public void setTx_id(String tx_id) {
        this.tx_id = tx_id;
    }

    public Double getCob_value() {
        return cob_value;
    }

    public void setCob_value(Double cob_value) {
        this.cob_value = cob_value;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPix_client_id() {
        return pix_client_id;
    }

    public void setPix_client_id(String pix_client_id) {
        this.pix_client_id = pix_client_id;
    }
}