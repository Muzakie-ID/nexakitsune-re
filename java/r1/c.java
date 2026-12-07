package r1;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import g2.f;
import g2.g;
import g2.l;
import g2.w;
import java.util.WeakHashMap;
import k0.g0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f4317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f4318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f4325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f4329m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4333q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RippleDrawable f4335s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4336t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4330n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4331o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4332p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4334r = true;

    public c(MaterialButton materialButton, l lVar) {
        this.f4317a = materialButton;
        this.f4318b = lVar;
    }

    public final w a() {
        RippleDrawable rippleDrawable = this.f4335s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f4335s.getNumberOfLayers() > 2 ? (w) this.f4335s.getDrawable(2) : (w) this.f4335s.getDrawable(1);
    }

    public final g b(boolean z3) {
        RippleDrawable rippleDrawable = this.f4335s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f4335s.getDrawable(0)).getDrawable()).getDrawable(!z3 ? 1 : 0);
    }

    public final void c(l lVar) {
        this.f4318b = lVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(lVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(lVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(lVar);
        }
    }

    public final void d(int i4, int i5) {
        WeakHashMap weakHashMap = w0.f3122a;
        MaterialButton materialButton = this.f4317a;
        int iF = g0.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iE = g0.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i6 = this.f4321e;
        int i7 = this.f4322f;
        this.f4322f = i5;
        this.f4321e = i4;
        if (!this.f4331o) {
            e();
        }
        g0.k(materialButton, iF, (paddingTop + i4) - i6, iE, (paddingBottom + i5) - i7);
    }

    public final void e() {
        g gVar = new g(this.f4318b);
        MaterialButton materialButton = this.f4317a;
        gVar.i(materialButton.getContext());
        e0.b.h(gVar, this.f4326j);
        PorterDuff.Mode mode = this.f4325i;
        if (mode != null) {
            e0.b.i(gVar, mode);
        }
        float f4 = this.f4324h;
        ColorStateList colorStateList = this.f4327k;
        gVar.f2039a.f2027k = f4;
        gVar.invalidateSelf();
        f fVar = gVar.f2039a;
        if (fVar.f2020d != colorStateList) {
            fVar.f2020d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f4318b);
        gVar2.setTint(0);
        float f5 = this.f4324h;
        int iX = this.f4330n ? e2.a.x(materialButton, R.attr.colorSurface) : 0;
        gVar2.f2039a.f2027k = f5;
        gVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iX);
        f fVar2 = gVar2.f2039a;
        if (fVar2.f2020d != colorStateListValueOf) {
            fVar2.f2020d = colorStateListValueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f4318b);
        this.f4329m = gVar3;
        e0.b.g(gVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(e2.b.a(this.f4328l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f4319c, this.f4321e, this.f4320d, this.f4322f), this.f4329m);
        this.f4335s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.j(this.f4336t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f4 = this.f4324h;
            ColorStateList colorStateList = this.f4327k;
            gVarB.f2039a.f2027k = f4;
            gVarB.invalidateSelf();
            f fVar = gVarB.f2039a;
            if (fVar.f2020d != colorStateList) {
                fVar.f2020d = colorStateList;
                gVarB.onStateChange(gVarB.getState());
            }
            if (gVarB2 != null) {
                float f5 = this.f4324h;
                int iX = this.f4330n ? e2.a.x(this.f4317a, R.attr.colorSurface) : 0;
                gVarB2.f2039a.f2027k = f5;
                gVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iX);
                f fVar2 = gVarB2.f2039a;
                if (fVar2.f2020d != colorStateListValueOf) {
                    fVar2.f2020d = colorStateListValueOf;
                    gVarB2.onStateChange(gVarB2.getState());
                }
            }
        }
    }
}
