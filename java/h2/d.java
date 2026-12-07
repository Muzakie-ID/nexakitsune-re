package h2;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.x;
import com.google.android.material.sidesheet.SideSheetBehavior;
import d3.g;
import g2.j;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f2181f;

    public d(SideSheetBehavior sideSheetBehavior) {
        this.f2181f = sideSheetBehavior;
    }

    @Override // g2.j
    public final boolean L0(View view, int i4) {
        WeakReference weakReference;
        SideSheetBehavior sideSheetBehavior = this.f2181f;
        return (sideSheetBehavior.f967h == 1 || (weakReference = sideSheetBehavior.f975p) == null || weakReference.get() != view) ? false : true;
    }

    @Override // g2.j
    public final int S(View view) {
        SideSheetBehavior sideSheetBehavior = this.f2181f;
        return sideSheetBehavior.f971l + sideSheetBehavior.f974o;
    }

    @Override // g2.j
    public final void q0(int i4) {
        if (i4 == 1) {
            SideSheetBehavior sideSheetBehavior = this.f2181f;
            if (sideSheetBehavior.f966g) {
                sideSheetBehavior.x(1);
            }
        }
    }

    @Override // g2.j
    public final int r(View view, int i4) {
        int iQ0;
        int i5;
        SideSheetBehavior sideSheetBehavior = this.f2181f;
        a aVar = sideSheetBehavior.f960a;
        switch (aVar.f2173f) {
            case 0:
                iQ0 = -aVar.f2174g.f971l;
                break;
            default:
                iQ0 = aVar.Q0();
                break;
        }
        a aVar2 = sideSheetBehavior.f960a;
        int i6 = aVar2.f2173f;
        SideSheetBehavior sideSheetBehavior2 = aVar2.f2174g;
        switch (i6) {
            case 0:
                i5 = sideSheetBehavior2.f974o;
                break;
            default:
                i5 = sideSheetBehavior2.f972m;
                break;
        }
        return g.e(i4, iQ0, i5);
    }

    @Override // g2.j
    public final void r0(View view, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.f2181f;
        WeakReference weakReference = sideSheetBehavior.f976q;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
            a aVar = sideSheetBehavior.f960a;
            int left = view.getLeft();
            int right = view.getRight();
            int i6 = aVar.f2173f;
            SideSheetBehavior sideSheetBehavior2 = aVar.f2174g;
            switch (i6) {
                case 0:
                    if (left <= sideSheetBehavior2.f972m) {
                        marginLayoutParams.leftMargin = right;
                    }
                    break;
                default:
                    int i7 = sideSheetBehavior2.f972m;
                    if (left <= i7) {
                        marginLayoutParams.rightMargin = i7 - left;
                    }
                    break;
            }
            view2.setLayoutParams(marginLayoutParams);
        }
        LinkedHashSet linkedHashSet = sideSheetBehavior.f981v;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        sideSheetBehavior.f960a.P0(i4);
        Iterator it = linkedHashSet.iterator();
        if (it.hasNext()) {
            x.q(it.next());
            throw null;
        }
    }

    @Override // g2.j
    public final int s(View view, int i4) {
        return view.getTop();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // g2.j
    public final void s0(View view, float f4, float f5) {
        SideSheetBehavior sideSheetBehavior = this.f2181f;
        int i4 = 3;
        if (!sideSheetBehavior.f960a.S0(f4)) {
            if (sideSheetBehavior.f960a.V0(view, f4)) {
                if (sideSheetBehavior.f960a.U0(f4, f5) || sideSheetBehavior.f960a.T0(view)) {
                    i4 = 5;
                }
            } else if (f4 == 0.0f || Math.abs(f4) <= Math.abs(f5)) {
                int left = view.getLeft();
                if (Math.abs(left - sideSheetBehavior.f960a.Q0()) >= Math.abs(left - sideSheetBehavior.f960a.R0())) {
                    i4 = 5;
                }
            } else {
                i4 = 5;
            }
        }
        sideSheetBehavior.z(view, i4, true);
    }
}
