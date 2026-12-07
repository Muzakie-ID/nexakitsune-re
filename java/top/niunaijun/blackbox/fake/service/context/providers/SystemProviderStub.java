package top.niunaijun.blackbox.fake.service.context.providers;

import android.database.Cursor;
import android.os.IInterface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.compat.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public class SystemProviderStub extends ClassInvocationStub implements BContentProvider {
    private static final String TAG = "SystemProviderStub";
    private static int sQueryLogCount;
    private IInterface mBase;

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

    private boolean isSystemProviderAuthority(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("settings") || str.equals("media") || str.equals("downloads") || str.equals("contacts") || str.equals("call_log") || str.equals("telephony") || str.equals("calendar") || str.equals("browser") || str.equals("user_dictionary") || str.equals("applications") || str.startsWith("com.android.") || str.startsWith("android.");
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return this.mBase;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        int i4;
        String name;
        String name2 = method.getName();
        if ("asBinder".equals(name2)) {
            return invokeBase(method, objArr);
        }
        String strValueOf = null;
        if (objArr != null) {
            for (int i5 = 0; i5 < objArr.length; i5++) {
                if (ContextCompat.isAttributionSource(objArr[i5])) {
                    strValueOf = String.valueOf(objArr[i5]);
                    break;
                }
            }
            ContextCompat.replaceAttributionSourceInArgs(objArr);
            if (objArr.length > 0) {
                Object obj2 = objArr[0];
                if ((obj2 instanceof String) && !isSystemProviderAuthority((String) obj2)) {
                    objArr[0] = BlackBoxCore.getHostPkg();
                }
            }
        }
        try {
            Object objInvoke = method.invoke(this.mBase, objArr);
            if ("query".equals(name2) && (i4 = sQueryLogCount) < 40) {
                sQueryLogCount = i4 + 1;
                if (objInvoke == null) {
                    name = "null";
                } else if (objInvoke instanceof Cursor) {
                    try {
                        name = "cursor count=" + ((Cursor) objInvoke).getCount();
                    } catch (Throwable th) {
                        name = "cursor (getCount gagal: " + th + ")";
                    }
                } else {
                    name = objInvoke.getClass().getName();
                }
                BBDiag.log(TAG, "query attribution(sebelum diganti)=" + strValueOf + " -> " + name);
            }
            return objInvoke;
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            InvocationTargetException cause2 = e4;
            if (cause != null) {
                cause2 = e4.getCause();
            }
            BBDiag.log(TAG, name2 + " melempar " + cause2);
            throw cause2;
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
        injectHook();
        return (IInterface) getProxyInvocation();
    }
}
