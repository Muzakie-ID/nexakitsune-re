package d2;

import android.graphics.Typeface;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f1280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z1.c f1281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1282h;

    public a(z1.c cVar, Typeface typeface) {
        this.f1280f = typeface;
        this.f1281g = cVar;
    }

    @Override // g2.j
    public final void k0(int i4) {
        if (this.f1282h) {
            return;
        }
        a2.b bVar = (a2.b) this.f1281g.f5321b;
        if (bVar.j(this.f1280f)) {
            bVar.h(false);
        }
    }

    @Override // g2.j
    public final void m0(Typeface typeface, boolean z3) {
        if (this.f1282h) {
            return;
        }
        a2.b bVar = (a2.b) this.f1281g.f5321b;
        if (bVar.j(typeface)) {
            bVar.h(false);
        }
    }
}
