package z0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class x extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f5286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f5287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0.d f5288e;

    public x(ViewGroup viewGroup, View view, r rVar, c0 c0Var, g0.d dVar) {
        this.f5284a = viewGroup;
        this.f5285b = view;
        this.f5286c = rVar;
        this.f5287d = c0Var;
        this.f5288e = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f5284a;
        View view = this.f5285b;
        viewGroup.endViewTransition(view);
        r rVar = this.f5286c;
        q qVar = rVar.H;
        Animator animator2 = qVar == null ? null : qVar.f5204b;
        rVar.e().f5204b = null;
        if (animator2 == null || viewGroup.indexOfChild(view) >= 0) {
            return;
        }
        this.f5287d.c(rVar, this.f5288e);
    }
}
