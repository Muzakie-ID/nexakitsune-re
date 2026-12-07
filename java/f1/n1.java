package f1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends k0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f1736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m1 f1737e;

    public n1(RecyclerView recyclerView) {
        this.f1736d = recyclerView;
        m1 m1Var = this.f1737e;
        if (m1Var != null) {
            this.f1737e = m1Var;
        } else {
            this.f1737e = new m1(this);
        }
    }

    @Override // k0.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f1736d.O()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().W(accessibilityEvent);
        }
    }

    @Override // k0.c
    public final void d(View view, l0.q qVar) {
        this.f3028a.onInitializeAccessibilityNodeInfo(view, qVar.f3470a);
        RecyclerView recyclerView = this.f1736d;
        if (recyclerView.O() || recyclerView.getLayoutManager() == null) {
            return;
        }
        u0 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1831b;
        layoutManager.X(recyclerView2.f570c, recyclerView2.f581h0, qVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0079 A[PHI: r7
  0x0079: PHI (r7v8 int) = (r7v4 int), (r7v13 int) binds: [B:32:0x0096, B:24:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // k0.c
    public final boolean g(View view, int i4, Bundle bundle) {
        int I;
        int iG;
        if (super.g(view, i4, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f1736d;
        if (recyclerView.O() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        u0 layoutManager = recyclerView.getLayoutManager();
        b1 b1Var = layoutManager.f1831b.f570c;
        int iHeight = layoutManager.f1844o;
        int iWidth = layoutManager.f1843n;
        Rect rect = new Rect();
        if (layoutManager.f1831b.getMatrix().isIdentity() && layoutManager.f1831b.getGlobalVisibleRect(rect)) {
            iHeight = rect.height();
            iWidth = rect.width();
        }
        if (i4 == 4096) {
            I = layoutManager.f1831b.canScrollVertically(1) ? (iHeight - layoutManager.I()) - layoutManager.F() : 0;
            if (layoutManager.f1831b.canScrollHorizontally(1)) {
                iG = (iWidth - layoutManager.G()) - layoutManager.H();
            } else {
                iG = 0;
            }
        } else if (i4 != 8192) {
            I = 0;
            iG = 0;
        } else {
            I = layoutManager.f1831b.canScrollVertically(-1) ? -((iHeight - layoutManager.I()) - layoutManager.F()) : 0;
            if (layoutManager.f1831b.canScrollHorizontally(-1)) {
                iG = -((iWidth - layoutManager.G()) - layoutManager.H());
            } else {
                iG = 0;
            }
        }
        if (I == 0 && iG == 0) {
            return false;
        }
        layoutManager.f1831b.j0(iG, I, true);
        return true;
    }
}
