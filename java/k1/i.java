package k1;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class i extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0.d f3167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c0.d f3169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint.Cap f3175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint.Join f3176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3177o;

    @Override // k1.k
    public final boolean a() {
        return this.f3169g.b() || this.f3167e.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // k1.k
    public final boolean b(int[] iArr) {
        boolean z3;
        c0.d dVar = this.f3169g;
        boolean z4 = false;
        if (dVar.b()) {
            ColorStateList colorStateList = dVar.f717b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != dVar.f718c) {
                dVar.f718c = colorForState;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        c0.d dVar2 = this.f3167e;
        if (dVar2.b()) {
            ColorStateList colorStateList2 = dVar2.f717b;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != dVar2.f718c) {
                dVar2.f718c = colorForState2;
                z4 = true;
            }
        }
        return z3 | z4;
    }

    public float getFillAlpha() {
        return this.f3171i;
    }

    public int getFillColor() {
        return this.f3169g.f718c;
    }

    public float getStrokeAlpha() {
        return this.f3170h;
    }

    public int getStrokeColor() {
        return this.f3167e.f718c;
    }

    public float getStrokeWidth() {
        return this.f3168f;
    }

    public float getTrimPathEnd() {
        return this.f3173k;
    }

    public float getTrimPathOffset() {
        return this.f3174l;
    }

    public float getTrimPathStart() {
        return this.f3172j;
    }

    public void setFillAlpha(float f4) {
        this.f3171i = f4;
    }

    public void setFillColor(int i4) {
        this.f3169g.f718c = i4;
    }

    public void setStrokeAlpha(float f4) {
        this.f3170h = f4;
    }

    public void setStrokeColor(int i4) {
        this.f3167e.f718c = i4;
    }

    public void setStrokeWidth(float f4) {
        this.f3168f = f4;
    }

    public void setTrimPathEnd(float f4) {
        this.f3173k = f4;
    }

    public void setTrimPathOffset(float f4) {
        this.f3174l = f4;
    }

    public void setTrimPathStart(float f4) {
        this.f3172j = f4;
    }
}
