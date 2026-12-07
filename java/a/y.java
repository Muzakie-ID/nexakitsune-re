package a;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class y implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3.l f74a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3.l f75b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c3.a f76c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3.a f77d;

    public y(c3.l lVar, c3.l lVar2, c3.a aVar, c3.a aVar2) {
        this.f74a = lVar;
        this.f75b = lVar2;
        this.f76c = aVar;
        this.f77d = aVar2;
    }

    public final void onBackCancelled() {
        this.f77d.a();
    }

    public final void onBackInvoked() {
        this.f76c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        g2.j.q(backEvent, "backEvent");
        this.f75b.c(new b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        g2.j.q(backEvent, "backEvent");
        this.f74a.c(new b(backEvent));
    }
}
