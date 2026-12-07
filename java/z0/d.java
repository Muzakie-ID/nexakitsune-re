package z0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5083a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5087e;

    public d(ViewGroup viewGroup, r rVar, c0 c0Var, g0.d dVar) {
        this.f5084b = viewGroup;
        this.f5085c = rVar;
        this.f5086d = c0Var;
        this.f5087e = dVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i4 = this.f5083a;
        ViewGroup viewGroup = this.f5084b;
        switch (i4) {
            case 0:
                viewGroup.post(new w(1, this));
                break;
            default:
                viewGroup.post(new w(0, this));
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public d(View view, ViewGroup viewGroup, f fVar, h hVar) {
        this.f5087e = hVar;
        this.f5084b = viewGroup;
        this.f5085c = view;
        this.f5086d = fVar;
    }
}
