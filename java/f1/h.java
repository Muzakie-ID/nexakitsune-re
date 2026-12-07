package f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f1649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f1650e;

    public /* synthetic */ h(k kVar, i iVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i4) {
        this.f1646a = i4;
        this.f1650e = kVar;
        this.f1647b = iVar;
        this.f1648c = viewPropertyAnimator;
        this.f1649d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f1646a;
        k kVar = this.f1650e;
        i iVar = this.f1647b;
        View view = this.f1649d;
        ViewPropertyAnimator viewPropertyAnimator = this.f1648c;
        switch (i4) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                kVar.c(iVar.f1667a);
                kVar.f1696r.remove(iVar.f1667a);
                kVar.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                kVar.c(iVar.f1668b);
                kVar.f1696r.remove(iVar.f1668b);
                kVar.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i4 = this.f1646a;
        k kVar = this.f1650e;
        i iVar = this.f1647b;
        switch (i4) {
            case 0:
                l1 l1Var = iVar.f1667a;
                kVar.getClass();
                break;
            default:
                l1 l1Var2 = iVar.f1668b;
                kVar.getClass();
                break;
        }
    }
}
