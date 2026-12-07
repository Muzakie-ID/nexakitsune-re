package top.niunaijun.blackbox.fake.service;

import android.app.ActivityManager;
import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.IIntentReceiver;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.IInterface;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRActivityManagerOreo;
import black.android.app.BRLoadedApkReceiverDispatcher;
import black.android.app.BRLoadedApkReceiverDispatcherInnerReceiver;
import black.android.app.BRLoadedApkServiceDispatcher;
import black.android.app.BRLoadedApkServiceDispatcherInnerConnection;
import black.android.content.BRContentProviderNative;
import black.android.content.pm.BRUserInfo;
import black.android.util.BRSingleton;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.core.GmsCore;
import top.niunaijun.blackbox.core.env.AppSystemEnv;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.entity.am.RunningAppProcessInfo;
import top.niunaijun.blackbox.entity.am.RunningServiceInfo;
import top.niunaijun.blackbox.fake.delegate.ContentProviderDelegate;
import top.niunaijun.blackbox.fake.delegate.InnerReceiverDelegate;
import top.niunaijun.blackbox.fake.delegate.ServiceConnectionDelegate;
import top.niunaijun.blackbox.fake.frameworks.BActivityManager;
import top.niunaijun.blackbox.fake.frameworks.BPackageManager;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.fake.hook.ScanClass;
import top.niunaijun.blackbox.fake.service.base.PkgMethodProxy;
import top.niunaijun.blackbox.fake.service.context.providers.ContentProviderStub;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import top.niunaijun.blackbox.proxy.record.ProxyBroadcastRecord;
import top.niunaijun.blackbox.proxy.record.ProxyPendingRecord;
import top.niunaijun.blackbox.utils.MethodParameterUtils;
import top.niunaijun.blackbox.utils.Reflector;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BuildCompat;
import top.niunaijun.blackbox.utils.compat.ParceledListSliceCompat;
import top.niunaijun.blackbox.utils.compat.TaskDescriptionCompat;

/* JADX INFO: loaded from: classes.dex */
@ScanClass({ActivityManagerCommonProxy.class})
public class IActivityManagerProxy extends ClassInvocationStub {
    public static final String TAG = "ActivityManagerStub";

