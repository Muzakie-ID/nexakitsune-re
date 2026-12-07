package k0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3066d;

    public /* synthetic */ h1(Object obj, Object obj2, Object obj3, int i4) {
        this.f3063a = i4;
        this.f3066d = obj;
        this.f3065c = obj2;
        this.f3064b = obj3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f3063a) {
            case 0:
                ((k1) this.f3065c).b((View) this.f3064b);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f3063a;
        Object obj = this.f3065c;
        switch (i4) {
            case 0:
                ((k1) obj).a();
                break;
            default:
                ((u1) obj).f3110a.d(1.0f);
                q1.e((View) this.f3064b);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f3063a) {
            case 0:
                ((k1) this.f3065c).c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
