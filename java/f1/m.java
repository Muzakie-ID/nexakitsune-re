package f1;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class m extends y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1730a;

    public m(p pVar) {
        this.f1730a = pVar;
    }

    @Override // f1.y0
    public final void b(RecyclerView recyclerView, int i4, int i5) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        p pVar = this.f1730a;
        int iComputeVerticalScrollRange = pVar.f1760s.computeVerticalScrollRange();
        int i6 = pVar.f1759r;
        int i7 = iComputeVerticalScrollRange - i6;
        int i8 = pVar.f1742a;
        pVar.f1761t = i7 > 0 && i6 >= i8;
        int iComputeHorizontalScrollRange = pVar.f1760s.computeHorizontalScrollRange();
        int i9 = pVar.f1758q;
        boolean z3 = iComputeHorizontalScrollRange - i9 > 0 && i9 >= i8;
        pVar.f1762u = z3;
        boolean z4 = pVar.f1761t;
        if (!z4 && !z3) {
            if (pVar.f1763v != 0) {
                pVar.j(0);
                return;
            }
            return;
        }
        if (z4) {
            float f4 = i6;
            pVar.f1753l = (int) ((((f4 / 2.0f) + iComputeVerticalScrollOffset) * f4) / iComputeVerticalScrollRange);
            pVar.f1752k = Math.min(i6, (i6 * i6) / iComputeVerticalScrollRange);
        }
        if (pVar.f1762u) {
            float f5 = iComputeHorizontalScrollOffset;
            float f6 = i9;
            pVar.f1756o = (int) ((((f6 / 2.0f) + f5) * f6) / iComputeHorizontalScrollRange);
            pVar.f1755n = Math.min(i9, (i9 * i9) / iComputeHorizontalScrollRange);
        }
        int i10 = pVar.f1763v;
        if (i10 == 0 || i10 == 1) {
            pVar.j(1);
        }
    }
}
