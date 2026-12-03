package com.st.anequimconta_positivo_std.impressao.l300;

import android.app.Activity;
import android.graphics.Bitmap;

import java.util.HashMap;
import java.util.Map;

import com.st.anequimconta_positivo_std.impressao.listener.ListenerImpressaoBipMap;
import com.st.anequimconta_positivo_std.impressao.listener.OnImpressaoBitMap;

public class ImpressaoBitmapL300 implements OnImpressaoBitMap, PrinterManager.PrinterManagerListener {
    private Activity ctx;
    private PrinterManager mPrinterManager;
    private Bitmap bitmap ;

    private ListenerImpressaoBipMap listenerImpressaoBipMap;

    public ImpressaoBitmapL300(Activity ctx, ListenerImpressaoBipMap listenerImpressaoBipMap) {
        this.ctx = ctx;
        this.listenerImpressaoBipMap = listenerImpressaoBipMap;
    }

    @Override
    public void imprimirBitMap(Bitmap bitmap) {
        this.bitmap = bitmap ;
        try {
            mPrinterManager = new PrinterManager(ctx, this);
            mPrinterManager.onPrinterStart();
            listenerImpressaoBipMap.imprimirBitMapOk();
        } catch (Exception e) {
            e.printStackTrace();
            listenerImpressaoBipMap.imprimirBitMapErro(e.getMessage());
        }

    }

    private void print() {
        mPrinterManager.printerInit();
        final Map<String, Integer> map1 = new HashMap<String, Integer>();
        map1.put(PrinterManager.KEY_ALIGN, 0);
        map1.put(PrinterManager.KEY_MARGINLEFT, 1);
        map1.put(PrinterManager.KEY_MARGINRIGHT, 1);
        ThreadPoolManager.getInstance().executeTask(() -> {
            // TODO Auto-generated method stub
            try {
                mPrinterManager.printBitmap(bitmap);
                mPrinterManager.printStepWrapPaper(100);
                mPrinterManager.onPrinterStop();
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                listenerImpressaoBipMap.imprimirBitMapErro(e.getMessage());
            }
        });
    }

    @Override
    public void onServiceConnected() {
        print() ;
    }
}
