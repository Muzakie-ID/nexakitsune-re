package f1;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f1643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1644b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1645c = new Rect();

    public g0(u0 u0Var) {
        this.f1643a = u0Var;
    }

    public static f0 a(u0 u0Var, int i4) {
        if (i4 == 0) {
            return new f0(u0Var, 0);
        }
        if (i4 == 1) {
            return new f0(u0Var, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public final int h() {
        if (Integer.MIN_VALUE == this.f1644b) {
            return 0;
        }
        return g() - this.f1644b;
    }

    public abstract int i(View view);

    public abstract int j(View view);

    public abstract void k(int i4);
}
