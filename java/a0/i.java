package a0;

import android.app.Activity;
import android.app.ActivityThread;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f88b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f89c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f90d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f91e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f92f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f93g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f87a = ActivityThread.class;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Method method = null;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused) {
            declaredField = null;
        }
        f88b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField2 = null;
        }
        f89c = declaredField2;
        Class cls = f87a;
        if (cls == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused3) {
                declaredMethod = null;
            }
        }
        f90d = declaredMethod;
        Class cls2 = f87a;
        if (cls2 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod2 = null;
            }
        }
        f91e = declaredMethod2;
        Class cls3 = f87a;
        int i4 = Build.VERSION.SDK_INT;
        if ((i4 == 26 || i4 == 27) && cls3 != null) {
            try {
                Class<?> cls4 = Boolean.TYPE;
                Method declaredMethod3 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls4, Configuration.class, Configuration.class, cls4, cls4);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused5) {
            }
        }
        f92f = method;
    }
}
