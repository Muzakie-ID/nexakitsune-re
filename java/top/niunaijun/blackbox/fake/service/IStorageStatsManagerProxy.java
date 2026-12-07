package top.niunaijun.blackbox.fake.service;

import android.annotation.TargetApi;
import black.android.app.usage.BRIStorageStatsManagerStub;
import black.android.os.BRServiceManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.regex.Pattern;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.MethodParameterUtils;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(26)
public class IStorageStatsManagerProxy extends BinderInvocationStub {
    private static final Pattern UUID_PATTERN = Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    public IStorageStatsManagerProxy() {
        super(BRServiceManager.get().getService("storagestats"));
    }

    private static boolean isStorageUuid(String str) {
        return UUID_PATTERN.matcher(str).matches() || "primary_physical".equals(str) || "private".equals(str);
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BRIStorageStatsManagerStub.get().asInterface(BRServiceManager.get().getService("storagestats"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("storagestats");
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        MethodParameterUtils.replaceFirstAppPkg(objArr);
        if (objArr != null) {
            String hostPkg = BlackBoxCore.getHostPkg();
            int bUid = BActivityThread.getBUid();
            boolean zContains = method.getName().contains("Uid");
            for (int i4 = 0; i4 < objArr.length; i4++) {
                Object obj2 = objArr[i4];
                if (obj2 instanceof String) {
                    if (!isStorageUuid((String) obj2)) {
                        objArr[i4] = hostPkg;
                    }
                } else if (zContains && (obj2 instanceof Integer) && ((Integer) obj2).intValue() == bUid) {
                    objArr[i4] = Integer.valueOf(BlackBoxCore.getHostUid());
                }
            }
        }
        try {
            return super.invoke(obj, method, objArr);
        } catch (Throwable th) {
            th = th;
            if (th instanceof InvocationTargetException) {
                InvocationTargetException invocationTargetException = (InvocationTargetException) th;
                if (invocationTargetException.getTargetException() != null) {
                    th = invocationTargetException.getTargetException();
                }
            }
            BBDiag.log("IStorageStatsManagerProxy", method.getName() + " gagal: " + th);
            throw th;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
