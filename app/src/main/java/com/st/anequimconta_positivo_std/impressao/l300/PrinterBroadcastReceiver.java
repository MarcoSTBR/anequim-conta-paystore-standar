package com.st.anequimconta_positivo_std.impressao.l300;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class PrinterBroadcastReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d("PrinterBroadcast", "onRealCurrentLength: "
                + intent.getDoubleExtra("onRealCurrentLength", 0));
        Log.d("PrinterBroadcast", "onRealTotalLength: "
                + intent.getDoubleExtra("onRealTotalLength", 0));
    }
}
