package q1;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g2.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f4225f;

    public b(BottomSheetBehavior bottomSheetBehavior) {
        this.f4225f = bottomSheetBehavior;
    }

    @Override // g2.j
    public final boolean L0(View view, int i4) {
        BottomSheetBehavior bottomSheetBehavior = this.f4225f;
        int i5 = bottomSheetBehavior.L;
        if (i5 == 1 || bottomSheetBehavior.f780b0) {
            return false;
        }
        if (i5 == 3 && bottomSheetBehavior.Z == i4) {
            WeakReference weakReference = bottomSheetBehavior.V;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.U;
        return weakReference2 != null && weakReference2.get() == view;
    }

    @Override // g2.j
    public final int T() {
        BottomSheetBehavior bottomSheetBehavior = this.f4225f;
        return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
    }

    @Override // g2.j
    public final void q0(int i4) {
        if (i4 == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.f4225f;
            if (bottomSheetBehavior.K) {
                bottomSheetBehavior.J(1);
            }
        }
    }

    @Override // g2.j
    public final int r(View view, int i4) {
        return view.getLeft();
    }

    @Override // g2.j
    public final void r0(View view, int i4, int i5) {
        this.f4225f.z(i5);
    }

    @Override // g2.j
    public final int s(View view, int i4) {
        return d3.g.e(i4, this.f4225f.D(), T());
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    @Override // g2.j
    public final void s0(View view, float f4, float f5) {
        int i4 = 6;
        BottomSheetBehavior bottomSheetBehavior = this.f4225f;
        if (f5 < 0.0f) {
            if (bottomSheetBehavior.f779b) {
                i4 = 3;
            } else {
                int top2 = view.getTop();
                System.currentTimeMillis();
                if (top2 <= bottomSheetBehavior.E) {
                    i4 = 3;
                }
            }
        } else if (bottomSheetBehavior.I && bottomSheetBehavior.K(view, f5)) {
            if (Math.abs(f4) >= Math.abs(f5) || f5 <= bottomSheetBehavior.f783d) {
                if (view.getTop() > (bottomSheetBehavior.D() + bottomSheetBehavior.T) / 2) {
                    i4 = 5;
                } else if (bottomSheetBehavior.f779b || Math.abs(view.getTop() - bottomSheetBehavior.D()) < Math.abs(view.getTop() - bottomSheetBehavior.E)) {
                    i4 = 3;
                }
            } else {
                i4 = 5;
            }
        } else if (f5 == 0.0f || Math.abs(f4) > Math.abs(f5)) {
            int top3 = view.getTop();
            if (!bottomSheetBehavior.f779b) {
                int i5 = bottomSheetBehavior.E;
                if (top3 < i5) {
                    if (top3 < Math.abs(top3 - bottomSheetBehavior.G)) {
                        i4 = 3;
                    }
                } else if (Math.abs(top3 - i5) >= Math.abs(top3 - bottomSheetBehavior.G)) {
                    i4 = 4;
                }
            } else if (Math.abs(top3 - bottomSheetBehavior.D) < Math.abs(top3 - bottomSheetBehavior.G)) {
                i4 = 3;
            } else {
                i4 = 4;
            }
        } else if (bottomSheetBehavior.f779b) {
            i4 = 4;
        } else {
            int top4 = view.getTop();
            if (Math.abs(top4 - bottomSheetBehavior.E) >= Math.abs(top4 - bottomSheetBehavior.G)) {
                i4 = 4;
            }
        }
        bottomSheetBehavior.getClass();
        bottomSheetBehavior.L(view, i4, true);
    }
}
