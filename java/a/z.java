package a;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f78a = new z();

    public final OnBackInvokedCallback a(c3.l lVar, c3.l lVar2, c3.a aVar, c3.a aVar2) {
        g2.j.q(lVar, "onBackStarted");
        g2.j.q(lVar2, "onBackProgressed");
        g2.j.q(aVar, "onBackInvoked");
        g2.j.q(aVar2, "onBackCancelled");
        return new y(lVar, lVar2, aVar, aVar2);
    }
}
