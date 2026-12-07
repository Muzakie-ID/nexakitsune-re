package top.niunaijun.blackbox.core.system.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.entity.pm.InstallResult;
import top.niunaijun.blackbox.entity.pm.InstalledPackage;

/* JADX INFO: loaded from: classes.dex */
public interface IBPackageManagerService extends IInterface {
    public static final String DESCRIPTOR = "top.niunaijun.blackbox.core.system.pm.IBPackageManagerService";

    public static class Default implements IBPackageManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public void clearPackage(String str, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public void deleteUser(int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ActivityInfo getActivityInfo(ComponentName componentName, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ApplicationInfo getApplicationInfo(String str, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public List<ApplicationInfo> getInstalledApplications(int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public List<PackageInfo> getInstalledPackages(int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public List<InstalledPackage> getInstalledPackagesAsUser(int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public PackageInfo getPackageInfo(String str, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public String[] getPackagesForUid(int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ProviderInfo getProviderInfo(ComponentName componentName, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ActivityInfo getReceiverInfo(ComponentName componentName, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ServiceInfo getServiceInfo(ComponentName componentName, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public InstallResult installPackageAsUser(String str, InstallOption installOption, int i4) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public boolean isInstalled(String str, int i4) {
            return false;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i4, String str, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public List<ProviderInfo> queryContentProviders(String str, int i4, int i5, int i6) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public List<ResolveInfo> queryIntentActivities(Intent intent, int i4, String str, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public List<ResolveInfo> queryIntentServices(Intent intent, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ResolveInfo resolveActivity(Intent intent, int i4, String str, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ProviderInfo resolveContentProvider(String str, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ResolveInfo resolveIntent(Intent intent, String str, int i4, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public ResolveInfo resolveService(Intent intent, int i4, String str, int i5) {
            return null;
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public void stopPackage(String str, int i4) {
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public void uninstallPackage(String str) {
        }

        @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
        public void uninstallPackageAsUser(String str, int i4) {
        }
    }

    public static abstract class Stub extends Binder implements IBPackageManagerService {
        static final int TRANSACTION_clearPackage = 20;
        static final int TRANSACTION_deleteUser = 22;
        static final int TRANSACTION_getActivityInfo = 9;
        static final int TRANSACTION_getApplicationInfo = 5;
        static final int TRANSACTION_getInstalledApplications = 11;
        static final int TRANSACTION_getInstalledPackages = 12;
        static final int TRANSACTION_getInstalledPackagesAsUser = 24;
        static final int TRANSACTION_getPackageInfo = 6;
        static final int TRANSACTION_getPackagesForUid = 25;
        static final int TRANSACTION_getProviderInfo = 10;
        static final int TRANSACTION_getReceiverInfo = 8;
        static final int TRANSACTION_getServiceInfo = 7;
        static final int TRANSACTION_installPackageAsUser = 17;
        static final int TRANSACTION_isInstalled = 23;
        static final int TRANSACTION_queryBroadcastReceivers = 14;
        static final int TRANSACTION_queryContentProviders = 16;
        static final int TRANSACTION_queryIntentActivities = 13;
        static final int TRANSACTION_queryIntentServices = 15;
        static final int TRANSACTION_resolveActivity = 2;
        static final int TRANSACTION_resolveContentProvider = 3;
        static final int TRANSACTION_resolveIntent = 4;
        static final int TRANSACTION_resolveService = 1;
        static final int TRANSACTION_stopPackage = 21;
        static final int TRANSACTION_uninstallPackage = 19;
        static final int TRANSACTION_uninstallPackageAsUser = 18;

        public static class Proxy implements IBPackageManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public void clearPackage(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_clearPackage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public void deleteUser(int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_deleteUser, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ActivityInfo getActivityInfo(ComponentName componentName, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_getActivityInfo, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ActivityInfo) _Parcel.readTypedObject(parcelObtain2, ActivityInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ApplicationInfo getApplicationInfo(String str, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ApplicationInfo) _Parcel.readTypedObject(parcelObtain2, ApplicationInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public List<ApplicationInfo> getInstalledApplications(int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_getInstalledApplications, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ApplicationInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public List<PackageInfo> getInstalledPackages(int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_getInstalledPackages, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(PackageInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public List<InstalledPackage> getInstalledPackagesAsUser(int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_getInstalledPackagesAsUser, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(InstalledPackage.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBPackageManagerService.DESCRIPTOR;
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public PackageInfo getPackageInfo(String str, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (PackageInfo) _Parcel.readTypedObject(parcelObtain2, PackageInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public String[] getPackagesForUid(int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_getPackagesForUid, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ProviderInfo getProviderInfo(ComponentName componentName, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ProviderInfo) _Parcel.readTypedObject(parcelObtain2, ProviderInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ActivityInfo getReceiverInfo(ComponentName componentName, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ActivityInfo) _Parcel.readTypedObject(parcelObtain2, ActivityInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ServiceInfo getServiceInfo(ComponentName componentName, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ServiceInfo) _Parcel.readTypedObject(parcelObtain2, ServiceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public InstallResult installPackageAsUser(String str, InstallOption installOption, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    _Parcel.writeTypedObject(parcelObtain, installOption, 0);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_installPackageAsUser, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (InstallResult) _Parcel.readTypedObject(parcelObtain2, InstallResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public boolean isInstalled(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_isInstalled, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i4, String str, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_queryBroadcastReceivers, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public List<ProviderInfo> queryContentProviders(String str, int i4, int i5, int i6) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeInt(i6);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ProviderInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public List<ResolveInfo> queryIntentActivities(Intent intent, int i4, String str, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_queryIntentActivities, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public List<ResolveInfo> queryIntentServices(Intent intent, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(Stub.TRANSACTION_queryIntentServices, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ResolveInfo resolveActivity(Intent intent, int i4, String str, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ResolveInfo) _Parcel.readTypedObject(parcelObtain2, ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ProviderInfo resolveContentProvider(String str, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ProviderInfo) _Parcel.readTypedObject(parcelObtain2, ProviderInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ResolveInfo resolveIntent(Intent intent, String str, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ResolveInfo) _Parcel.readTypedObject(parcelObtain2, ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public ResolveInfo resolveService(Intent intent, int i4, String str, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ResolveInfo) _Parcel.readTypedObject(parcelObtain2, ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public void stopPackage(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_stopPackage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public void uninstallPackage(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_uninstallPackage, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // top.niunaijun.blackbox.core.system.pm.IBPackageManagerService
            public void uninstallPackageAsUser(String str, int i4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBPackageManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(Stub.TRANSACTION_uninstallPackageAsUser, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBPackageManagerService.DESCRIPTOR);
        }

        public static IBPackageManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBPackageManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBPackageManagerService)) ? new Proxy(iBinder) : (IBPackageManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            if (i4 >= 1 && i4 <= 16777215) {
                parcel.enforceInterface(IBPackageManagerService.DESCRIPTOR);
            }
            if (i4 == 1598968902) {
                parcel2.writeString(IBPackageManagerService.DESCRIPTOR);
                return true;
            }
            switch (i4) {
                case 1:
                    ResolveInfo resolveInfoResolveService = resolveService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, resolveInfoResolveService, 1);
                    return true;
                case 2:
                    ResolveInfo resolveInfoResolveActivity = resolveActivity((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, resolveInfoResolveActivity, 1);
                    return true;
                case 3:
                    ProviderInfo providerInfoResolveContentProvider = resolveContentProvider(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, providerInfoResolveContentProvider, 1);
                    return true;
                case 4:
                    ResolveInfo resolveInfoResolveIntent = resolveIntent((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, resolveInfoResolveIntent, 1);
                    return true;
                case 5:
                    ApplicationInfo applicationInfo = getApplicationInfo(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, applicationInfo, 1);
                    return true;
                case 6:
                    PackageInfo packageInfo = getPackageInfo(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, packageInfo, 1);
                    return true;
                case 7:
                    ServiceInfo serviceInfo = getServiceInfo((ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, serviceInfo, 1);
                    return true;
                case 8:
                    ActivityInfo receiverInfo = getReceiverInfo((ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, receiverInfo, 1);
                    return true;
                case TRANSACTION_getActivityInfo /* 9 */:
                    ActivityInfo activityInfo = getActivityInfo((ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, activityInfo, 1);
                    return true;
                case 10:
                    ProviderInfo providerInfo = getProviderInfo((ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, providerInfo, 1);
                    return true;
                case TRANSACTION_getInstalledApplications /* 11 */:
                    List<ApplicationInfo> installedApplications = getInstalledApplications(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, installedApplications, 1);
                    return true;
                case TRANSACTION_getInstalledPackages /* 12 */:
                    List<PackageInfo> installedPackages = getInstalledPackages(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, installedPackages, 1);
                    return true;
                case TRANSACTION_queryIntentActivities /* 13 */:
                    List<ResolveInfo> listQueryIntentActivities = queryIntentActivities((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, listQueryIntentActivities, 1);
                    return true;
                case TRANSACTION_queryBroadcastReceivers /* 14 */:
                    List<ResolveInfo> listQueryBroadcastReceivers = queryBroadcastReceivers((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, listQueryBroadcastReceivers, 1);
                    return true;
                case TRANSACTION_queryIntentServices /* 15 */:
                    List<ResolveInfo> listQueryIntentServices = queryIntentServices((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, listQueryIntentServices, 1);
                    return true;
                case 16:
                    List<ProviderInfo> listQueryContentProviders = queryContentProviders(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, listQueryContentProviders, 1);
                    return true;
                case TRANSACTION_installPackageAsUser /* 17 */:
                    InstallResult installResultInstallPackageAsUser = installPackageAsUser(parcel.readString(), (InstallOption) _Parcel.readTypedObject(parcel, InstallOption.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, installResultInstallPackageAsUser, 1);
                    return true;
                case TRANSACTION_uninstallPackageAsUser /* 18 */:
                    uninstallPackageAsUser(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_uninstallPackage /* 19 */:
                    uninstallPackage(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_clearPackage /* 20 */:
                    clearPackage(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_stopPackage /* 21 */:
                    stopPackage(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_deleteUser /* 22 */:
                    deleteUser(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case TRANSACTION_isInstalled /* 23 */:
                    boolean zIsInstalled = isInstalled(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsInstalled ? 1 : 0);
                    return true;
                case TRANSACTION_getInstalledPackagesAsUser /* 24 */:
                    List<InstalledPackage> installedPackagesAsUser = getInstalledPackagesAsUser(parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, installedPackagesAsUser, 1);
                    return true;
                case TRANSACTION_getPackagesForUid /* 25 */:
                    String[] packagesForUid = getPackagesForUid(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStringArray(packagesForUid);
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
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> list, int i4) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i5 = 0; i5 < size; i5++) {
                parcel.writeTypedObject(list.get(i5), i4);
            }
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

    void clearPackage(String str, int i4);

    void deleteUser(int i4);

    ActivityInfo getActivityInfo(ComponentName componentName, int i4, int i5);

    ApplicationInfo getApplicationInfo(String str, int i4, int i5);

    List<ApplicationInfo> getInstalledApplications(int i4, int i5);

    List<PackageInfo> getInstalledPackages(int i4, int i5);

    List<InstalledPackage> getInstalledPackagesAsUser(int i4);

    PackageInfo getPackageInfo(String str, int i4, int i5);

    String[] getPackagesForUid(int i4, int i5);

    ProviderInfo getProviderInfo(ComponentName componentName, int i4, int i5);

    ActivityInfo getReceiverInfo(ComponentName componentName, int i4, int i5);

    ServiceInfo getServiceInfo(ComponentName componentName, int i4, int i5);

    InstallResult installPackageAsUser(String str, InstallOption installOption, int i4);

    boolean isInstalled(String str, int i4);

    List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i4, String str, int i5);

    List<ProviderInfo> queryContentProviders(String str, int i4, int i5, int i6);

    List<ResolveInfo> queryIntentActivities(Intent intent, int i4, String str, int i5);

    List<ResolveInfo> queryIntentServices(Intent intent, int i4, int i5);

    ResolveInfo resolveActivity(Intent intent, int i4, String str, int i5);

    ProviderInfo resolveContentProvider(String str, int i4, int i5);

    ResolveInfo resolveIntent(Intent intent, String str, int i4, int i5);

    ResolveInfo resolveService(Intent intent, int i4, String str, int i5);

    void stopPackage(String str, int i4);

    void uninstallPackage(String str);

    void uninstallPackageAsUser(String str, int i4);
}
