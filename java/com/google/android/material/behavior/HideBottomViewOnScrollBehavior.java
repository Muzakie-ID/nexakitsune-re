package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.x;
import g2.j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k.d;
import n1.a;
import top.niunaijun.blackbox.R;
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f765e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewPropertyAnimator f768h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f761a = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f766f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f767g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // y.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
        this.f766f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f762b = j.A0(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f763c = j.A0(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f764d = j.B0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f3546d);
        this.f765e = j.B0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, a.f3545c);
        return false;
    }

    @Override // y.b
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6, int[] iArr) {
        int i7 = 3;
        LinkedHashSet linkedHashSet = this.f761a;
        if (i4 > 0) {
            if (this.f767g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f768h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f767g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                x.q(it.next());
                throw null;
            }
            this.f768h = view.animate().translationY(this.f766f).setInterpolator(this.f765e).setDuration(this.f763c).setListener(new d(i7, this));
            return;
        }
        if (i4 >= 0 || this.f767g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f768h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f767g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            x.q(it2.next());
            throw null;
        }
        this.f768h = view.animate().translationY(0).setInterpolator(this.f764d).setDuration(this.f762b).setListener(new d(i7, this));
    }

    @Override // y.b
    public boolean t(View view, int i4, int i5) {
        return i4 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
