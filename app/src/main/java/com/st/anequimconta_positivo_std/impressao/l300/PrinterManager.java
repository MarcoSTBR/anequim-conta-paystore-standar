package com.st.anequimconta_positivo_std.impressao.l300;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

import com.xcheng.printerservice.IPrinterCallback;
import com.xcheng.printerservice.IPrinterService;

import java.util.List;
import java.util.Map;

public class PrinterManager {
    private final static String TAG = "PrinterManager";
    public final static String KEY_ALIGN = "key_attributes_align";
    public final static String KEY_TEXTSIZE = "key_attributes_textsize";
    public final static String KEY_TYPEFACE = "key_attributes_typeface";
    public final static String KEY_MARGINLEFT = "key_attributes_marginleft";
    public final static String KEY_MARGINRIGHT = "key_attributes_marginright";
    public final static String KEY_MARGINTOP = "key_attributes_margintop";
    public final static String KEY_MARGINBOTTOM = "key_attributes_marginbottom";
    public final static String KEY_LINESPACE = "key_attributes_linespace";
    public final static String KEY_WEIGHT = "key_attributes_weight";
    public long totalLen = 0;
    public long currentLen = 0;
    public double realTotalLen = 0;
    public double realCurrentLen = 0;

    public interface PrinterManagerListener {
        public void onServiceConnected();
    }

    public PrinterManager(Context context, PrinterManagerListener listener) {
        this.mContext = context;
        this.mListener = listener;
    }

    private Context mContext;
    private PrinterManagerListener mListener;

    private IPrinterCallback mCallback = null;
    private IPrinterService mPrinterService;

    private ServiceConnection mConnectionService = new ServiceConnection() {

        @Override
        public void onServiceDisconnected(ComponentName name) {
            Log.d(TAG, "Service Disconnected");
            mPrinterService = null;
        }

        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            mPrinterService = IPrinterService.Stub.asInterface(service);
            mListener.onServiceConnected();
            Log.d(TAG, "Service Connected");
        }
    };

    public void onPrinterStart() {
        mCallback = new IPrinterCallback.Stub() {
            @Override
            public void onException(int code, final String msg) throws RemoteException {
                Log.w(TAG, "onException(" + code + "," + msg + ")");
            }

            @Override
            public void onLength(long current, long total) throws RemoteException {
                currentLen = current;
                totalLen = total;
            }

            public void onComplete() {
                Log.i(TAG, "onComplete()");
            }

            @Override
            public void onRealLength(double realCurrent, double realTotal) throws RemoteException {
                realCurrentLen = realCurrent;
                realTotalLen = realTotal;
                Log.i(TAG, "realCurrent=" + realCurrent + ", realTotal=" + realTotal);
            }
        };

        Intent intent = new Intent();
        intent.setPackage("com.xcheng.printerservice");
        intent.setAction("com.xcheng.printerservice.IPrinterService");
        mContext.startService(intent);
        mContext.bindService(intent, mConnectionService, Context.BIND_AUTO_CREATE);
        Log.d("PrinterSample", "onPrinterStarted");
    }

    public void onPrinterStop() {
        try {
            Log.d(TAG, "OnPrinterStop");
            mContext.unbindService(mConnectionService);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendRAWData(final byte[] data) {
        try {
            mPrinterService.sendRAWData(data, mCallback);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void printText(final String text) {
        try {
            mPrinterService.printText(text, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printTextWithAttributes(final String text, final Map attributes) {
        try {
            mPrinterService.printTextWithAttributes(text, attributes, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printColumnsTextWithAttributes(final String[] text, final List attributes) {
        try {
            mPrinterService.printColumnsTextWithAttributes(text, attributes, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printBarCode(final String text) {
        try {
            mPrinterService.printBarCode(text, 1, 300, 100, true, mCallback);
            mPrinterService.printText("\n", mCallback);
            mPrinterService.printBarCode(text, 1, 320, 100, true, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printQRCode(final String text) {
        try {
            printerInit();
            mPrinterService.printQRCode(text, 1, 200, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printBitmap(final Bitmap bitmap) {
        try {
            mPrinterService.printBitmap(bitmap, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printBitmap(final Bitmap bitmap, final Map attributes) {
        try {
            mPrinterService.printBitmapWithAttributes(bitmap, attributes, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printWrapPaper(final int n) {
        try {
            mPrinterService.printWrapPaper(n, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printStepWrapPaper(final int n) {
        try {
            mPrinterService.printStepWrapPaper(n, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setPrinterSpeed(final int level) {
        try {
            mPrinterService.setPrinterSpeed(level, mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void upgradePrinter() {
        try {
            mPrinterService.upgradePrinter();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getFirmwareVersion() {
        try {
            return mPrinterService.getFirmwareVersion();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return "";
    }

    public String getBootloaderVersion() {
        try {
            return mPrinterService.getBootloaderVersion();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return "";
    }

    public void printerInit() {
        try {
            Log.d(TAG, "printerInit do PrintManager");
            mPrinterService.printerInit(mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void printerReset() {
        try {
            mPrinterService.printerReset(mCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int printerTemperature(final Activity activity) {
        int temperature = -1;
        try {
            temperature = mPrinterService.printerTemperature(mCallback);
        } catch (RemoteException e) {
            e.printStackTrace();
        }

        return temperature;
    }

    public boolean printerPaper() {
        boolean hasPaper = false;
        try {
            hasPaper = mPrinterService.printerPaper(mCallback);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return hasPaper;
    }

    public void hasPaperAndTemperatureTest() {
        try {
            for (int i = 1; i < 100; i++) {
                boolean hasPaper = mPrinterService.printerPaper(mCallback);
                Log.d(TAG, "HasPaper: " + hasPaper);
                int temperature = mPrinterService.printerTemperature(mCallback);
                Log.d(TAG, "Temperature: " + temperature);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
