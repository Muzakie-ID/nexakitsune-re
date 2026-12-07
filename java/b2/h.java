package b2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f651c;

    public h(i iVar, boolean z3, int i4) {
        this.f651c = iVar;
        this.f649a = z3;
        this.f650b = i4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        i iVar = this.f651c;
        iVar.f636b.setTranslationX(0.0f);
        iVar.a(0.0f, this.f650b, this.f649a);
    }
}
