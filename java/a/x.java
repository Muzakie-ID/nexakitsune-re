package a;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f73a = new x();

    public final OnBackInvokedCallback a(c3.a aVar) {
        g2.j.q(aVar, "onBackInvoked");
        return new w(0, aVar);
    }

    public final void b(Object obj, int i4, Object obj2) {
        g2.j.q(obj, "dispatcher");
        g2.j.q(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i4, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        g2.j.q(obj, "dispatcher");
        g2.j.q(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
