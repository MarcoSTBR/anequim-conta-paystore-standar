/*
 * This file is auto-generated.  DO NOT MODIFY.
 */
package com.xcheng.printerservice;
// Declare any non-default types here with import statements
public interface IPrinterCallback extends android.os.IInterface
{
  /** Default implementation for IPrinterCallback. */
  public static class Default implements com.xcheng.printerservice.IPrinterCallback
  {
    /**
     * 执行发生异常
     * code： 异常代码
     * msg:	 异常描述
     */
    @Override public void onException(int code, java.lang.String msg) throws android.os.RemoteException
    {
    }
    /**
     * 打印机打印长度
     * current： 当前单词打印长度
     * total:	 开机之后打印总长度
     */
    @Override public void onLength(long current, long total) throws android.os.RemoteException
    {
    }
    /**
     * 打印机打印长度
     * realCurrent： 当前单词打印长度(double型，不四舍五入)
     * realTotal:    开机之后打印总长度(double型，不四舍五入)
     */
    @Override public void onRealLength(double realCurrent, double realTotal) throws android.os.RemoteException
    {
    }
    @Override public void onComplete() throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements com.xcheng.printerservice.IPrinterCallback
  {
    /** Construct the stub at attach it to the interface. */
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an com.xcheng.printerservice.IPrinterCallback interface,
     * generating a proxy if needed.
     */
    public static com.xcheng.printerservice.IPrinterCallback asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof com.xcheng.printerservice.IPrinterCallback))) {
        return ((com.xcheng.printerservice.IPrinterCallback)iin);
      }
      return new com.xcheng.printerservice.IPrinterCallback.Stub.Proxy(obj);
    }
    @Override public android.os.IBinder asBinder()
    {
      return this;
    }
    @Override public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException
    {
      java.lang.String descriptor = DESCRIPTOR;
      if (code >= android.os.IBinder.FIRST_CALL_TRANSACTION && code <= android.os.IBinder.LAST_CALL_TRANSACTION) {
        data.enforceInterface(descriptor);
      }
      switch (code)
      {
        case INTERFACE_TRANSACTION:
        {
          reply.writeString(descriptor);
          return true;
        }
      }
      switch (code)
      {
        case TRANSACTION_onException:
        {
          int _arg0;
          _arg0 = data.readInt();
          java.lang.String _arg1;
          _arg1 = data.readString();
          this.onException(_arg0, _arg1);
          break;
        }
        case TRANSACTION_onLength:
        {
          long _arg0;
          _arg0 = data.readLong();
          long _arg1;
          _arg1 = data.readLong();
          this.onLength(_arg0, _arg1);
          break;
        }
        case TRANSACTION_onRealLength:
        {
          double _arg0;
          _arg0 = data.readDouble();
          double _arg1;
          _arg1 = data.readDouble();
          this.onRealLength(_arg0, _arg1);
          break;
        }
        case TRANSACTION_onComplete:
        {
          this.onComplete();
          break;
        }
        default:
        {
          return super.onTransact(code, data, reply, flags);
        }
      }
      return true;
    }
    private static class Proxy implements com.xcheng.printerservice.IPrinterCallback
    {
      private android.os.IBinder mRemote;
      Proxy(android.os.IBinder remote)
      {
        mRemote = remote;
      }
      @Override public android.os.IBinder asBinder()
      {
        return mRemote;
      }
      public java.lang.String getInterfaceDescriptor()
      {
        return DESCRIPTOR;
      }
      /**
       * 执行发生异常
       * code： 异常代码
       * msg:	 异常描述
       */
      @Override public void onException(int code, java.lang.String msg) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(code);
          _data.writeString(msg);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onException, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /**
       * 打印机打印长度
       * current： 当前单词打印长度
       * total:	 开机之后打印总长度
       */
      @Override public void onLength(long current, long total) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeLong(current);
          _data.writeLong(total);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onLength, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /**
       * 打印机打印长度
       * realCurrent： 当前单词打印长度(double型，不四舍五入)
       * realTotal:    开机之后打印总长度(double型，不四舍五入)
       */
      @Override public void onRealLength(double realCurrent, double realTotal) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeDouble(realCurrent);
          _data.writeDouble(realTotal);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onRealLength, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      @Override public void onComplete() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onComplete, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
    }
    static final int TRANSACTION_onException = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_onLength = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
    static final int TRANSACTION_onRealLength = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
    static final int TRANSACTION_onComplete = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
  }
  public static final java.lang.String DESCRIPTOR = "com.xcheng.printerservice.IPrinterCallback";
  /**
   * 执行发生异常
   * code： 异常代码
   * msg:	 异常描述
   */
  public void onException(int code, java.lang.String msg) throws android.os.RemoteException;
  /**
   * 打印机打印长度
   * current： 当前单词打印长度
   * total:	 开机之后打印总长度
   */
  public void onLength(long current, long total) throws android.os.RemoteException;
  /**
   * 打印机打印长度
   * realCurrent： 当前单词打印长度(double型，不四舍五入)
   * realTotal:    开机之后打印总长度(double型，不四舍五入)
   */
  public void onRealLength(double realCurrent, double realTotal) throws android.os.RemoteException;
  public void onComplete() throws android.os.RemoteException;
}
