package top.niunaijun.blackbox.fake.service;

import android.os.Environment;
import android.os.Process;
import android.os.storage.StorageVolume;
import androidx.annotation.Keep;
import black.android.os.BRServiceManager;
import black.android.os.mount.BRIMountServiceStub;
import black.android.os.storage.BRIStorageManagerStub;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class IStorageManagerProxy extends BinderInvocationStub {
    private static final String DTAG = "IStorageManagerProxy";
    private static final Set<String> sDiagSeen = Collections.synchronizedSet(new HashSet());
    private static final ThreadLocal<Boolean> sInDiag = new ThreadLocal<>();
    private static volatile boolean sProbed = false;
    private static volatile int sHeartbeat = 0;

    @ProxyMethod("getVolumeList")
    public static class GetVolumeList extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (BlackBoxCore.get().isServerProcess()) {
                return method.invoke(obj, objArr);
            }
            int bUid = BActivityThread.getBUid();
            int userId = BActivityThread.getUserId();
            String appPackageName = BActivityThread.getAppPackageName();
            int i4 = 0;
            if (objArr != null) {
                int length = objArr.length;
                int iIntValue = 0;
                boolean z3 = false;
                while (i4 < length) {
                    Object obj2 = objArr[i4];
                    if (obj2 instanceof Integer) {
                        if (z3) {
                            iIntValue = ((Integer) obj2).intValue();
                        } else {
                            z3 = true;
                        }
                    }
                    i4++;
                }
                i4 = iIntValue;
            }
            try {
                StorageVolume[] volumeList = BlackBoxCore.getBStorageManager().getVolumeList(bUid, appPackageName, i4, userId);
                if (volumeList != null && volumeList.length > 0) {
                    return volumeList;
                }
            } catch (Throwable th) {
                Slog.e(IStorageManagerProxy.DTAG, "getVolumeList hook failed: " + th);
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("mkdirs")
    public static class mkdirs extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    public IStorageManagerProxy() {
        super(BRServiceManager.get().getService("mount"));
    }

    private void diagCall(Method method, Object[] objArr) {
        try {
            if (BlackBoxCore.get().isServerProcess()) {
                return;
            }
            Boolean bool = Boolean.TRUE;
            ThreadLocal<Boolean> threadLocal = sInDiag;
            if (bool.equals(threadLocal.get())) {
                return;
            }
            String appPackageName = BActivityThread.getAppPackageName();
            String str = appPackageName + "|" + method.getName();
            Set<String> set = sDiagSeen;
            if (set.size() < 80 && set.add(str)) {
                threadLocal.set(bool);
                try {
                    StringBuilder sb = new StringBuilder();
                    if (objArr != null) {
                        int length = objArr.length;
                        for (int i4 = 0; i4 < length; i4++) {
                            Object obj = objArr[i4];
                            sb.append(obj == null ? "null" : obj.getClass().getSimpleName());
                            sb.append(',');
                        }
                    }
                    BBDiag.log(DTAG, "call pkg=" + appPackageName + " method=" + method.getName() + " args=[" + ((Object) sb) + "]");
                } finally {
                    sInDiag.set(Boolean.FALSE);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void diagHeartbeat(Method method) {
        try {
            if (sHeartbeat < 40) {
                Boolean bool = Boolean.TRUE;
                ThreadLocal<Boolean> threadLocal = sInDiag;
                if (bool.equals(threadLocal.get())) {
                    return;
                }
                int i4 = sHeartbeat + 1;
                sHeartbeat = i4;
                threadLocal.set(bool);
                try {
                    BBDiag.log(DTAG, "invoke#" + i4 + " pid=" + Process.myPid() + " server=" + BlackBoxCore.get().isServerProcess() + " pkg=" + BActivityThread.getAppPackageName() + " method=" + method.getName());
                } finally {
                    sInDiag.set(Boolean.FALSE);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Keep
    public static String diagVersion() {
        return "diag-v4";
    }

    private void diagVolumes(Method method, Object obj) {
        String strValueOf;
        try {
            if (BlackBoxCore.get().isServerProcess()) {
                return;
            }
            Boolean bool = Boolean.TRUE;
            ThreadLocal<Boolean> threadLocal = sInDiag;
            if (!bool.equals(threadLocal.get()) && "getVolumeList".equals(method.getName())) {
                String appPackageName = BActivityThread.getAppPackageName();
                if (sDiagSeen.add("vol|" + appPackageName)) {
                    threadLocal.set(bool);
                    try {
                        if (obj instanceof StorageVolume[]) {
                            StorageVolume[] storageVolumeArr = (StorageVolume[]) obj;
                            for (int i4 = 0; i4 < storageVolumeArr.length; i4++) {
                                try {
                                    strValueOf = String.valueOf(storageVolumeArr[i4].getDirectory());
                                } catch (Throwable th) {
                                    strValueOf = "ERR " + th;
                                }
                                BBDiag.log(DTAG, "pkg=" + appPackageName + " getVolumeList[" + i4 + "] dir=" + strValueOf);
                            }
                        } else {
                            BBDiag.log(DTAG, "pkg=" + appPackageName + " getVolumeList hasil bukan StorageVolume[]: " + obj);
                        }
                        if (!sProbed) {
                            sProbed = true;
                            try {
                                BBDiag.log(DTAG, "probe Environment.getExternalStorageDirectory()=" + Environment.getExternalStorageDirectory());
                            } catch (Throwable th2) {
                                BBDiag.log(DTAG, "probe Environment ERR " + th2);
                            }
                            BBDiag.log(DTAG, "probe env EXTERNAL_STORAGE=" + System.getenv("EXTERNAL_STORAGE") + " EMULATED_STORAGE_TARGET=" + System.getenv("EMULATED_STORAGE_TARGET") + " SECONDARY_STORAGE=" + System.getenv("SECONDARY_STORAGE"));
                        }
                        sInDiag.set(Boolean.FALSE);
                    } catch (Throwable th3) {
                        sInDiag.set(Boolean.FALSE);
                        throw th3;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BuildCompat.isOreo() ? BRIStorageManagerStub.get().asInterface(BRServiceManager.get().getService("mount")) : BRIMountServiceStub.get().asInterface(BRServiceManager.get().getService("mount"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("mount");
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub, top.niunaijun.blackbox.fake.hook.IInjectHook
    public void injectHook() {
        super.injectHook();
        try {
            BBDiag.log(DTAG, "injectHook pid=" + Process.myPid() + " server=" + BlackBoxCore.get().isServerProcess());
        } catch (Throwable unused) {
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        diagHeartbeat(method);
        diagCall(method, objArr);
        Object objInvoke = super.invoke(obj, method, objArr);
        diagVolumes(method, objInvoke);
        return objInvoke;
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
