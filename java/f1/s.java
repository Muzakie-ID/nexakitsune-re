package f1;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadLocal f1799g = new ThreadLocal();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y.h f1800h = new y.h(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f1801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f1804f;

    public static l1 c(RecyclerView recyclerView, int i4, long j4) {
        int iH = recyclerView.f576f.h();
        for (int i5 = 0; i5 < iH; i5++) {
            l1 l1VarM = RecyclerView.M(recyclerView.f576f.g(i5));
            if (l1VarM.f1713c == i4 && !l1VarM.i()) {
                return null;
            }
        }
        b1 b1Var = recyclerView.f570c;
        try {
            recyclerView.T();
            l1 l1VarL = b1Var.l(i4, j4);
            if (l1VarL != null) {
                if (!l1VarL.h() || l1VarL.i()) {
                    b1Var.a(l1VarL, false);
                } else {
                    b1Var.i(l1VarL.f1711a);
                }
            }
            return l1VarL;
        } finally {
            recyclerView.U(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i4, int i5) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.B0 && !this.f1801c.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f1802d == 0) {
                this.f1802d = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        q qVar = recyclerView.f579g0;
        qVar.f1779a = i4;
        qVar.f1780b = i5;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0138  */
    public final void b(long j4) {
        r rVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        r rVar2;
        ArrayList arrayList = this.f1801c;
        int size = arrayList.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i5);
            if (recyclerView3.getWindowVisibility() == 0) {
                q qVar = recyclerView3.f579g0;
                qVar.b(recyclerView3, false);
                i4 += qVar.f1782d;
            }
        }
        ArrayList arrayList2 = this.f1804f;
        arrayList2.ensureCapacity(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i7);
            if (recyclerView4.getWindowVisibility() == 0) {
                q qVar2 = recyclerView4.f579g0;
                int iAbs = Math.abs(qVar2.f1780b) + Math.abs(qVar2.f1779a);
                for (int i8 = 0; i8 < qVar2.f1782d * 2; i8 += 2) {
                    if (i6 >= arrayList2.size()) {
                        rVar2 = new r();
                        arrayList2.add(rVar2);
                    } else {
                        rVar2 = (r) arrayList2.get(i6);
                    }
                    int[] iArr = qVar2.f1781c;
                    int i9 = iArr[i8 + 1];
                    rVar2.f1790a = i9 <= iAbs;
                    rVar2.f1791b = iAbs;
                    rVar2.f1792c = i9;
                    rVar2.f1793d = recyclerView4;
                    rVar2.f1794e = iArr[i8];
                    i6++;
                }
            }
        }
        Collections.sort(arrayList2, f1800h);
        for (int i10 = 0; i10 < arrayList2.size() && (recyclerView = (rVar = (r) arrayList2.get(i10)).f1793d) != null; i10++) {
            l1 l1VarC = c(recyclerView, rVar.f1794e, rVar.f1790a ? Long.MAX_VALUE : j4);
            if (l1VarC != null && l1VarC.f1712b != null && l1VarC.h() && !l1VarC.i() && (recyclerView2 = (RecyclerView) l1VarC.f1712b.get()) != null) {
                if (recyclerView2.D && recyclerView2.f576f.h() != 0) {
                    q0 q0Var = recyclerView2.M;
                    if (q0Var != null) {
                        q0Var.e();
                    }
                    u0 u0Var = recyclerView2.f592n;
                    b1 b1Var = recyclerView2.f570c;
                    if (u0Var != null) {
                        u0Var.k0(b1Var);
                        recyclerView2.f592n.l0(b1Var);
                    }
                    b1Var.f1573a.clear();
                    b1Var.g();
                }
                q qVar3 = recyclerView2.f579g0;
                qVar3.b(recyclerView2, true);
                if (qVar3.f1782d != 0) {
                    try {
                        int i11 = g0.l.f2002a;
                        g0.k.a("RV Nested Prefetch");
                        h1 h1Var = recyclerView2.f581h0;
                        l0 l0Var = recyclerView2.f590m;
                        h1Var.f1656d = 1;
                        h1Var.f1657e = l0Var.a();
                        h1Var.f1659g = false;
                        h1Var.f1660h = false;
                        h1Var.f1661i = false;
                        for (int i12 = 0; i12 < qVar3.f1782d * 2; i12 += 2) {
                            c(recyclerView2, qVar3.f1781c[i12], j4);
                        }
                        g0.k.b();
                    } catch (Throwable th) {
                        int i13 = g0.l.f2002a;
                        g0.k.b();
                        throw th;
                    }
                }
            }
            rVar.f1790a = false;
            rVar.f1791b = 0;
            rVar.f1792c = 0;
            rVar.f1793d = null;
            rVar.f1794e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i4 = g0.l.f2002a;
            g0.k.a("RV Prefetch");
            ArrayList arrayList = this.f1801c;
            if (arrayList.isEmpty()) {
                this.f1802d = 0L;
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i5);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f1802d = 0L;
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1803e);
                this.f1802d = 0L;
            }
        } finally {
            this.f1802d = 0L;
            int i6 = g0.l.f2002a;
            g0.k.b();
        }
    }
}
