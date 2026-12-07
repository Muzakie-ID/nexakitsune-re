package f1;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f1781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1782d;

    public final void a(int i4, int i5) {
        if (i4 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i6 = this.f1782d;
        int i7 = i6 * 2;
        int[] iArr = this.f1781c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f1781c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i7 >= iArr.length) {
            int[] iArr3 = new int[i6 * 4];
            this.f1781c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f1781c;
        iArr4[i7] = i4;
        iArr4[i7 + 1] = i5;
        this.f1782d++;
    }

    public final void b(RecyclerView recyclerView, boolean z3) {
        this.f1782d = 0;
        int[] iArr = this.f1781c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        u0 u0Var = recyclerView.f592n;
        if (recyclerView.f590m == null || u0Var == null || !u0Var.f1838i) {
            return;
        }
        if (z3) {
            if (!recyclerView.f574e.g()) {
                u0Var.i(recyclerView.f590m.a(), this);
            }
        } else if (!recyclerView.O()) {
            u0Var.h(this.f1779a, this.f1780b, recyclerView.f581h0, this);
        }
        int i4 = this.f1782d;
        if (i4 > u0Var.f1839j) {
            u0Var.f1839j = i4;
            u0Var.f1840k = z3;
            recyclerView.f570c.n();
        }
    }
}
