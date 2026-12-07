package k0;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k.a0 f3086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f3087e;

    public o1(View view, u1 u1Var, k.a0 a0Var, ValueAnimator valueAnimator) {
        this.f3085c = view;
        this.f3086d = a0Var;
        this.f3087e = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q1.h(this.f3085c, this.f3086d);
        this.f3087e.start();
    }
}
