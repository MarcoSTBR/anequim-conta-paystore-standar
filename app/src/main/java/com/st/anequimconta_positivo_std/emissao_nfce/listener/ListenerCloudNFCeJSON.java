package com.st.anequimconta_positivo_std.emissao_nfce.listener;

import org.json.JSONObject;

public interface ListenerCloudNFCeJSON {

    void OnJSON(JSONObject j) ;
    void OnErroJSON(String msg) ;
}
