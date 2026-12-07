package f1;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l1 f1854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ValueAnimator f1856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1860k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1861l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1863n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l1 f1864o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ y f1865p;

    public v(y yVar, l1 l1Var, int i4, float f4, float f5, float f6, float f7, int i5, l1 l1Var2) {
        this.f1865p = yVar;
        this.f1863n = i5;
        this.f1864o = l1Var2;
        this.f1855f = i4;
        this.f1854e = l1Var;
        this.f1850a = f4;
        this.f1851b = f5;
        this.f1852c = f6;
        this.f1853d = f7;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1856g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new o(1, this));
        valueAnimatorOfFloat.setTarget(l1Var.f1711a);
        valueAnimatorOfFloat.addListener(this);
        this.f1862m = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.f1861l) {
            this.f1854e.q(true);
        }
        this.f1861l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f1862m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.f1860k) {
            return;
        }
        int i4 = this.f1863n;
        l1 l1Var = this.f1864o;
        y yVar = this.f1865p;
        if (i4 <= 0) {
            yVar.f1896m.a(yVar.f1901r, l1Var);
        } else {
            yVar.f1884a.add(l1Var.f1711a);
            this.f1857h = true;
            if (i4 > 0) {
                yVar.f1901r.post(new a.h(i4, 5, yVar, this));
            }
        }
        View view = yVar.f1906w;
        View view2 = l1Var.f1711a;
        if (view == view2) {
            yVar.o(view2);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final /* bridge */ /* synthetic */ void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final /* bridge */ /* synthetic */ void onAnimationStart(Animator animator) {
    }
}
