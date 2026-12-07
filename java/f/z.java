package f;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, g0 g0Var) {
        Objects.requireNonNull(g0Var);
        a.w wVar = new a.w(1, g0Var);
        a.p.f(obj).registerOnBackInvokedCallback(1000000, wVar);
        return wVar;
    }

    public static void c(Object obj, Object obj2) {
        a.p.f(obj).unregisterOnBackInvokedCallback(a.p.b(obj2));
    }
}
