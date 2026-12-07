package top.niunaijun.blackbox.fake.service;

import android.app.AppOpsManager;
import black.android.app.BRAppOpsManager;
import black.android.os.BRServiceManager;
import black.com.android.internal.app.BRIAppOpsServiceStub;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.utils.MethodParameterUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IAppOpsManagerProxy extends BinderInvocationStub {
    private static final Set<String> BYPASS_EXACT = new HashSet(Arrays.asList("checkOperation", "checkOperationRaw", "checkOperationForDevice", "checkPackage", "noteOperation", "noteProxyOperation", "startOperation", "startProxyOperation", "finishOperation", "finishProxyOperation"));

    public IAppOpsManagerProxy() {
        super(BRServiceManager.get().getService("appops"));
    }

    private static Object fallbackAllowed(Method method) {
        Class<?> returnType = method.getReturnType();
        return (returnType == Integer.TYPE || returnType == Integer.class) ? 0 : null;
    }

    private static boolean isBypassed(String str) {
        return BYPASS_EXACT.contains(str) || str.startsWith("check") || str.startsWith("note") || str.startsWith("start") || str.startsWith("finish");
    }

    private static Object newAllowedSyncNotedAppOp(Class<?> cls, Object[] objArr) {
        int iIntValue;
        if (objArr == null) {
            iIntValue = 0;
            break;
        }
        int length = objArr.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                iIntValue = 0;
                break;
            }
            Object obj = objArr[i4];
            if (obj instanceof Integer) {
                iIntValue = ((Integer) obj).intValue();
                break;
            }
            i4++;
        }
        String hostPkg = BlackBoxCore.getHostPkg();
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            try {
                constructor.setAccessible(true);
                if (parameterTypes.length == 4) {
                    Class<?> cls2 = parameterTypes[0];
                    Class<?> cls3 = Integer.TYPE;
                    if (cls2 == cls3 && parameterTypes[1] == cls3 && parameterTypes[2] == String.class && parameterTypes[3] == String.class) {
                        return constructor.newInstance(0, Integer.valueOf(iIntValue), null, hostPkg);
                    }
                }
                if (parameterTypes.length == 3) {
                    Class<?> cls4 = parameterTypes[0];
                    Class<?> cls5 = Integer.TYPE;
                    if (cls4 == cls5 && parameterTypes[1] == cls5 && parameterTypes[2] == String.class) {
                        return constructor.newInstance(0, Integer.valueOf(iIntValue), null);
                    }
                }
                if (parameterTypes.length == 2 && parameterTypes[0] == Integer.TYPE && parameterTypes[1] == String.class) {
                    return constructor.newInstance(Integer.valueOf(iIntValue), null);
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BRIAppOpsServiceStub.get().asInterface(BRServiceManager.get().getService("appops"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        if (BRAppOpsManager.get(null)._check_mService() != null) {
            try {
                BRAppOpsManager.get((AppOpsManager) BlackBoxCore.getContext().getSystemService("appops"))._set_mService(getProxyInvocation());
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        replaceSystemService("appops");
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        Object objNewAllowedSyncNotedAppOp;
        String name = method.getName();
        if (isBypassed(name)) {
            Class<?> returnType = method.getReturnType();
            if (returnType == Void.TYPE) {
                return null;
            }
            if (returnType == Integer.TYPE || returnType == Integer.class) {
                return 0;
            }
            if ("android.app.SyncNotedAppOp".equals(returnType.getName()) && (objNewAllowedSyncNotedAppOp = newAllowedSyncNotedAppOp(returnType, objArr)) != null) {
                return objNewAllowedSyncNotedAppOp;
            }
        }
        try {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            MethodParameterUtils.replaceLastUid(objArr);
            return super.invoke(obj, method, objArr);
        } catch (SecurityException e4) {
            Slog.w(ClassInvocationStub.TAG, "AppOps invoke: SecurityException caught for " + name + ", allowing operation", e4);
            return fallbackAllowed(method);
        } catch (Exception e5) {
            Slog.e(ClassInvocationStub.TAG, "AppOps invoke: Error in method " + name, e5);
            return fallbackAllowed(method);
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
