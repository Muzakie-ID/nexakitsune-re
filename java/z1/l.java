package z1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g2.w;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g2.l f5350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g2.g f5351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f5352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f5353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f5354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5355f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5359j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f5361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n1.c f5362m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n1.c f5363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f5364o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5366q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FloatingActionButton f5368s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f5369t;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public y.f f5374y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a1.a f5349z = n1.a.f3545c;
    public static final int A = R.attr.motionDurationLong2;
    public static final int B = R.attr.motionEasingEmphasizedInterpolator;
    public static final int C = R.attr.motionDurationMedium1;
    public static final int D = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] E = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] F = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] G = {android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] H = {android.R.attr.state_hovered, android.R.attr.state_enabled};
    public static final int[] I = {android.R.attr.state_enabled};
    public static final int[] J = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5356g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f5365p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5367r = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f5370u = new Rect();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f5371v = new RectF();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f5372w = new RectF();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Matrix f5373x = new Matrix();

    public l(FloatingActionButton floatingActionButton, c cVar) {
        int i4 = 1;
        this.f5368s = floatingActionButton;
        this.f5369t = cVar;
        i.h hVar = new i.h(6);
        n nVar = (n) this;
        hVar.f(E, d(new j(nVar, 2)));
        hVar.f(F, d(new j(nVar, i4)));
        hVar.f(G, d(new j(nVar, i4)));
        hVar.f(H, d(new j(nVar, i4)));
        hVar.f(I, d(new j(nVar, 3)));
        hVar.f(J, d(new j(nVar, 0)));
        this.f5364o = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(j jVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f5349z);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(jVar);
        valueAnimator.addUpdateListener(jVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f4, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f5368s.getDrawable();
        if (drawable == null || this.f5366q == 0) {
            return;
        }
        RectF rectF = this.f5371v;
        RectF rectF2 = this.f5372w;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i4 = this.f5366q;
        rectF2.set(0.0f, 0.0f, i4, i4);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i5 = this.f5366q;
        matrix.postScale(f4, f4, i5 / 2.0f, i5 / 2.0f);
    }

    public final AnimatorSet b(n1.c cVar, float f4, float f5, float f6) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f4};
        FloatingActionButton floatingActionButton = this.f5368s;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        cVar.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f5);
        cVar.d("scale").a(objectAnimatorOfFloat2);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 == 26) {
            i iVar = new i();
            iVar.f5342a = new FloatEvaluator();
            objectAnimatorOfFloat2.setEvaluator(iVar);
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f5);
        cVar.d("scale").a(objectAnimatorOfFloat3);
        if (i4 == 26) {
            i iVar2 = new i();
            iVar2.f5342a = new FloatEvaluator();
            objectAnimatorOfFloat3.setEvaluator(iVar2);
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.f5373x;
        a(f6, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new j1.b(), new g(this), new Matrix(matrix));
        cVar.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        g2.j.t0(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f4, float f5, float f6, int i4, int i5) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f5368s;
        valueAnimatorOfFloat.addUpdateListener(new h(this, floatingActionButton.getAlpha(), f4, floatingActionButton.getScaleX(), f5, floatingActionButton.getScaleY(), this.f5365p, f6, new Matrix(this.f5373x)));
        arrayList.add(valueAnimatorOfFloat);
        g2.j.t0(animatorSet, arrayList);
        animatorSet.setDuration(g2.j.A0(floatingActionButton.getContext(), i4, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(g2.j.B0(floatingActionButton.getContext(), i5, n1.a.f3544b));
        return animatorSet;
    }

    public abstract float e();

    public void f(Rect rect) {
        int iMax = this.f5355f ? Math.max((this.f5360k - this.f5368s.getSizeDimension()) / 2, 0) : 0;
        float fE = this.f5356g ? e() + this.f5359j : 0.0f;
        int iMax2 = Math.max(iMax, (int) Math.ceil(fE));
        int iMax3 = Math.max(iMax, (int) Math.ceil(fE * 1.5f));
        rect.set(iMax2, iMax3, iMax2, iMax3);
    }

    public abstract void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i4);

    public abstract void h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f4, float f5, float f6);

    public final void l() {
    }

    public void m(ColorStateList colorStateList) {
        Drawable drawable = this.f5352c;
        if (drawable != null) {
            e0.b.h(drawable, e2.b.a(colorStateList));
        }
    }

    public final void n(g2.l lVar) {
        this.f5350a = lVar;
        g2.g gVar = this.f5351b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(lVar);
        }
        Object obj = this.f5352c;
        if (obj instanceof w) {
            ((w) obj).setShapeAppearanceModel(lVar);
        }
        a aVar = this.f5353d;
        if (aVar != null) {
            aVar.f5315o = lVar;
            aVar.invalidateSelf();
        }
    }

    public abstract boolean o();

    public abstract void p();

    public final void q() {
        Rect rect = this.f5370u;
        f(rect);
        d3.g.c(this.f5354e, "Didn't initialize content background");
        boolean zO = o();
        c cVar = this.f5369t;
        if (zO) {
            super/*android.widget.ImageButton*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f5354e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f5354e;
            if (layerDrawable != null) {
                super/*android.widget.ImageButton*/.setBackgroundDrawable(layerDrawable);
            } else {
                cVar.getClass();
            }
        }
        int i4 = rect.left;
        int i5 = rect.top;
        int i6 = rect.right;
        int i7 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) cVar.f5321b;
        floatingActionButton.f943l.set(i4, i5, i6, i7);
        int i8 = floatingActionButton.f940i;
        floatingActionButton.setPadding(i4 + i8, i5 + i8, i6 + i8, i7 + i8);
    }
}
