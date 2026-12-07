package z0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f5076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f5077e;

    public c(ViewGroup viewGroup, View view, boolean z3, d1 d1Var, f fVar) {
        this.f5073a = viewGroup;
        this.f5074b = view;
        this.f5075c = z3;
        this.f5076d = d1Var;
        this.f5077e = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f5073a;
        View view = this.f5074b;
        viewGroup.endViewTransition(view);
        if (this.f5075c) {
            androidx.lifecycle.x.a(this.f5076d.f5090a, view);
        }
        this.f5077e.b();
    }
}
