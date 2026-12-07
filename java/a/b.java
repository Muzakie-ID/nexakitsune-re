package a;

import android.window.BackEvent;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8d;

    public b(BackEvent backEvent) {
        g2.j.q(backEvent, "backEvent");
        a aVar = a.f0a;
        float fD = aVar.d(backEvent);
        float fE = aVar.e(backEvent);
        float fB = aVar.b(backEvent);
        int iC = aVar.c(backEvent);
        this.f5a = fD;
        this.f6b = fE;
        this.f7c = fB;
        this.f8d = iC;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f5a + ", touchY=" + this.f6b + ", progress=" + this.f7c + ", swipeEdge=" + this.f8d + '}';
    }
}
