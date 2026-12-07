package j1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends AnimatorListenerAdapter implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f2519c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2522f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2520d = true;

    public g0(View view, int i4) {
        this.f2517a = view;
        this.f2518b = i4;
        this.f2519c = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // j1.q
    public final void a() {
    }

    @Override // j1.q
    public final void b(r rVar) {
        if (!this.f2522f) {
            z.f2588a.c(this.f2517a, this.f2518b);
            ViewGroup viewGroup = this.f2519c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        rVar.v(this);
    }

    @Override // j1.q
    public final void c() {
        f(false);
    }

    @Override // j1.q
    public final void d() {
        f(true);
    }

    @Override // j1.q
    public final void e() {
    }

    public final void f(boolean z3) {
        ViewGroup viewGroup;
        if (!this.f2520d || this.f2521e == z3 || (viewGroup = this.f2519c) == null) {
            return;
        }
        this.f2521e = z3;
        e2.a.k0(viewGroup, z3);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2522f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f2522f) {
            z.f2588a.c(this.f2517a, this.f2518b);
            ViewGroup viewGroup = this.f2519c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f2522f) {
            return;
        }
        z.f2588a.c(this.f2517a, this.f2518b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f2522f) {
            return;
        }
        z.f2588a.c(this.f2517a, 0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
