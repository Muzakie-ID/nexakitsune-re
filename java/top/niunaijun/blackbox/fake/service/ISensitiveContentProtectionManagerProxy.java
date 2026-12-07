package top.niunaijun.blackbox.fake.service;

import android.os.IBinder;
import androidx.lifecycle.x;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ISensitiveContentProtectionManagerProxy extends BinderInvocationStub {
    public static final String TAG = "ISensitiveContentProtection";

    @ProxyMethod("setSensitiveContentProtection")
    public static class SetSensitiveContentProtection extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str;
            if (objArr != null && objArr.length > 0) {
                for (int i4 = 0; i4 < objArr.length; i4++) {
                    Object obj2 = objArr[i4];
                    if ((obj2 instanceof String) && (str = (String) obj2) != null && !str.equals(BlackBoxCore.getHostPkg())) {
                        StringBuilder sbI = x.i("Fixing package name in setSensitiveContentProtection: ", str, " -> ");
                        sbI.append(BlackBoxCore.getHostPkg());
                        Slog.d(ISensitiveContentProtectionManagerProxy.TAG, sbI.toString());
                        objArr[i4] = BlackBoxCore.getHostPkg();
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    public ISensitiveContentProtectionManagerProxy() {
        super(BRServiceManager.get().getService("sensitive_content_protection_service"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        try {
            IBinder service = BRServiceManager.get().getService("sensitive_content_protection_service");
            if (service == null) {
                return null;
            }
            return Class.forName("android.view.ISensitiveContentProtectionManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, service);
        } catch (Exception e4) {
            Slog.d(TAG, "getWho error: " + e4.getMessage());
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        if (BRServiceManager.get().getService("sensitive_content_protection_service") == null) {
            Slog.d(TAG, "Skipping SensitiveContentProtectionManagerService hook (service not found)");
        } else {
            replaceSystemService("sensitive_content_protection_service");
            Slog.d(TAG, "Hooked SensitiveContentProtectionManagerService");
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        IBinder service = BRServiceManager.get().getService("sensitive_content_protection_service");
        return (service == null || service == this) ? false : true;
    }
}
