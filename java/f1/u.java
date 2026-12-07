package f1;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f1829a;

    public u(y yVar) {
        this.f1829a = yVar;
    }

    @Override // f1.x0
    public final void a(MotionEvent motionEvent) {
        y yVar = this.f1829a;
        yVar.f1908y.w(motionEvent);
        VelocityTracker velocityTracker = yVar.f1903t;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (yVar.f1895l == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int iFindPointerIndex = motionEvent.findPointerIndex(yVar.f1895l);
        if (iFindPointerIndex >= 0) {
            yVar.h(actionMasked, iFindPointerIndex, motionEvent);
        }
        l1 l1Var = yVar.f1886c;
        if (l1Var == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (iFindPointerIndex >= 0) {
                    yVar.q(yVar.f1898o, iFindPointerIndex, motionEvent);
                    yVar.n(l1Var);
                    RecyclerView recyclerView = yVar.f1901r;
                    l lVar = yVar.f1902s;
                    recyclerView.removeCallbacks(lVar);
                    lVar.run();
                    yVar.f1901r.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == yVar.f1895l) {
                    yVar.f1895l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    yVar.q(yVar.f1898o, actionIndex, motionEvent);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = yVar.f1903t;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        yVar.p(null, 0);
        yVar.f1895l = -1;
    }

    @Override // f1.x0
    public final boolean b(MotionEvent motionEvent) {
        int iFindPointerIndex;
        y yVar = this.f1829a;
        yVar.f1908y.w(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        v vVar = null;
        if (actionMasked == 0) {
            yVar.f1895l = motionEvent.getPointerId(0);
            yVar.f1887d = motionEvent.getX();
            yVar.f1888e = motionEvent.getY();
            VelocityTracker velocityTracker = yVar.f1903t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            yVar.f1903t = VelocityTracker.obtain();
            if (yVar.f1886c == null) {
                ArrayList arrayList = yVar.f1899p;
                if (!arrayList.isEmpty()) {
                    View viewK = yVar.k(motionEvent);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        v vVar2 = (v) arrayList.get(size);
                        if (vVar2.f1854e.f1711a == viewK) {
                            vVar = vVar2;
                            break;
                        }
                    }
                }
                if (vVar != null) {
                    yVar.f1887d -= vVar.f1858i;
                    yVar.f1888e -= vVar.f1859j;
                    l1 l1Var = vVar.f1854e;
                    yVar.j(l1Var, true);
                    if (yVar.f1884a.remove(l1Var.f1711a)) {
                        yVar.f1896m.a(yVar.f1901r, l1Var);
                    }
                    yVar.p(l1Var, vVar.f1855f);
                    yVar.q(yVar.f1898o, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            yVar.f1895l = -1;
            yVar.p(null, 0);
        } else {
            int i4 = yVar.f1895l;
            if (i4 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i4)) >= 0) {
                yVar.h(actionMasked, iFindPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = yVar.f1903t;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return yVar.f1886c != null;
    }

    @Override // f1.x0
    public final void c(boolean z3) {
        if (z3) {
            this.f1829a.p(null, 0);
        }
    }
}
