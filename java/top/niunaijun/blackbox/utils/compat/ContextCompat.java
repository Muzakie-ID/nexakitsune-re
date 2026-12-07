package top.niunaijun.blackbox.utils.compat;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.x;
import black.android.app.BRContextImpl;
import black.android.app.BRContextImplKitkat;
import black.android.content.AttributionSourceStateContext;
import black.android.content.BRAttributionSource;
import black.android.content.BRAttributionSourceState;
import black.android.content.BRContentResolver;
import java.lang.reflect.Field;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ContextCompat {
    private static final String ATTRIBUTION_SOURCE_CLASS = "android.content.AttributionSource";
    public static final String TAG = "ContextCompat";
    private static volatile Object sHostAttributionSource;

    public static void fix(Context context) {
        try {
            if (context == null) {
                Slog.w(TAG, "Context is null, skipping ContextCompat.fix");
                return;
            }
            int i4 = 0;
            while (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
                i4++;
                if (i4 >= 10) {
                    return;
                }
            }
            if (context == null) {
                Slog.w(TAG, "Base context is null after unwrapping, skipping ContextCompat.fix");
                return;
            }
            BRContextImpl.get(context)._set_mPackageManager(null);
            try {
                context.getPackageManager();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            BRContextImpl.get(context)._set_mBasePackageName(BlackBoxCore.getHostPkg());
            BRContextImplKitkat.get(context)._set_mOpPackageName(BlackBoxCore.getHostPkg());
            try {
                BRContentResolver.get(context.getContentResolver())._set_mPackageName(BlackBoxCore.getHostPkg());
            } catch (Exception e4) {
                Slog.w(TAG, "Failed to fix content resolver: " + e4.getMessage());
            }
            if (BuildCompat.isS()) {
                fixContextAttributionSource(context);
            }
        } catch (Exception e5) {
            Slog.e(TAG, "Error in ContextCompat.fix: " + e5.getMessage());
            e5.printStackTrace();
        }
    }

    public static void fixAttributionSourceState(Object obj, int i4) {
        if (obj == null || BRAttributionSource.get(obj)._check_mAttributionSourceState() == null) {
            return;
        }
        AttributionSourceStateContext attributionSourceStateContext = BRAttributionSourceState.get(BRAttributionSource.get(obj).mAttributionSourceState());
        attributionSourceStateContext._set_packageName(BlackBoxCore.getHostPkg());
        attributionSourceStateContext._set_uid(Integer.valueOf(i4));
        fixAttributionSourceState(BRAttributionSource.get(obj).getNext(), i4);
    }

    private static void fixContextAttributionSource(Context context) {
        Object hostAttributionSource = getHostAttributionSource();
        boolean contextAttributionSource = hostAttributionSource != null ? setContextAttributionSource(context, hostAttributionSource) : false;
        if (!contextAttributionSource) {
            try {
                fixAttributionSourceState(BRContextImpl.get(context).getAttributionSource(), BlackBoxCore.getHostUid());
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Failed to fix attribution source state: "), TAG);
            }
        }
        BBDiag.log(TAG, "fix ctx=" + context.getClass().getName() + " swapped=" + contextAttributionSource);
    }

    public static Object getHostAttributionSource() {
        Object obj = sHostAttributionSource;
        if (obj != null) {
            return obj;
        }
        if (!BuildCompat.isS()) {
            return null;
        }
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null) {
                return null;
            }
            Object objInvoke = Context.class.getMethod("getAttributionSource", new Class[0]).invoke(context, new Object[0]);
            sHostAttributionSource = objInvoke;
            BBDiag.log(TAG, "host AttributionSource = " + objInvoke);
            return objInvoke;
        } catch (Throwable th) {
            Slog.w(TAG, "Failed to get host AttributionSource: " + th.getMessage());
            BBDiag.log(TAG, "getHostAttributionSource gagal: " + th);
            return null;
        }
    }

    public static boolean isAttributionSource(Object obj) {
        return obj != null && ATTRIBUTION_SOURCE_CLASS.equals(obj.getClass().getName());
    }

    public static boolean replaceAttributionSourceInArgs(Object[] objArr) {
        Object hostAttributionSource;
        if (objArr == null || (hostAttributionSource = getHostAttributionSource()) == null) {
            return false;
        }
        boolean z3 = false;
        for (int i4 = 0; i4 < objArr.length; i4++) {
            if (isAttributionSource(objArr[i4]) && objArr[i4] != hostAttributionSource) {
                objArr[i4] = hostAttributionSource;
                z3 = true;
            }
        }
        return z3;
    }

    private static boolean setContextAttributionSource(Context context, Object obj) {
        for (Class<?> superclass = context.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField("mAttributionSource");
                declaredField.setAccessible(true);
                declaredField.set(context, obj);
                return true;
            } catch (NoSuchFieldException unused) {
            } catch (Throwable th) {
                Slog.w(TAG, "Failed to set mAttributionSource: " + th.getMessage());
                return false;
            }
        }
        return false;
    }
}
