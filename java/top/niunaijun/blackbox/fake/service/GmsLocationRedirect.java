package top.niunaijun.blackbox.fake.service;

import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import black.android.app.BRIServiceConnectionO;
import java.io.FileDescriptor;
import java.util.Map;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public final class GmsLocationRedirect {
    private static final String ACTION = "com.google.android.location.internal.GoogleLocationManagerService.START";
    private static final String BROKER = "com.google.android.gms.common.internal.IGmsServiceBroker";
    private static final String GMS = "com.google.android.gms";
    private static final int SAFE_PARCEL_LONG_HEADER = -65536;
    private static final String TAG = "GmsLocationRedirect";
    private static final Map<IBinder, Connection> sConnections = new WeakHashMap();

    public static final class BrokerBinder implements IBinder {
        private final IBinder mBase;

        public BrokerBinder(IBinder iBinder) {
            this.mBase = iBinder;
        }

        @Override // android.os.IBinder
        public void dump(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
            this.mBase.dump(fileDescriptor, strArr);
        }

        @Override // android.os.IBinder
        public void dumpAsync(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
            this.mBase.dumpAsync(fileDescriptor, strArr);
        }

        @Override // android.os.IBinder
        public String getInterfaceDescriptor() {
            return this.mBase.getInterfaceDescriptor();
        }

        @Override // android.os.IBinder
        public boolean isBinderAlive() {
            return this.mBase.isBinderAlive();
        }

        @Override // android.os.IBinder
        public void linkToDeath(IBinder.DeathRecipient deathRecipient, int i4) throws RemoteException {
            this.mBase.linkToDeath(deathRecipient, i4);
        }

        @Override // android.os.IBinder
        public boolean pingBinder() {
            return this.mBase.pingBinder();
        }

        @Override // android.os.IBinder
        public IInterface queryLocalInterface(String str) {
            return null;
        }

        @Override // android.os.IBinder
        public boolean transact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            Parcel parcelRewrite;
            try {
                parcelRewrite = GmsLocationRedirect.rewrite(parcel, BActivityThread.getAppPackageName(), BlackBoxCore.getHostPkg());
            } catch (Throwable th) {
                Slog.w(GmsLocationRedirect.TAG, "cannot rewrite broker call " + i4, th);
                parcelRewrite = null;
            }
            if (parcelRewrite == null) {
                parcel.setDataPosition(0);
                return this.mBase.transact(i4, parcel, parcel2, i5);
            }
            try {
                return this.mBase.transact(i4, parcelRewrite, parcel2, i5);
            } finally {
                parcelRewrite.recycle();
            }
        }

        @Override // android.os.IBinder
        public boolean unlinkToDeath(IBinder.DeathRecipient deathRecipient, int i4) {
            return this.mBase.unlinkToDeath(deathRecipient, i4);
        }
    }

    public static final class Connection extends IServiceConnection.Stub {
        private final IServiceConnection mBase;

        public Connection(IServiceConnection iServiceConnection) {
            this.mBase = iServiceConnection;
        }

        @Override // android.app.IServiceConnection
        public void connected(ComponentName componentName, IBinder iBinder) {
            connected(componentName, iBinder, false);
        }

        public void connected(ComponentName componentName, IBinder iBinder, boolean z3) {
            BrokerBinder brokerBinder = iBinder == null ? null : new BrokerBinder(iBinder);
            if (BuildCompat.isOreo()) {
                BRIServiceConnectionO.get(this.mBase).connected(componentName, brokerBinder, z3);
            } else {
                this.mBase.connected(componentName, brokerBinder);
            }
        }
    }

    private GmsLocationRedirect() {
    }

    public static synchronized IServiceConnection getWrapper(IBinder iBinder) {
        return iBinder == null ? null : sConnections.get(iBinder);
    }

    public static boolean matches(Intent intent) {
        return intent != null && ACTION.equals(intent.getAction()) && (intent.getPackage() == null || "com.google.android.gms".equals(intent.getPackage()));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    public static Parcel rewrite(Parcel parcel, String str, String str2) {
        String string;
        if (str != null && !str.equals(str2)) {
            parcel.setDataPosition(0);
            parcel.enforceInterface(BROKER);
            parcel.readStrongBinder();
            if (parcel.readInt() == 0) {
                return null;
            }
            int iDataPosition = parcel.dataPosition();
            int i4 = parcel.readInt();
            int i5 = SAFE_PARCEL_LONG_HEADER;
            if ((i4 & SAFE_PARCEL_LONG_HEADER) != SAFE_PARCEL_LONG_HEADER) {
                return null;
            }
            int i6 = parcel.readInt();
            int iDataPosition2 = parcel.dataPosition();
            int i7 = iDataPosition2 + i6;
            if (i6 >= 0 && i7 <= parcel.dataSize()) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.appendFrom(parcel, 0, iDataPosition);
                    parcelObtain.writeInt(i4);
                    int iDataPosition3 = parcelObtain.dataPosition();
                    parcelObtain.writeInt(0);
                    int iDataPosition4 = parcelObtain.dataPosition();
                    parcel.setDataPosition(iDataPosition2);
                    boolean z3 = false;
                    while (parcel.dataPosition() < i7) {
                        int iDataPosition5 = parcel.dataPosition();
                        int i8 = parcel.readInt();
                        boolean z4 = true;
                        boolean z5 = (i8 & i5) == i5;
                        int i9 = z5 ? parcel.readInt() : i8 >>> 16;
                        int iDataPosition6 = parcel.dataPosition() + i9;
                        if (i9 < 0 || iDataPosition6 > i7) {
                            parcelObtain.recycle();
                            return null;
                        }
                        if (!z5 || i9 <= 0) {
                            z4 = false;
                        } else {
                            try {
                                string = parcel.readString();
                            } catch (Throwable unused) {
                                string = null;
                            }
                            if (str.equals(string) && parcel.dataPosition() == iDataPosition6) {
                                parcelObtain.writeInt(i8);
                                int iDataPosition7 = parcelObtain.dataPosition();
                                parcelObtain.writeInt(0);
                                int iDataPosition8 = parcelObtain.dataPosition();
                                parcelObtain.writeString(str2);
                                int iDataPosition9 = parcelObtain.dataPosition();
                                parcelObtain.setDataPosition(iDataPosition7);
                                parcelObtain.writeInt(iDataPosition9 - iDataPosition8);
                                parcelObtain.setDataPosition(iDataPosition9);
                                z3 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (!z4) {
                            parcelObtain.appendFrom(parcel, iDataPosition5, iDataPosition6 - iDataPosition5);
                        }
                        parcel.setDataPosition(iDataPosition6);
                        i5 = SAFE_PARCEL_LONG_HEADER;
                    }
                    int iDataPosition10 = parcelObtain.dataPosition();
                    parcelObtain.setDataPosition(iDataPosition3);
                    parcelObtain.writeInt(iDataPosition10 - iDataPosition4);
                    parcelObtain.setDataPosition(iDataPosition10);
                    if (parcel.dataSize() > i7) {
                        parcelObtain.appendFrom(parcel, i7, parcel.dataSize() - i7);
                    }
                    parcelObtain.setDataPosition(0);
                    if (!z3) {
                        parcelObtain.recycle();
                        return null;
                    }
                    Slog.d(TAG, "getService: " + str + " -> " + str2);
                    return parcelObtain;
                } catch (Throwable th) {
                    if (parcelObtain != null) {
                        parcelObtain.recycle();
                    }
                    throw th;
                }
            }
        }
        return null;
    }

    public static synchronized IServiceConnection wrap(IServiceConnection iServiceConnection) {
        Connection connection;
        Map<IBinder, Connection> map = sConnections;
        connection = map.get(iServiceConnection.asBinder());
        if (connection == null) {
            connection = new Connection(iServiceConnection);
            map.put(iServiceConnection.asBinder(), connection);
        }
        return connection;
    }
}
