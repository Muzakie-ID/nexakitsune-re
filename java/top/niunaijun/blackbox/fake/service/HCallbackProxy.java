package top.niunaijun.blackbox.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import black.android.app.ActivityThreadActivityClientRecordContext;
import black.android.app.BRActivityClient;
import black.android.app.BRActivityClientActivityClientControllerSingleton;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRActivityThread;
import black.android.app.BRActivityThreadActivityClientRecord;
import black.android.app.BRActivityThreadCreateServiceData;
import black.android.app.BRActivityThreadH;
import black.android.app.BRIActivityManager;
import black.android.app.servertransaction.BRClientTransaction;
import black.android.app.servertransaction.BRLaunchActivityItem;
import black.android.app.servertransaction.LaunchActivityItemContext;
import black.android.os.BRHandler;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.fake.hook.IInjectHook;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import top.niunaijun.blackbox.proxy.record.ProxyActivityRecord;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class HCallbackProxy implements IInjectHook, Handler.Callback {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TAG = "HCallbackStub";
    private AtomicBoolean mBeing = new AtomicBoolean($assertionsDisabled);
    private Handler.Callback mOtherCallback;

    private void checkActivityClient() {
        try {
            Object activityClientController = BRActivityClient.get().getActivityClientController();
            if (activityClientController instanceof Proxy) {
                return;
            }
            IActivityClientProxy iActivityClientProxy = new IActivityClientProxy(activityClientController);
            iActivityClientProxy.onlyProxy(true);
            iActivityClientProxy.injectHook();
            BRActivityClientActivityClientControllerSingleton.get(BRActivityClient.get(BRActivityClient.get().getInstance()).INTERFACE_SINGLETON())._set_mKnownInstance(iActivityClientProxy.getProxyInvocation());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private Handler getH() {
        return BRActivityThread.get(BlackBoxCore.mainThread()).mH();
    }

    private Handler.Callback getHCallback() {
        return BRHandler.get(getH()).mCallback();
    }

    private Object getLaunchActivityItem(Object obj) {
        List<Object> listMActivityCallbacks = BRClientTransaction.get(obj).mActivityCallbacks();
        if (listMActivityCallbacks == null) {
            Slog.e(TAG, "mActivityCallbacks is null for clientTransaction: " + obj);
            return null;
        }
        for (Object obj2 : listMActivityCallbacks) {
            if (BRLaunchActivityItem.getRealClass().getName().equals(obj2.getClass().getCanonicalName())) {
                return obj2;
            }
        }
        return null;
    }

    private boolean handleCreateService(Object obj) {
        if (BActivityThread.getAppConfig() != null) {
            String appPackageName = BActivityThread.getAppPackageName();
            ServiceInfo serviceInfoInfo = BRActivityThreadCreateServiceData.get(obj).info();
            if (!serviceInfoInfo.name.equals(ProxyManifest.getProxyService(BActivityThread.getAppPid())) && !serviceInfoInfo.name.equals(ProxyManifest.getProxyJobService(BActivityThread.getAppPid()))) {
                Slog.d(TAG, "handleCreateService: " + obj);
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(appPackageName, serviceInfoInfo.name));
                BlackBoxCore.getBActivityManager().startService(intent, null, $assertionsDisabled, BActivityThread.getUserId());
                return true;
            }
        }
        return $assertionsDisabled;
    }

    private boolean handleLaunchActivity(Object obj) {
        Intent intent;
        IBinder iBinderMActivityToken;
        ProxyActivityRecord proxyActivityRecordCreate;
        ActivityInfo activityInfo;
        Object launchActivityItem = BuildCompat.isPie() ? getLaunchActivityItem(obj) : obj;
        if (launchActivityItem == null) {
            return $assertionsDisabled;
        }
        if (BuildCompat.isPie()) {
            intent = BRLaunchActivityItem.get(launchActivityItem).mIntent();
            iBinderMActivityToken = BRClientTransaction.get(obj).mActivityToken();
        } else {
            ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext = BRActivityThreadActivityClientRecord.get(launchActivityItem);
            intent = activityThreadActivityClientRecordContext.intent();
            iBinderMActivityToken = activityThreadActivityClientRecordContext.token();
        }
        if (intent != null && (activityInfo = (proxyActivityRecordCreate = ProxyActivityRecord.create(intent)).mActivityInfo) != null) {
            if (BActivityThread.getAppConfig() == null) {
                BlackBoxCore.getBActivityManager().restartProcess(activityInfo.packageName, activityInfo.processName, proxyActivityRecordCreate.mUserId);
                Intent launchIntentForPackage = BlackBoxCore.getBPackageManager().getLaunchIntentForPackage(activityInfo.packageName, proxyActivityRecordCreate.mUserId);
                intent.setExtrasClassLoader(getClass().getClassLoader());
                ProxyActivityRecord.saveStub(intent, launchIntentForPackage, proxyActivityRecordCreate.mActivityInfo, proxyActivityRecordCreate.mActivityRecord, proxyActivityRecordCreate.mUserId);
                if (BuildCompat.isPie()) {
                    LaunchActivityItemContext launchActivityItemContext = BRLaunchActivityItem.get(launchActivityItem);
                    launchActivityItemContext._set_mIntent(intent);
                    launchActivityItemContext._set_mInfo(activityInfo);
                } else {
                    ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext2 = BRActivityThreadActivityClientRecord.get(launchActivityItem);
                    activityThreadActivityClientRecordContext2._set_intent(intent);
                    activityThreadActivityClientRecordContext2._set_activityInfo(activityInfo);
                }
                return true;
            }
            if (!BActivityThread.currentActivityThread().isInit()) {
                BActivityThread.currentActivityThread().bindApplication(activityInfo.packageName, activityInfo.processName);
                return true;
            }
            BlackBoxCore.getBActivityManager().onActivityCreated(BRIActivityManager.get(BRActivityManagerNative.get().getDefault()).getTaskForActivity(iBinderMActivityToken, $assertionsDisabled).intValue(), iBinderMActivityToken, proxyActivityRecordCreate.mActivityRecord);
            if (BuildCompat.isTiramisu()) {
                LaunchActivityItemContext launchActivityItemContext2 = BRLaunchActivityItem.get(launchActivityItem);
                launchActivityItemContext2._set_mIntent(proxyActivityRecordCreate.mTarget);
                launchActivityItemContext2._set_mInfo(activityInfo);
            } else if (BuildCompat.isS()) {
                ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext3 = BRActivityThreadActivityClientRecord.get(BRActivityThread.get(BlackBoxCore.mainThread()).getLaunchingActivity(iBinderMActivityToken));
                activityThreadActivityClientRecordContext3._set_intent(proxyActivityRecordCreate.mTarget);
                activityThreadActivityClientRecordContext3._set_activityInfo(activityInfo);
                activityThreadActivityClientRecordContext3._set_packageInfo(BActivityThread.currentActivityThread().getPackageInfo());
                checkActivityClient();
            } else if (BuildCompat.isPie()) {
                LaunchActivityItemContext launchActivityItemContext3 = BRLaunchActivityItem.get(launchActivityItem);
                launchActivityItemContext3._set_mIntent(proxyActivityRecordCreate.mTarget);
                launchActivityItemContext3._set_mInfo(activityInfo);
            } else {
                ActivityThreadActivityClientRecordContext activityThreadActivityClientRecordContext4 = BRActivityThreadActivityClientRecord.get(launchActivityItem);
                activityThreadActivityClientRecordContext4._set_intent(proxyActivityRecordCreate.mTarget);
                activityThreadActivityClientRecordContext4._set_activityInfo(activityInfo);
            }
        }
        return $assertionsDisabled;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x0020, B:10:0x0028, B:20:0x005f, B:22:0x006f, B:25:0x007b, B:27:0x007f, B:15:0x003b, B:17:0x004b, B:19:0x0053), top: B:34:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #0 {all -> 0x0039, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x0020, B:10:0x0028, B:20:0x005f, B:22:0x006f, B:25:0x007b, B:27:0x007f, B:15:0x003b, B:17:0x004b, B:19:0x0053), top: B:34:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x0020, B:10:0x0028, B:20:0x005f, B:22:0x006f, B:25:0x007b, B:27:0x007f, B:15:0x003b, B:17:0x004b, B:19:0x0053), top: B:34:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[DONT_GENERATE] */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Handler.Callback callback;
        boolean zHandleMessage;
        if (this.mBeing.getAndSet(true)) {
            return $assertionsDisabled;
        }
        try {
            if (BuildCompat.isPie()) {
                if (message.what == BRActivityThreadH.get().EXECUTE_TRANSACTION().intValue() && handleLaunchActivity(message.obj)) {
                    getH().sendMessageAtFrontOfQueue(Message.obtain(message));
                    return true;
                }
                if (message.what == BRActivityThreadH.get().CREATE_SERVICE().intValue()) {
                    zHandleMessage = handleCreateService(message.obj);
                } else {
                    callback = this.mOtherCallback;
                    if (callback != null) {
                        return $assertionsDisabled;
                    }
                    zHandleMessage = callback.handleMessage(message);
                }
                return zHandleMessage;
            }
            if (message.what == BRActivityThreadH.get().LAUNCH_ACTIVITY().intValue() && handleLaunchActivity(message.obj)) {
                getH().sendMessageAtFrontOfQueue(Message.obtain(message));
                return true;
            }
            if (message.what == BRActivityThreadH.get().CREATE_SERVICE().intValue()) {
                zHandleMessage = handleCreateService(message.obj);
            } else {
                callback = this.mOtherCallback;
                if (callback != null) {
                    return $assertionsDisabled;
                }
                zHandleMessage = callback.handleMessage(message);
            }
            return zHandleMessage;
        } finally {
            this.mBeing.set($assertionsDisabled);
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public void injectHook() {
        Handler.Callback hCallback = getHCallback();
        this.mOtherCallback = hCallback;
        if (hCallback != null && (hCallback == this || hCallback.getClass().getName().equals(getClass().getName()))) {
            this.mOtherCallback = null;
        }
        BRHandler.get(getH())._set_mCallback(this);
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        Handler.Callback hCallback = getHCallback();
        if (hCallback == null || hCallback == this) {
            return $assertionsDisabled;
        }
        return true;
    }
}
