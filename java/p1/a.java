package p1;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g2.j;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4022g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f4023h;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f4023h = swipeDismissBehavior;
    }

    @Override // g2.j
    public final boolean L0(View view, int i4) {
        int i5 = this.f4022g;
        return (i5 == -1 || i5 == i4) && this.f4023h.w(view);
    }

    @Override // g2.j
    public final int S(View view) {
        return view.getWidth();
    }

    @Override // g2.j
    public final void p0(View view, int i4) {
        this.f4022g = i4;
        this.f4021f = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f4023h;
            swipeDismissBehavior.f771c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f771c = false;
        }
    }

    @Override // g2.j
    public final void q0(int i4) {
        this.f4023h.getClass();
    }

    @Override // g2.j
    public final int r(View view, int i4) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = w0.f3122a;
        boolean z3 = g0.d(view) == 1;
        int i5 = this.f4023h.f772d;
        if (i5 == 0) {
            if (z3) {
                width = this.f4021f - view.getWidth();
                width2 = this.f4021f;
            } else {
                width = this.f4021f;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i5 != 1) {
            width = this.f4021f - view.getWidth();
            width2 = view.getWidth() + this.f4021f;
        } else if (z3) {
            width = this.f4021f;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f4021f - view.getWidth();
            width2 = this.f4021f;
        }
        return Math.min(Math.max(width, i4), width2);
    }

    @Override // g2.j
    public final void r0(View view, int i4, int i5) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f4023h;
        float f4 = width * swipeDismissBehavior.f774f;
        float width2 = view.getWidth() * swipeDismissBehavior.f775g;
        float fAbs = Math.abs(i4 - this.f4021f);
        if (fAbs <= f4) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f4) / (width2 - f4))), 1.0f));
        }
    }

    @Override // g2.j
    public final int s(View view, int i4) {
        return view.getTop();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    @Override // g2.j
    public final void s0(View view, float f4, float f5) {
        int i4;
        int left;
        int i5;
        this.f4022g = -1;
        int width = view.getWidth();
        boolean z3 = true;
        SwipeDismissBehavior swipeDismissBehavior = this.f4023h;
        if (f4 != 0.0f) {
            WeakHashMap weakHashMap = w0.f3122a;
            boolean z4 = g0.d(view) == 1;
            int i6 = swipeDismissBehavior.f772d;
            if (i6 != 2 && (i6 != 0 ? i6 != 1 || (!z4 ? f4 < 0.0f : f4 > 0.0f) : !z4 ? f4 > 0.0f : f4 < 0.0f)) {
                i4 = this.f4021f;
                z3 = false;
            } else if (f4 >= 0.0f) {
                left = view.getLeft();
                i5 = this.f4021f;
                if (left < i5) {
                    i4 = this.f4021f - width;
                } else {
                    i4 = i5 + width;
                }
            } else {
                i4 = this.f4021f - width;
            }
        } else {
            if (Math.abs(view.getLeft() - this.f4021f) < Math.round(view.getWidth() * swipeDismissBehavior.f773e)) {
                i4 = this.f4021f;
                z3 = false;
            } else if (f4 >= 0.0f) {
                left = view.getLeft();
                i5 = this.f4021f;
                if (left < i5) {
                    i4 = this.f4021f - width;
                } else {
                    i4 = i5 + width;
                }
            } else {
                i4 = this.f4021f - width;
            }
        }
        if (swipeDismissBehavior.f769a.q(i4, view.getTop())) {
            b bVar = new b(swipeDismissBehavior, view, z3);
            WeakHashMap weakHashMap2 = w0.f3122a;
            f0.m(view, bVar);
        }
    }
}
