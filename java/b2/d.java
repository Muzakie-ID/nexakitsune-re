package b2;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class d implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f643b;

    public d(e eVar, b bVar) {
        this.f643b = eVar;
        this.f642a = bVar;
    }

    public final void onBackCancelled() {
        if (this.f643b.f641a != null) {
            this.f642a.d();
        }
    }

    public final void onBackInvoked() {
        this.f642a.b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f643b.f641a != null) {
            this.f642a.c(new a.b(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f643b.f641a != null) {
            this.f642a.a(new a.b(backEvent));
        }
    }
}
