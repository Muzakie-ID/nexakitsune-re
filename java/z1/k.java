package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f5348d;

    public k(n nVar) {
        this.f5348d = nVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f4 = (int) this.f5347c;
        g2.g gVar = this.f5348d.f5351b;
        if (gVar != null) {
            gVar.j(f4);
        }
        this.f5345a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f4;
        float f5;
        boolean z3 = this.f5345a;
        l lVar = this.f5348d;
        if (!z3) {
            g2.g gVar = lVar.f5351b;
            float f6 = 0.0f;
            this.f5346b = gVar == null ? 0.0f : gVar.f2039a.f2030n;
            j jVar = (j) this;
            int i4 = jVar.f5343e;
            l lVar2 = jVar.f5344f;
            switch (i4) {
                case 0:
                    break;
                case 1:
                    f4 = lVar2.f5357h;
                    f5 = lVar2.f5358i;
                    f6 = f4 + f5;
                    break;
                case 2:
                    f4 = lVar2.f5357h;
                    f5 = lVar2.f5359j;
                    f6 = f4 + f5;
                    break;
                default:
                    f6 = lVar2.f5357h;
                    break;
            }
            this.f5347c = f6;
            this.f5345a = true;
        }
        float f7 = this.f5346b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f5347c - f7)) + f7);
        g2.g gVar2 = lVar.f5351b;
        if (gVar2 != null) {
            gVar2.j(animatedFraction);
        }
    }
}
