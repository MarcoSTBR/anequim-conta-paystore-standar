package com.st.anequimconta_positivo_std.pospag.paystore;

import android.app.Activity;

import com.phoebus.pix.sdk.PixClient;

public class PosPixClient {

   private static PixClient pixClient ;
   public static PixClient getPixClient(Activity ctx){
       if (pixClient == null){
           pixClient = new PixClient(ctx) ;
           return pixClient ;
       } else return pixClient ;
   }

   private Activity ctx ;

    public PosPixClient(Activity ctx) {
        this.ctx = ctx;
    }

}
