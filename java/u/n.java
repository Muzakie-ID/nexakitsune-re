package u;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import w.t;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4629h;

    public n(o oVar, t.d dVar, r.d dVar2, int i4) {
        this.f4629h = oVar;
        this.f4628g = new WeakReference(dVar);
        t.c cVar = dVar.I;
        dVar2.getClass();
        this.f4622a = r.d.n(cVar);
        this.f4623b = r.d.n(dVar.J);
        this.f4624c = r.d.n(dVar.K);
        this.f4625d = r.d.n(dVar.L);
        this.f4626e = r.d.n(dVar.M);
        this.f4627f = i4;
    }

    public static boolean a(int i4, int i5, int i6) {
        if (i4 == i5) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i4);
        View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i6 == size;
        }
        return false;
    }

    public final void b(t.d dVar, b bVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int i4;
        int iMakeMeasureSpec3;
        boolean z3;
        int measuredWidth;
        int baseline;
        int i5;
        if (dVar == null) {
            return;
        }
        if (dVar.f4456g0 == 8) {
            bVar.f4587e = 0;
            bVar.f4588f = 0;
            bVar.f4589g = 0;
            return;
        }
        if (dVar.T == null) {
            return;
        }
        int i6 = bVar.f4583a;
        int i7 = bVar.f4584b;
        int i8 = bVar.f4585c;
        int i9 = bVar.f4586d;
        int i10 = this.f4622a + this.f4623b;
        int i11 = this.f4624c;
        View view = (View) dVar.f4454f0;
        int iA = r.h.a(i6);
        t.c cVar = dVar.K;
        t.c cVar2 = dVar.I;
        if (iA == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        } else if (iA == 1) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4626e, i11, -2);
        } else if (iA == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4626e, i11, -2);
            boolean z4 = dVar.f4476r == 1;
            int i12 = bVar.f4592j;
            if (i12 == 1 || i12 == 2) {
                boolean z5 = view.getMeasuredHeight() == dVar.l();
                if (bVar.f4592j == 2 || !z4 || ((z4 && z5) || dVar.B())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(dVar.r(), 1073741824);
                }
            }
        } else if (iA != 3) {
            iMakeMeasureSpec = 0;
        } else {
            int i13 = this.f4626e;
            int i14 = cVar2 != null ? cVar2.f4440g : 0;
            if (cVar != null) {
                i14 += cVar.f4440g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i13, i11 + i14, -1);
        }
        int iA2 = r.h.a(i7);
        if (iA2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        } else if (iA2 == 1) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4627f, i10, -2);
        } else if (iA2 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4627f, i10, -2);
            boolean z6 = dVar.f4477s == 1;
            int i15 = bVar.f4592j;
            if (i15 == 1 || i15 == 2) {
                boolean z7 = view.getMeasuredWidth() == dVar.r();
                if (bVar.f4592j == 2 || !z6 || ((z6 && z7) || dVar.C())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(dVar.l(), 1073741824);
                }
            }
        } else if (iA2 != 3) {
            iMakeMeasureSpec2 = 0;
        } else {
            int i16 = this.f4627f;
            int i17 = cVar2 != null ? dVar.J.f4440g : 0;
            if (cVar != null) {
                i17 += dVar.L.f4440g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i16, i10 + i17, -1);
        }
        t.e eVar = (t.e) dVar.T;
        Object obj = this.f4629h;
        if (eVar != null && t.k.b(((ConstraintLayout) obj).f369i, 256) && view.getMeasuredWidth() == dVar.r() && view.getMeasuredWidth() < eVar.r() && view.getMeasuredHeight() == dVar.l() && view.getMeasuredHeight() < eVar.l() && view.getBaseline() == dVar.f4444a0 && !dVar.A() && a(dVar.G, iMakeMeasureSpec, dVar.r()) && a(dVar.H, iMakeMeasureSpec2, dVar.l())) {
            bVar.f4587e = dVar.r();
            bVar.f4588f = dVar.l();
            bVar.f4589g = dVar.f4444a0;
            return;
        }
        boolean z8 = i6 == 3;
        boolean z9 = i7 == 3;
        boolean z10 = i7 == 4 || i7 == 1;
        boolean z11 = i6 == 4 || i6 == 1;
        boolean z12 = z8 && dVar.W > 0.0f;
        boolean z13 = z9 && dVar.W > 0.0f;
        if (view == null) {
            return;
        }
        w.e eVar2 = (w.e) view.getLayoutParams();
        int i18 = bVar.f4592j;
        if (i18 != 1 && i18 != 2 && z8 && dVar.f4476r == 0 && z9 && dVar.f4477s == 0) {
            z3 = false;
            measuredWidth = 0;
            i5 = -1;
            baseline = 0;
            iMax = 0;
        } else {
            if ((view instanceof t) && (dVar instanceof t.g)) {
                ((t) view).j((t.g) dVar, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            dVar.G = iMakeMeasureSpec;
            dVar.H = iMakeMeasureSpec2;
            dVar.f4455g = false;
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i19 = dVar.f4479u;
            int iMax2 = i19 > 0 ? Math.max(i19, measuredWidth2) : measuredWidth2;
            int i20 = dVar.f4480v;
            if (i20 > 0) {
                iMax2 = Math.min(i20, iMax2);
            }
            int i21 = dVar.f4482x;
            iMax = i21 > 0 ? Math.max(i21, measuredHeight) : measuredHeight;
            int i22 = iMakeMeasureSpec;
            int i23 = dVar.f4483y;
            if (i23 > 0) {
                iMax = Math.min(i23, iMax);
            }
            if (!t.k.b(((ConstraintLayout) obj).f369i, 1)) {
                if (z12 && z10) {
                    iMax2 = (int) ((iMax * dVar.W) + 0.5f);
                } else if (z13 && z11) {
                    iMax = (int) ((iMax2 / dVar.W) + 0.5f);
                }
            }
            if (measuredWidth2 == iMax2 && measuredHeight == iMax) {
                baseline = baseline2;
                measuredWidth = iMax2;
                z3 = false;
            } else {
                if (measuredWidth2 != iMax2) {
                    i4 = 1073741824;
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                } else {
                    i4 = 1073741824;
                    iMakeMeasureSpec3 = i22;
                }
                if (measuredHeight != iMax) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax, i4);
                }
                view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                dVar.G = iMakeMeasureSpec3;
                dVar.H = iMakeMeasureSpec2;
                z3 = false;
                dVar.f4455g = false;
                measuredWidth = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredHeight2;
            }
            i5 = -1;
        }
        boolean z14 = baseline != i5 ? true : z3;
        if (measuredWidth != bVar.f4585c || iMax != bVar.f4586d) {
            z3 = true;
        }
        bVar.f4591i = z3;
        boolean z15 = eVar2.f4797c0 ? true : z14;
        if (z15 && baseline != -1 && dVar.f4444a0 != baseline) {
            bVar.f4591i = true;
        }
        bVar.f4587e = measuredWidth;
        bVar.f4588f = iMax;
        bVar.f4590h = z15;
        bVar.f4589g = baseline;
    }

    public n(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f4629h = constraintLayout;
        this.f4628g = constraintLayout2;
    }
}
