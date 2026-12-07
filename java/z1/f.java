package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.lifecycle.x;
import k.a0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5326a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f5327b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f5328c;

    public f(l lVar) {
        this.f5328c = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        l lVar = this.f5328c;
        lVar.f5367r = 0;
        lVar.f5361l = null;
        a0 a0Var = this.f5327b;
        if (a0Var == null) {
            return;
        }
        x.q(a0Var.f2619b);
        throw null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        l lVar = this.f5328c;
        lVar.f5368s.a(0, this.f5326a);
        lVar.f5367r = 2;
        lVar.f5361l = animator;
    }
}
