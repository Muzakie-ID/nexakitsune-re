package z0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f5296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f5297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5300g;

    public z(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f5300g = true;
        this.f5296c = viewGroup;
        this.f5297d = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j4, Transformation transformation) {
        this.f5300g = true;
        if (this.f5298e) {
            return !this.f5299f;
        }
        if (!super.getTransformation(j4, transformation)) {
            this.f5298e = true;
            k0.w.a(this.f5296c, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = this.f5298e;
        ViewGroup viewGroup = this.f5296c;
        if (z3 || !this.f5300g) {
            viewGroup.endViewTransition(this.f5297d);
            this.f5299f = true;
        } else {
            this.f5300g = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j4, Transformation transformation, float f4) {
        this.f5300g = true;
        if (this.f5298e) {
            return !this.f5299f;
        }
        if (!super.getTransformation(j4, transformation, f4)) {
            this.f5298e = true;
            k0.w.a(this.f5296c, this);
        }
        return true;
    }
}
