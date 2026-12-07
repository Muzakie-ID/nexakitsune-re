package z0;

import android.animation.Animator;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Animation f5289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Animator f5290b;

    public y(Animation animation) {
        this.f5289a = animation;
        this.f5290b = null;
    }

    public y(Animator animator) {
        this.f5289a = null;
        this.f5290b = animator;
    }
}
