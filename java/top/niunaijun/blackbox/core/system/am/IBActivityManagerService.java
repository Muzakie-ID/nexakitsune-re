package top.niunaijun.blackbox.core.system.am;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.entity.UnbindRecord;
import top.niunaijun.blackbox.entity.am.PendingResultData;
import top.niunaijun.blackbox.entity.am.RunningAppProcessInfo;
import top.niunaijun.blackbox.entity.am.RunningServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public interface IBActivityManagerService extends IInterface {
    public static final String DESCRIPTOR = "top.niunaijun.blackbox.core.system.am.IBActivityManagerService";

    public static class Default implements IBActivityManagerService {
        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public Intent bindService(Intent intent, IBinder iBinder, String str, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void finishBroadcast(PendingResultData pendingResultData) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public ComponentName getCallingActivity(IBinder iBinder, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public String getCallingPackage(IBinder iBinder, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void getIntentSender(IBinder iBinder, String str, int i4, int i5) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public String getPackageForIntentSender(IBinder iBinder, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public RunningAppProcessInfo getRunningAppProcesses(String str, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public RunningServiceInfo getRunningServices(String str, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public int getUidForIntentSender(IBinder iBinder, int i4) {
            return 0;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public AppConfig initProcess(String str, String str2, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void onActivityCreated(int i4, IBinder iBinder, IBinder iBinder2) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void onActivityDestroyed(IBinder iBinder) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void onActivityResumed(IBinder iBinder) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void onFinishActivity(IBinder iBinder) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void onServiceDestroy(Intent intent, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public UnbindRecord onServiceUnbind(Intent intent, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void onStartCommand(Intent intent, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public IBinder peekService(Intent intent, String str, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void restartProcess(String str, String str2, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public Intent sendBroadcast(Intent intent, String str, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public int startActivities(int i4, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
            return 0;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void startActivity(Intent intent, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public int startActivityAms(int i4, Intent intent, String str, IBinder iBinder, String str2, int i5, int i6, Bundle bundle) {
            return 0;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public ComponentName startService(Intent intent, String str, boolean z3, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public int stopService(Intent intent, String str, int i4) {
            return 0;
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
        public void unbindService(IBinder iBinder, int i4) {
        }
    }

    public static abstract class Stub extends Binder implements IBActivityManagerService {
        static final int TRANSACTION_acquireContentProviderClient = 14;
        static final int TRANSACTION_bindService = 8;
        static final int TRANSACTION_finishBroadcast = 24;
        static final int TRANSACTION_getCallingActivity = 26;
        static final int TRANSACTION_getCallingPackage = 25;
        static final int TRANSACTION_getIntentSender = 27;
        static final int TRANSACTION_getPackageForIntentSender = 28;
        static final int TRANSACTION_getRunningAppProcesses = 21;
        static final int TRANSACTION_getRunningServices = 22;
        static final int TRANSACTION_getUidForIntentSender = 29;
        static final int TRANSACTION_initProcess = 1;
        static final int TRANSACTION_onActivityCreated = 17;
        static final int TRANSACTION_onActivityDestroyed = 19;
        static final int TRANSACTION_onActivityResumed = 18;
        static final int TRANSACTION_onFinishActivity = 20;
        static final int TRANSACTION_onServiceDestroy = 13;
        static final int TRANSACTION_onServiceUnbind = 12;
        static final int TRANSACTION_onStartCommand = 11;
        static final int TRANSACTION_peekService = 16;
        static final int TRANSACTION_restartProcess = 2;
        static final int TRANSACTION_scheduleBroadcastReceiver = 23;
        static final int TRANSACTION_sendBroadcast = 15;
        static final int TRANSACTION_startActivities = 5;
        static final int TRANSACTION_startActivity = 3;
        static final int TRANSACTION_startActivityAms = 4;
        static final int TRANSACTION_startService = 6;
        static final int TRANSACTION_stopService = 7;
        static final int TRANSACTION_stopServiceToken = 10;
        static final int TRANSACTION_unbindService = 9;

        public static class Proxy implements IBActivityManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, providerInfo, 0);
                    this.mRemote.transact(Stub.TRANSACTION_acquireContentProviderClient, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public Intent bindService(Intent intent, IBinder iBinder, String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Intent) _Parcel.readTypedObject(parcelObtain2, Intent.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void finishBroadcast(PendingResultData pendingResultData) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, pendingResultData, 0);
                    this.mRemote.transact(Stub.TRANSACTION_finishBroadcast, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public ComponentName getCallingActivity(IBinder iBinder, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_getCallingActivity, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ComponentName) _Parcel.readTypedObject(parcelObtain2, ComponentName.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public String getCallingPackage(IBinder iBinder, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_getCallingPackage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void getIntentSender(IBinder iBinder, String str, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_getIntentSender, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBActivityManagerService.DESCRIPTOR;
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public String getPackageForIntentSender(IBinder iBinder, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_getPackageForIntentSender, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public RunningAppProcessInfo getRunningAppProcesses(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_getRunningAppProcesses, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RunningAppProcessInfo) _Parcel.readTypedObject(parcelObtain2, RunningAppProcessInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public RunningServiceInfo getRunningServices(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_getRunningServices, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RunningServiceInfo) _Parcel.readTypedObject(parcelObtain2, RunningServiceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public int getUidForIntentSender(IBinder iBinder, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_getUidForIntentSender, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public AppConfig initProcess(String str, String str2, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (AppConfig) _Parcel.readTypedObject(parcelObtain2, AppConfig.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void onActivityCreated(int i4, IBinder iBinder, IBinder iBinder2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeStrongBinder(iBinder2);
                    this.mRemote.transact(Stub.TRANSACTION_onActivityCreated, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void onActivityDestroyed(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(Stub.TRANSACTION_onActivityDestroyed, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void onActivityResumed(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(Stub.TRANSACTION_onActivityResumed, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void onFinishActivity(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(Stub.TRANSACTION_onFinishActivity, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void onServiceDestroy(Intent intent, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_onServiceDestroy, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public UnbindRecord onServiceUnbind(Intent intent, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_onServiceUnbind, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (UnbindRecord) _Parcel.readTypedObject(parcelObtain2, UnbindRecord.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void onStartCommand(Intent intent, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_onStartCommand, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public IBinder peekService(Intent intent, String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void restartProcess(String str, String str2, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    _Parcel.writeTypedObject(parcelObtain, pendingResultData, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_scheduleBroadcastReceiver, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public Intent sendBroadcast(Intent intent, String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_sendBroadcast, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Intent) _Parcel.readTypedObject(parcelObtain2, Intent.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public int startActivities(int i4, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeTypedArray(intentArr, 0);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeStrongBinder(iBinder);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void startActivity(Intent intent, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public int startActivityAms(int i4, Intent intent, String str, IBinder iBinder, String str2, int i5, int i6, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeInt(i6);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public ComponentName startService(Intent intent, String str, boolean z3, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z3 ? 1 : 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ComponentName) _Parcel.readTypedObject(parcelObtain2, ComponentName.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public int stopService(Intent intent, String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, componentName, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.am.IBActivityManagerService
            public void unbindService(IBinder iBinder, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_unbindService, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBActivityManagerService.DESCRIPTOR);
        }

        public static IBActivityManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBActivityManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBActivityManagerService)) ? new Proxy(iBinder) : (IBActivityManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            if (i4 >= 1 && i4 <= 16777215) {
                parcel.enforceInterface(IBActivityManagerService.DESCRIPTOR);
            }
            if (i4 == 1598968902) {
                parcel2.writeString(IBActivityManagerService.DESCRIPTOR);
                return true;
            }
            switch (i4) {
                case 1:
                    AppConfig appConfigInitProcess = initProcess(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, appConfigInitProcess, 1);
                    return true;
                case 2:
                    restartProcess(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    startActivity((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int iStartActivityAms = startActivityAms(parcel.readInt(), (Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readStrongBinder(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 5:
                    int iStartActivities = startActivities(parcel.readInt(), (Intent[]) parcel.createTypedArray(Intent.CREATOR), parcel.createStringArray(), parcel.readStrongBinder(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivities);
                    return true;
                case 6:
                    ComponentName componentNameStartService = startService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, componentNameStartService, 1);
                    return true;
                case 7:
                    int iStopService = stopService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStopService);
                    return true;
                case 8:
                    Intent intentBindService = bindService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readStrongBinder(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, intentBindService, 1);
                    return true;
                case TRANSACTION_unbindService /* 9 */:
                    unbindService(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    stopServiceToken((ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR), parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_onStartCommand /* 11 */:
                    onStartCommand((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_onServiceUnbind /* 12 */:
                    UnbindRecord unbindRecordOnServiceUnbind = onServiceUnbind((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, unbindRecordOnServiceUnbind, 1);
                    return true;
                case TRANSACTION_onServiceDestroy /* 13 */:
                    onServiceDestroy((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_acquireContentProviderClient /* 14 */:
                    IBinder iBinderAcquireContentProviderClient = acquireContentProviderClient((ProviderInfo) _Parcel.readTypedObject(parcel, ProviderInfo.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBinderAcquireContentProviderClient);
                    return true;
                case TRANSACTION_sendBroadcast /* 15 */:
                    Intent intentSendBroadcast = sendBroadcast((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, intentSendBroadcast, 1);
                    return true;
                case 16:
                    IBinder iBinderPeekService = peekService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBinderPeekService);
                    return true;
                case TRANSACTION_onActivityCreated /* 17 */:
                    onActivityCreated(parcel.readInt(), parcel.readStrongBinder(), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_onActivityResumed /* 18 */:
                    onActivityResumed(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_onActivityDestroyed /* 19 */:
                    onActivityDestroyed(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_onFinishActivity /* 20 */:
                    onFinishActivity(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getRunningAppProcesses /* 21 */:
                    RunningAppProcessInfo runningAppProcesses = getRunningAppProcesses(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, runningAppProcesses, 1);
                    return true;
                case TRANSACTION_getRunningServices /* 22 */:
                    RunningServiceInfo runningServices = getRunningServices(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, runningServices, 1);
                    return true;
                case TRANSACTION_scheduleBroadcastReceiver /* 23 */:
                    scheduleBroadcastReceiver((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), (PendingResultData) _Parcel.readTypedObject(parcel, PendingResultData.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_finishBroadcast /* 24 */:
                    finishBroadcast((PendingResultData) _Parcel.readTypedObject(parcel, PendingResultData.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getCallingPackage /* 25 */:
                    String callingPackage = getCallingPackage(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(callingPackage);
                    return true;
                case TRANSACTION_getCallingActivity /* 26 */:
                    ComponentName callingActivity = getCallingActivity(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, callingActivity, 1);
                    return true;
                case TRANSACTION_getIntentSender /* 27 */:
                    getIntentSender(parcel.readStrongBinder(), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_getPackageForIntentSender /* 28 */:
                    String packageForIntentSender = getPackageForIntentSender(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(packageForIntentSender);
                    return true;
                case TRANSACTION_getUidForIntentSender /* 29 */:
                    int uidForIntentSender = getUidForIntentSender(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(uidForIntentSender);
                    return true;
                default:
                    return super.onTransact(i4, parcel, parcel2, i5);
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t3, int i4) {
            if (t3 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t3.writeToParcel(parcel, i4);
            }
        }
    }

    IBinder acquireContentProviderClient(ProviderInfo providerInfo);

    Intent bindService(Intent intent, IBinder iBinder, String str, int i4);

    void finishBroadcast(PendingResultData pendingResultData);

    ComponentName getCallingActivity(IBinder iBinder, int i4);

    String getCallingPackage(IBinder iBinder, int i4);

    void getIntentSender(IBinder iBinder, String str, int i4, int i5);

    String getPackageForIntentSender(IBinder iBinder, int i4);

    RunningAppProcessInfo getRunningAppProcesses(String str, int i4);

    RunningServiceInfo getRunningServices(String str, int i4);

    int getUidForIntentSender(IBinder iBinder, int i4);

    AppConfig initProcess(String str, String str2, int i4);

    void onActivityCreated(int i4, IBinder iBinder, IBinder iBinder2);

    void onActivityDestroyed(IBinder iBinder);

    void onActivityResumed(IBinder iBinder);

    void onFinishActivity(IBinder iBinder);

    void onServiceDestroy(Intent intent, int i4);

    UnbindRecord onServiceUnbind(Intent intent, int i4);

    void onStartCommand(Intent intent, int i4);

    IBinder peekService(Intent intent, String str, int i4);

    void restartProcess(String str, String str2, int i4);

    void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i4);

    Intent sendBroadcast(Intent intent, String str, int i4);

    int startActivities(int i4, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle);

    void startActivity(Intent intent, int i4);

    int startActivityAms(int i4, Intent intent, String str, IBinder iBinder, String str2, int i5, int i6, Bundle bundle);

    ComponentName startService(Intent intent, String str, boolean z3, int i4);

    int stopService(Intent intent, String str, int i4);

    void stopServiceToken(ComponentName componentName, IBinder iBinder, int i4);

    void unbindService(IBinder iBinder, int i4);
}
