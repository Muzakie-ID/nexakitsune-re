package d2;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f1285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextPaint f1286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f1287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f1288i;

    public c(d dVar, Context context, TextPaint textPaint, j jVar) {
        this.f1288i = dVar;
        this.f1285f = context;
        this.f1286g = textPaint;
        this.f1287h = jVar;
    }

    @Override // g2.j
    public final void k0(int i4) {
        this.f1287h.k0(i4);
    }

    @Override // g2.j
    public final void m0(Typeface typeface, boolean z3) {
        this.f1288i.g(this.f1285f, this.f1286g, typeface);
        this.f1287h.m0(typeface, z3);
    }
}
