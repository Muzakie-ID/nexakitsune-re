package f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f1637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f1642f;

    public g(k kVar, l1 l1Var, int i4, View view, int i5, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1642f = kVar;
        this.f1637a = l1Var;
        this.f1638b = i4;
        this.f1639c = view;
        this.f1640d = i5;
        this.f1641e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i4 = this.f1638b;
        View view = this.f1639c;
        if (i4 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f1640d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1641e.setListener(null);
        k kVar = this.f1642f;
        l1 l1Var = this.f1637a;
        kVar.c(l1Var);
        kVar.f1694p.remove(l1Var);
        kVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f1642f.getClass();
    }
}
