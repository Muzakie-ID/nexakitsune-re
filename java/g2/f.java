package g2;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f2017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x1.a f2018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f2019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f2020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ColorStateList f2021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f2022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f2023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f2024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2025i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f2027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2028l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2029m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2030n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f2031o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2032p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2033q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2034r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2035s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f2036t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Paint.Style f2037u;

    public f(l lVar) {
        this.f2019c = null;
        this.f2020d = null;
        this.f2021e = null;
        this.f2022f = null;
        this.f2023g = PorterDuff.Mode.SRC_IN;
        this.f2024h = null;
        this.f2025i = 1.0f;
        this.f2026j = 1.0f;
        this.f2028l = 255;
        this.f2029m = 0.0f;
        this.f2030n = 0.0f;
        this.f2031o = 0.0f;
        this.f2032p = 0;
        this.f2033q = 0;
        this.f2034r = 0;
        this.f2035s = 0;
        this.f2036t = false;
        this.f2037u = Paint.Style.FILL_AND_STROKE;
        this.f2017a = lVar;
        this.f2018b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f2043e = true;
        return gVar;
    }

    public f(f fVar) {
        this.f2019c = null;
        this.f2020d = null;
        this.f2021e = null;
        this.f2022f = null;
        this.f2023g = PorterDuff.Mode.SRC_IN;
        this.f2024h = null;
        this.f2025i = 1.0f;
        this.f2026j = 1.0f;
        this.f2028l = 255;
        this.f2029m = 0.0f;
        this.f2030n = 0.0f;
        this.f2031o = 0.0f;
        this.f2032p = 0;
        this.f2033q = 0;
        this.f2034r = 0;
        this.f2035s = 0;
        this.f2036t = false;
        this.f2037u = Paint.Style.FILL_AND_STROKE;
        this.f2017a = fVar.f2017a;
        this.f2018b = fVar.f2018b;
        this.f2027k = fVar.f2027k;
        this.f2019c = fVar.f2019c;
        this.f2020d = fVar.f2020d;
        this.f2023g = fVar.f2023g;
        this.f2022f = fVar.f2022f;
        this.f2028l = fVar.f2028l;
        this.f2025i = fVar.f2025i;
        this.f2034r = fVar.f2034r;
        this.f2032p = fVar.f2032p;
        this.f2036t = fVar.f2036t;
        this.f2026j = fVar.f2026j;
        this.f2029m = fVar.f2029m;
        this.f2030n = fVar.f2030n;
        this.f2031o = fVar.f2031o;
        this.f2033q = fVar.f2033q;
        this.f2035s = fVar.f2035s;
        this.f2021e = fVar.f2021e;
        this.f2037u = fVar.f2037u;
        if (fVar.f2024h != null) {
            this.f2024h = new Rect(fVar.f2024h);
        }
    }
}
