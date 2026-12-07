package top.niunaijun.blackbox.fake.service.context.providers;

import android.os.Bundle;
import android.os.IInterface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderStub extends ClassInvocationStub implements BContentProvider {
    public static final String TAG = "ContentProviderStub";
    private String mAppPkg;
    private IInterface mBase;

    private Object getSafeDefaultValue(Method method) {
        Class<?> returnType = method.getReturnType();
        if (returnType == Void.TYPE) {
            return null;
        }
        if (returnType == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (returnType == Integer.TYPE) {
            return 0;
        }
        if (returnType == Long.TYPE) {
            return 0L;
        }
        if (returnType == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (returnType == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (returnType == Short.TYPE) {
            return (short) 0;
        }
        if (returnType == Byte.TYPE) {
            return (byte) 0;
        }
        if (returnType == Character.TYPE) {
            return (char) 0;
        }
        if (returnType == Bundle.class) {
            return new Bundle();
        }
        return null;
    }

    private Object invokeBase(Method method, Object[] objArr) throws Throwable {
        try {
            return method.invoke(this.mBase, objArr);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() != null) {
                throw e4.getCause();
            }
            throw e4;
        }
    }

    private boolean isGuardedMethod(String str) {
        return str.equals("query") || str.equals("insert") || str.equals("update") || str.equals("delete") || str.equals("bulkInsert") || str.equals("call");
    }

    private boolean isSystemProviderAuthority(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("settings") || str.equals("settings_global") || str.equals("settings_system") || str.equals("settings_secure") || str.equals("media") || str.equals("telephony") || str.startsWith("android.provider.Settings");
    }

    private boolean isUidMismatchError(Throwable th) {
        String message;
        if (th == null || (message = th.getMessage()) == null) {
            return false;
        }
        return (message.contains("Calling uid") && message.contains("doesn't match source uid")) || (message.contains("uid") && message.contains("permission")) || message.contains("SecurityException") || message.contains("UID mismatch");
    }

    private boolean messageContains(Throwable th, String str, String str2) {
        String message = th.getMessage();
        if (message == null) {
            return false;
        }
        return message.contains(str) || message.contains(str2);
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return this.mBase;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        if ("asBinder".equals(name)) {
            return invokeBase(method, objArr);
        }
        if (objArr != null) {
            ContextCompat.replaceAttributionSourceInArgs(objArr);
            if (objArr.length > 0) {
                Object obj2 = objArr[0];
                if ((obj2 instanceof String) && !isSystemProviderAuthority((String) obj2)) {
                    objArr[0] = BlackBoxCore.getHostPkg();
                }
            }
        }
        try {
            return method.invoke(this.mBase, objArr);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            Throwable cause2 = e4;
            if (cause != null) {
                cause2 = e4.getCause();
            }
            if (!isUidMismatchError(cause2) && !"call".equals(name) && (!isGuardedMethod(name) || !(cause2 instanceof RuntimeException) || !messageContains(cause2, "uid", "permission"))) {
                throw cause2;
            }
            Slog.w(TAG, name + " gagal, memakai nilai default: " + cause2.getMessage());
            BBDiag.log(TAG, name + " ditelan -> default. penyebab: " + cause2);
            return getSafeDefaultValue(method);
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
    }

    @Override // top.niunaijun.blackbox.fake.service.context.providers.BContentProvider
    public IInterface wrapper(IInterface iInterface, String str) {
        this.mBase = iInterface;
        this.mAppPkg = str;
        injectHook();
        return (IInterface) getProxyInvocation();
    }
}
