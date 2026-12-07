package f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1628e;

    public /* synthetic */ f(k kVar, Object obj, View view, ViewPropertyAnimator viewPropertyAnimator, int i4) {
        this.f1624a = i4;
        this.f1628e = kVar;
        this.f1625b = obj;
        this.f1626c = view;
        this.f1627d = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f1624a) {
            case 1:
                this.f1626c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f1624a;
        Object obj = this.f1628e;
        View view = this.f1626c;
        Object obj2 = this.f1627d;
        Object obj3 = this.f1625b;
        switch (i4) {
            case 0:
                ((ViewPropertyAnimator) obj2).setListener(null);
                view.setAlpha(1.0f);
                k kVar = (k) obj;
                l1 l1Var = (l1) obj3;
                kVar.c(l1Var);
                kVar.f1695q.remove(l1Var);
                kVar.i();
                break;
            case 1:
                ((ViewPropertyAnimator) obj2).setListener(null);
                k kVar2 = (k) obj;
                l1 l1Var2 = (l1) obj3;
                kVar2.c(l1Var2);
                kVar2.f1693o.remove(l1Var2);
                kVar2.i();
                break;
            default:
                ((ViewGroup) obj3).endViewTransition(view);
                animator.removeListener(this);
                z0.r rVar = (z0.r) obj2;
                View view2 = rVar.E;
                if (view2 != null && rVar.f5250y) {
                    view2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i4 = this.f1624a;
        Object obj = this.f1628e;
        switch (i4) {
            case 0:
                ((k) obj).getClass();
                break;
            case 1:
                ((k) obj).getClass();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public f(k kVar, l1 l1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1624a = 0;
        this.f1628e = kVar;
        this.f1625b = l1Var;
        this.f1627d = viewPropertyAnimator;
        this.f1626c = view;
    }
}
