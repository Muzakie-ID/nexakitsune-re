package i0;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f2265a;

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                f2265a = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e4) {
                throw new IllegalStateException(e4);
            }
        }
    }

    public static String a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return e.c(e.a(e.b(locale)));
        }
        try {
            return d.a((Locale) f2265a.invoke(null, locale));
        } catch (IllegalAccessException e4) {
            Log.w("ICUCompat", e4);
            return d.a(locale);
        } catch (InvocationTargetException e5) {
            Log.w("ICUCompat", e5);
            return d.a(locale);
        }
    }
}
