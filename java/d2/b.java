package d2;

import android.graphics.Typeface;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f1283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f1284g;

    public b(d dVar, j jVar) {
        this.f1284g = dVar;
        this.f1283f = jVar;
    }

    @Override // g2.j
    public final void k0(int i4) {
        this.f1284g.f1301m = true;
        this.f1283f.k0(i4);
    }

    @Override // g2.j
    public final void l0(Typeface typeface) {
        d dVar = this.f1284g;
        dVar.f1302n = Typeface.create(typeface, dVar.f1291c);
        dVar.f1301m = true;
        this.f1283f.m0(dVar.f1302n, false);
    }
}
