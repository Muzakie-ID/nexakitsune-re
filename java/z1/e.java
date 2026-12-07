package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.lifecycle.x;
import k.a0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5323b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f5324c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f5325d;

    public e(l lVar) {
        this.f5325d = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f5322a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        l lVar = this.f5325d;
        lVar.f5367r = 0;
        lVar.f5361l = null;
        if (this.f5322a) {
            return;
        }
        boolean z3 = this.f5323b;
        lVar.f5368s.a(z3 ? 8 : 4, z3);
        a0 a0Var = this.f5324c;
        if (a0Var == null) {
            return;
        }
        x.q(a0Var.f2619b);
        throw null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        l lVar = this.f5325d;
        lVar.f5368s.a(0, this.f5323b);
        lVar.f5367r = 1;
        lVar.f5361l = animator;
        this.f5322a = false;
    }
}