    @ProxyMethod("bindIsolatedService")
    public static class BindIsolatedService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            objArr[6] = null;
            return IActivityManagerProxy.BindServiceCommon(obj, method, objArr, 7);
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public boolean isEnable() {
            return BlackBoxCore.get().isBlackProcess() || BlackBoxCore.get().isServerProcess();
        }
    }

    @ProxyMethod("bindService")
    public static class BindService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return IActivityManagerProxy.BindServiceCommon(obj, method, objArr, 6);
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public boolean isEnable() {
            return BlackBoxCore.get().isBlackProcess() || BlackBoxCore.get().isServerProcess();
        }
    }

    @ProxyMethod("broadcastIntent")
    public static class BroadcastIntent extends MethodHook {
        public int getIntentIndex(Object[] objArr) {
            for (int i4 = 0; i4 < objArr.length; i4++) {
                if (objArr[i4] instanceof Intent) {
                    return i4;
                }
            }
            return 1;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int intentIndex = getIntentIndex(objArr);
            Intent intent = (Intent) objArr[intentIndex];
            Intent intentSendBroadcast = BlackBoxCore.getBActivityManager().sendBroadcast(intent, (String) objArr[intentIndex + 1], BActivityThread.getUserId());
            if (intentSendBroadcast != null) {
                intentSendBroadcast.setExtrasClassLoader(BActivityThread.getApplication().getClassLoader());
                ProxyBroadcastRecord.saveStub(intentSendBroadcast, intent, BActivityThread.getUserId());
                objArr[intentIndex] = intentSendBroadcast;
            }
            for (int i4 = 0; i4 < objArr.length; i4++) {
                if (objArr[i4] instanceof String[]) {
                    objArr[i4] = null;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("broadcastIntentWithFeature")
    public static class BroadcastIntentWithFeature extends BroadcastIntent {
    }

    @ProxyMethod("getContentProvider")
    public static class GetContentProvider extends MethodHook {
        public int getAuthIndex() {
            return BuildCompat.isQ() ? 2 : 1;
        }

        public int getUserIndex() {
            return getAuthIndex() + 1;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
            IBinder iBinderAcquireContentProviderClient;
            int authIndex = getAuthIndex();
            Object obj2 = objArr[authIndex];
            if (!(obj2 instanceof String)) {
                return method.invoke(obj, objArr);
            }
            if (ProxyManifest.isProxy((String) obj2)) {
                return method.invoke(obj, objArr);
            }
            if (BuildCompat.isQ()) {
                objArr[1] = BlackBoxCore.getHostPkg();
            }
            if (!obj2.equals("settings") && !obj2.equals("media") && !obj2.equals("telephony")) {
                String str = (String) obj2;
                if (!str.contains(GmsCore.GMS_PKG) && !str.contains(GmsCore.VENDING_PKG) && !str.contains(GmsCore.GSF_PKG) && !obj2.equals("com.google.android.gms.chimera") && !obj2.equals("com.huawei.android.launcher.settings") && !obj2.equals("com.hihonor.android.launcher.settings")) {
                    ProviderInfo providerInfoResolveContentProvider = BlackBoxCore.getBPackageManager().resolveContentProvider(str, 128, BActivityThread.getUserId());
                    if (providerInfoResolveContentProvider == null) {
                        return null;
                    }
                    if (BActivityThread.getAppPid() != -1) {
                        AppConfig appConfigInitProcess = BlackBoxCore.getBActivityManager().initProcess(providerInfoResolveContentProvider.packageName, providerInfoResolveContentProvider.processName, BActivityThread.getUserId());
                        iBinderAcquireContentProviderClient = appConfigInitProcess.bpid != BActivityThread.getAppPid() ? BlackBoxCore.getBActivityManager().acquireContentProviderClient(providerInfoResolveContentProvider) : null;
                        objArr[authIndex] = ProxyManifest.getProxyAuthorities(appConfigInitProcess.bpid);
                        objArr[getUserIndex()] = Integer.valueOf(BlackBoxCore.getHostUserId());
                    } else {
                        iBinderAcquireContentProviderClient = null;
                    }
                    if (iBinderAcquireContentProviderClient == null) {
                        return null;
                    }
                    Object objInvoke = method.invoke(obj, objArr);
                    Reflector.with(objInvoke).field("info").set(providerInfoResolveContentProvider);
                    Reflector.with(objInvoke).field("provider").set(new ContentProviderStub().wrapper(BRContentProviderNative.get().asInterface(iBinderAcquireContentProviderClient), providerInfoResolveContentProvider.packageName));
                    return objInvoke;
                }
            }
            Object objInvoke2 = method.invoke(obj, objArr);
            ContentProviderDelegate.update(objInvoke2, (String) obj2);
            return objInvoke2;
        }
    }

    @ProxyMethod("getIntentSender")
    public static class GetIntentSender extends MethodHook {
        private int getIntentsIndex(Object[] objArr) {
            for (int i4 = 0; i4 < objArr.length; i4++) {
                if (objArr[i4] instanceof Intent[]) {
                    return i4;
                }
            }
            return BuildCompat.isR() ? 6 : 5;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            int iIntValue = ((Integer) objArr[0]).intValue();
            Intent[] intentArr = (Intent[]) objArr[getIntentsIndex(objArr)];
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            for (int i4 = 0; i4 < intentArr.length; i4++) {
                Intent intent = intentArr[i4];
                if (iIntValue == 2) {
                    Intent intent2 = new Intent();
                    intent2.setComponent(new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.getProxyPendingActivity(BActivityThread.getAppPid())));
                    ProxyPendingRecord.saveStub(intent2, intent, BActivityThread.getUserId());
                    intentArr[i4] = intent2;
                }
            }
            IInterface iInterface = (IInterface) method.invoke(obj, objArr);
            if (iInterface != null) {
                String[] packagesForUid = BPackageManager.get().getPackagesForUid(BActivityThread.getCallingBUid());
                if (packagesForUid.length < 1) {
                    packagesForUid = new String[]{BlackBoxCore.getHostPkg()};
                }
                BlackBoxCore.getBActivityManager().getIntentSender(iInterface.asBinder(), packagesForUid[0], BActivityThread.getCallingBUid());
            }
            return iInterface;
        }
    }

    @ProxyMethod("getIntentSenderWithFeature")
    public static class GetIntentSenderWithFeature extends GetIntentSender {
    }

    @ProxyMethod("getIntentSenderWithSourceToken")
    public static class GetIntentSenderWithSourceToken extends GetIntentSender {
    }

    @ProxyMethod("getRunningAppProcesses")
    public static class GetRunningAppProcesses extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            RunningAppProcessInfo runningAppProcesses = BActivityManager.get().getRunningAppProcesses(BActivityThread.getAppPackageName(), BActivityThread.getUserId());
            return runningAppProcesses == null ? new ArrayList() : runningAppProcesses.mAppProcessInfoList;
        }
    }

    @ProxyMethod("getServices")
    public static class GetServices extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            RunningServiceInfo runningServices = BActivityManager.get().getRunningServices(BActivityThread.getAppPackageName(), BActivityThread.getUserId());
            return runningServices == null ? new ArrayList() : runningServices.mRunningServiceInfoList;
        }
    }

    @ProxyMethod("grantUriPermission")
    public static class GrantUriPermission extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceLastUid(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("peekService")
    public static class PeekService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceLastAppPkg(objArr);
            return BlackBoxCore.getBActivityManager().peekService((Intent) objArr[0], (String) objArr[1], BActivityThread.getUserId());
        }
    }

    @ProxyMethod("publishService")
    public static class PublishService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiver")
    public static class RegisterReceiver extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            Object obj2 = objArr[2];
            if (obj2 != null) {
                IIntentReceiver iIntentReceiver = (IIntentReceiver) obj2;
                IIntentReceiver iIntentReceiverCreateProxy = InnerReceiverDelegate.createProxy(iIntentReceiver);
                WeakReference<?> weakReferenceMDispatcher = BRLoadedApkReceiverDispatcherInnerReceiver.get(iIntentReceiver).mDispatcher();
                if (weakReferenceMDispatcher != null) {
                    BRLoadedApkReceiverDispatcher.get(weakReferenceMDispatcher.get())._set_mIIntentReceiver(iIntentReceiverCreateProxy);
                }
                objArr[2] = iIntentReceiverCreateProxy;
            }
            if (objArr[4] != null) {
                objArr[4] = null;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerReceiverWithFeature")
    public static class RegisterReceiverWithFeature extends MethodHook {
        public int getPermissionIndex() {
            return BuildCompat.isS() ? 6 : 5;
        }

        public int getReceiverIndex() {
            return BuildCompat.isS() ? 4 : 3;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            int receiverIndex = getReceiverIndex();
            Object obj2 = objArr[receiverIndex];
            if (obj2 != null) {
                IIntentReceiver iIntentReceiver = (IIntentReceiver) obj2;
                IIntentReceiver iIntentReceiverCreateProxy = InnerReceiverDelegate.createProxy(iIntentReceiver);
                WeakReference<?> weakReferenceMDispatcher = BRLoadedApkReceiverDispatcherInnerReceiver.get(iIntentReceiver).mDispatcher();
                if (weakReferenceMDispatcher != null) {
                    BRLoadedApkReceiverDispatcher.get(weakReferenceMDispatcher.get())._set_mIIntentReceiver(iIntentReceiverCreateProxy);
                }
                objArr[receiverIndex] = iIntentReceiverCreateProxy;
            }
            if (objArr[getPermissionIndex()] != null) {
                objArr[getPermissionIndex()] = null;
            }
            if (BuildCompat.isU()) {
                int length = objArr.length - 1;
                int iIntValue = ((Integer) objArr[length]).intValue();
                if ((iIntValue & 4) == 0 && (iIntValue & 2) == 0) {
                    iIntValue |= 4;
                }
                objArr[length] = Integer.valueOf(iIntValue);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("sendIntentSender")
    public static class SendIntentSender extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("setActivityLocusContext")
    public static class SetActivityLocusContext extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length >= 2) {
                        String str = (String) objArr[1];
                        String appPackageName = BActivityThread.getAppPackageName();
                        if (str != null && !str.equals(appPackageName)) {
                            Slog.w(IActivityManagerProxy.TAG, "SetActivityLocusContext: Attempting to set locus context for different package: " + str + " (current: " + appPackageName + "), returning success");
                            return null;
                        }
                    }
                } catch (SecurityException e4) {
                    Slog.w(IActivityManagerProxy.TAG, "SetActivityLocusContext: SecurityException caught, returning success", e4);
                    return null;
                } catch (Exception e5) {
                    Slog.e(IActivityManagerProxy.TAG, "SetActivityLocusContext: Error setting locus context", e5);
                    return null;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setTaskDescription")
    public static class SetTaskDescription extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            objArr[1] = TaskDescriptionCompat.fix((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startService")
    public static class StartService extends MethodHook {
        public int getRequireForeground() {
            return BuildCompat.isOreo() ? 3 : -1;
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Intent intent = (Intent) objArr[1];
            String str = (String) objArr[2];
            if (BlackBoxCore.getBPackageManager().resolveService(intent, 0, str, BActivityThread.getUserId()) == null) {
                return method.invoke(obj, objArr);
            }
            int requireForeground = getRequireForeground();
            return BlackBoxCore.getBActivityManager().startService(intent, str, requireForeground != -1 ? ((Boolean) objArr[requireForeground]).booleanValue() : false, BActivityThread.getUserId());
        }
    }

    @ProxyMethod("stopService")
    public static class StopService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Intent intent = (Intent) objArr[1];
                String str = (String) objArr[2];
                if (intent != null && intent.getComponent() != null) {
                    String packageName = intent.getComponent().getPackageName();
                    String appPackageName = BActivityThread.getAppPackageName();
                    if (!packageName.equals(appPackageName)) {
                        Slog.w(IActivityManagerProxy.TAG, "StopService: Attempting to stop service from different package: " + packageName + " (current: " + appPackageName + "), returning false");
                        return Boolean.FALSE;
                    }
                }
                return Integer.valueOf(BlackBoxCore.getBActivityManager().stopService(intent, str, BActivityThread.getUserId()));
            } catch (SecurityException e4) {
                Slog.w(IActivityManagerProxy.TAG, "StopService: SecurityException caught, returning false", e4);
                return Boolean.FALSE;
            } catch (Exception e5) {
                Slog.e(IActivityManagerProxy.TAG, "StopService: Error stopping service", e5);
                return Boolean.FALSE;
            }
        }
    }

    @ProxyMethod("stopServiceToken")
    public static class StopServiceToken extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                ComponentName componentName = (ComponentName) objArr[0];
                IBinder iBinder = (IBinder) objArr[1];
                if (componentName != null) {
                    String packageName = componentName.getPackageName();
                    String appPackageName = BActivityThread.getAppPackageName();
                    if (!packageName.equals(appPackageName)) {
                        Slog.w(IActivityManagerProxy.TAG, "StopServiceToken: Attempting to stop service from different package: " + packageName + " (current: " + appPackageName + "), returning true");
                        return Boolean.TRUE;
                    }
                }
                BlackBoxCore.getBActivityManager().stopServiceToken(componentName, iBinder, BActivityThread.getUserId());
                return Boolean.TRUE;
            } catch (SecurityException e4) {
                Slog.w(IActivityManagerProxy.TAG, "StopServiceToken: SecurityException caught, returning true", e4);
                return Boolean.TRUE;
            } catch (Exception e5) {
                Slog.e(IActivityManagerProxy.TAG, "StopServiceToken: Error stopping service token", e5);
                return Boolean.TRUE;
            }
        }
    }

    @ProxyMethod("unbindService")
    public static class UnbindService extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[0];
            if (iServiceConnection == null) {
                return method.invoke(obj, objArr);
            }
            BlackBoxCore.getBActivityManager().unbindService(iServiceConnection.asBinder(), BActivityThread.getUserId());
            ServiceConnectionDelegate delegate = ServiceConnectionDelegate.getDelegate(iServiceConnection.asBinder());
            if (delegate != null) {
                objArr[0] = delegate;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("bindServiceInstance")
    public static class bindServiceInstance extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return IActivityManagerProxy.BindServiceCommon(obj, method, objArr, 7);
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public boolean isEnable() {
            return BlackBoxCore.get().isBlackProcess() || BlackBoxCore.get().isServerProcess();
        }
    }

    @ProxyMethod("checkPermission")
    public static class checkPermission extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceLastUid(objArr);
            String str = (String) objArr[0];
            if (str.equals("android.permission.ACCOUNT_MANAGER") || str.equals("android.permission.SEND_SMS")) {
                return 0;
            }
            if (IActivityManagerProxy.isAudioPermission(str)) {
                Slog.d(IActivityManagerProxy.TAG, "ActivityManager checkPermission: Granting audio permission: ".concat(str));
                return 0;
            }
            if (!IActivityManagerProxy.isStorageOrMediaPermission(str)) {
                return method.invoke(obj, objArr);
            }
            Slog.d(IActivityManagerProxy.TAG, "ActivityManager checkPermission: Granting storage/media permission: ".concat(str));
            return 0;
        }
    }

    @ProxyMethod("checkPermissionForDevice")
    public static class checkPermissionForDevice extends MethodHook {
        /* JADX WARN: Code duplicated, block: B:17:0x0031  */
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str;
            if (objArr != null && objArr.length > 2) {
                Object obj2 = objArr[2];
                if ((obj2 instanceof Integer) && ((Integer) obj2).intValue() == BlackBoxCore.getBUid()) {
                    objArr[2] = Integer.valueOf(BlackBoxCore.getHostUid());
                }
            }
            if (objArr == null || objArr.length <= 0) {
                str = null;
            } else {
                Object obj3 = objArr[0];
                if (obj3 instanceof String) {
                    str = (String) obj3;
                } else {
                    str = null;
                }
            }
            if (str == null || !(str.equals("android.permission.ACCOUNT_MANAGER") || str.equals("android.permission.SEND_SMS") || IActivityManagerProxy.isAudioPermission(str) || IActivityManagerProxy.isStorageOrMediaPermission(str))) {
                return method.invoke(obj, objArr);
            }
            return 0;
        }
    }

    @ProxyMethod("checkUriPermission")
    public static class checkUriPermission extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("finishReceiver")
    public static class finishReceiver extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getCurrentUser")
    public static class getCurrentUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return BRUserInfo.get()._new(BActivityThread.getUserId(), "BlackBox", BRUserInfo.get().FLAG_PRIMARY().intValue());
        }
    }

    @ProxyMethod("getHistoricalProcessExitReasons")
    public static class getHistoricalProcessExitReasons extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(new ArrayList());
        }
    }

    @ProxyMethod("getPackageForIntentSender")
    public static class getPackageForIntentSender extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return BlackBoxCore.getBActivityManager().getPackageForIntentSender(((IInterface) objArr[0]).asBinder());
        }
    }

    @ProxyMethod("getUidForIntentSender")
    public static class getUidForIntentSender extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Integer.valueOf(BlackBoxCore.getBActivityManager().getUidForIntentSender(((IInterface) objArr[0]).asBinder()));
        }
    }

    @ProxyMethod("registerUidObserver")
    public static class registerUidObserver extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("setRequestedOrientation")
    public static class setRequestedOrientation extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }
    }

    @ProxyMethod("setServiceForeground")
    public static class setServiceForeground extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            for (int length = objArr.length - 1; length >= 0; length--) {
                if (objArr[length] instanceof Integer) {
                    objArr[length] = 0;
                    break;
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterReceiver")
    public static class unregisterReceiver extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterUidObserver")
    public static class unregisterUidObserver extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("updateConfiguration")
    public static class updateConfiguration extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    public static Object BindServiceCommon(Object obj, Method method, Object[] objArr, int i4) {
        int flagsIndex;
        try {
            Intent intent = (Intent) objArr[2];
            String str = (String) objArr[3];
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[4];
            if (intent == null) {
                Slog.w(TAG, "BindServiceCommon: Intent is null, proceeding with original call");
                return method.invoke(obj, objArr);
            }
            int intExtra = intent.getIntExtra("_B_|_UserId", -1);
            if (intExtra == -1) {
                intExtra = BActivityThread.getUserId();
            }
            ResolveInfo resolveInfoResolveService = BlackBoxCore.getBPackageManager().resolveService(intent, 0, str, intExtra);
            if (resolveInfoResolveService != null || AppSystemEnv.isOpenPackage(intent.getComponent())) {
                Intent intentBindService = BlackBoxCore.getBActivityManager().bindService(intent, iServiceConnection == null ? null : iServiceConnection.asBinder(), str, intExtra);
                if (iServiceConnection != null) {
                    if (intent.getComponent() == null && resolveInfoResolveService != null) {
                        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                        intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                    }
                    IServiceConnection iServiceConnectionCreateProxy = ServiceConnectionDelegate.createProxy(iServiceConnection, intent);
                    objArr[4] = iServiceConnectionCreateProxy;
                    WeakReference<?> weakReferenceMDispatcher = BRLoadedApkServiceDispatcherInnerConnection.get(iServiceConnection).mDispatcher();
                    if (weakReferenceMDispatcher != null) {
                        BRLoadedApkServiceDispatcher.get(weakReferenceMDispatcher.get())._set_mConnection(iServiceConnectionCreateProxy);
                    }
                }
                if (intentBindService != null && intentBindService.getComponent() != null && intentBindService.getComponent().getPackageName().equals(BlackBoxCore.getHostPkg()) && (flagsIndex = getFlagsIndex(objArr)) >= 0) {
                    objArr[flagsIndex] = Integer.valueOf(MethodParameterUtils.toInt(objArr[flagsIndex]) & Integer.MAX_VALUE);
                }
                objArr[i4] = BlackBoxCore.getHostPkg();
                if (intentBindService != null) {
                    objArr[2] = intentBindService;
                    return method.invoke(obj, objArr);
                }
            }
            return method.invoke(obj, objArr);
        } catch (Exception e4) {
            Slog.e(TAG, "BindServiceCommon: Unexpected error", e4);
            return method.invoke(obj, objArr);
        }
    }

    private static int getFlagsIndex(Object[] objArr) {
        for (int i4 = 5; i4 < objArr.length; i4++) {
            Object obj = objArr[i4];
            if ((obj instanceof Integer) || (obj instanceof Long)) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAudioPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.RECORD_AUDIO") || str.equals("android.permission.CAPTURE_AUDIO_OUTPUT") || str.equals("android.permission.MODIFY_AUDIO_SETTINGS") || str.equals("android.permission.FOREGROUND_SERVICE_MICROPHONE") || str.equals("android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION") || str.equals("android.permission.FOREGROUND_SERVICE_CAMERA") || str.equals("android.permission.FOREGROUND_SERVICE_LOCATION") || str.equals("android.permission.FOREGROUND_SERVICE_HEALTH") || str.equals("android.permission.FOREGROUND_SERVICE_DATA_SYNC") || str.equals("android.permission.FOREGROUND_SERVICE_SPECIAL_USE") || str.equals("android.permission.FOREGROUND_SERVICE_SYSTEM_EXEMPTED") || str.equals("android.permission.FOREGROUND_SERVICE_PHONE_CALL") || str.equals("android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isStorageOrMediaPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.READ_EXTERNAL_STORAGE") || str.equals("android.permission.WRITE_EXTERNAL_STORAGE") || str.equals("android.permission.READ_MEDIA_AUDIO") || str.equals("android.permission.READ_MEDIA_VIDEO") || str.equals("android.permission.READ_MEDIA_IMAGES") || str.equals("android.permission.READ_MEDIA_VISUAL") || str.equals("android.permission.READ_MEDIA_AURAL") || str.equals("android.permission.ACCESS_MEDIA_LOCATION") || str.equals("android.permission.READ_MEDIA_AUDIO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VIDEO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_IMAGES_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_AURAL_USER_SELECTED");
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        Object objGDefault;
        if (BuildCompat.isOreo()) {
            objGDefault = BRActivityManagerOreo.get().IActivityManagerSingleton();
        } else {
            objGDefault = BuildCompat.isL() ? BRActivityManagerNative.get().gDefault() : null;
        }
        return BRSingleton.get(objGDefault).get();
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        Object objGDefault;
        if (BuildCompat.isOreo()) {
            objGDefault = BRActivityManagerOreo.get().IActivityManagerSingleton();
        } else {
            objGDefault = BuildCompat.isL() ? BRActivityManagerNative.get().gDefault() : null;
        }
        BRSingleton.get(objGDefault)._set_mInstance(obj2);
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        try {
            return super.invoke(obj, method, objArr);
        } catch (SecurityException e4) {
            String name = method.getName();
            Slog.w(TAG, "ActivityManager invoke: SecurityException in " + name + ", returning safe default", e4);
            if (name.startsWith("set") || name.startsWith("update") || name.startsWith("get") || name.startsWith("query")) {
                return null;
            }
            if (name.startsWith("start") || name.startsWith("bind")) {
                return Boolean.FALSE;
            }
            if (name.startsWith("stop") || name.startsWith("unbind")) {
                return Boolean.TRUE;
            }
            return null;
        } catch (Exception e5) {
            Slog.e(TAG, "ActivityManager invoke: Unexpected error in " + method.getName(), e5);
            return super.invoke(obj, method, objArr);
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return getProxyInvocation() != getWho();
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        addMethodHook(new PkgMethodProxy("getAppStartMode"));
        addMethodHook(new PkgMethodProxy("setAppLockedVerifying"));
        addMethodHook(new PkgMethodProxy("reportJunkFromApp"));
    }
}
