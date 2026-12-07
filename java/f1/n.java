package f1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1733a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1734b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1735c;

    public n(View view) {
        this.f1735c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f1733a) {
            case 0:
                this.f1734b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i4 = this.f1733a;
        Object obj = this.f1735c;
        switch (i4) {
            case 0:
                if (!this.f1734b) {
                    p pVar = (p) obj;
                    if (((Float) pVar.f1767z.getAnimatedValue()).floatValue() != 0.0f) {
                        pVar.A = 2;
                        pVar.f1760s.invalidate();
                    } else {
                        pVar.A = 0;
                        pVar.j(0);
                    }
                } else {
                    this.f1734b = false;
                }
                break;
            default:
                View view = (View) obj;
                j1.z.f2588a.e(view, 1.0f);
                if (this.f1734b) {
                    view.setLayerType(0, null);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f1733a) {
            case 1:
                View view = (View) this.f1735c;
                WeakHashMap weakHashMap = k0.w0.f3122a;
                if (k0.f0.h(view) && view.getLayerType() == 0) {
                    this.f1734b = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public n(p pVar) {
        this.f1735c = pVar;
    }
}
