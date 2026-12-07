package k0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h2 f3067b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f3068a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f3067b = e2.f3052q;
        } else {
            f3067b = f2.f3059b;
        }
    }

    public h2(WindowInsets windowInsets) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            this.f3068a = new e2(this, windowInsets);
            return;
        }
        if (i4 >= 29) {
            this.f3068a = new d2(this, windowInsets);
        } else if (i4 >= 28) {
            this.f3068a = new c2(this, windowInsets);
        } else {
            this.f3068a = new b2(this, windowInsets);
        }
    }

    public static d0.c e(d0.c cVar, int i4, int i5, int i6, int i7) {
        int iMax = Math.max(0, cVar.f1213a - i4);
        int iMax2 = Math.max(0, cVar.f1214b - i5);
        int iMax3 = Math.max(0, cVar.f1215c - i6);
        int iMax4 = Math.max(0, cVar.f1216d - i7);
        return (iMax == i4 && iMax2 == i5 && iMax3 == i6 && iMax4 == i7) ? cVar : d0.c.b(iMax, iMax2, iMax3, iMax4);
    }

    public static h2 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        h2 h2Var = new h2(windowInsets);
        if (view != null) {
            WeakHashMap weakHashMap = w0.f3122a;
            if (i0.b(view)) {
                h2 h2VarA = m0.a(view);
                f2 f2Var = h2Var.f3068a;
                f2Var.p(h2VarA);
                f2Var.d(view.getRootView());
            }
        }
        return h2Var;
    }

    public final int a() {
        return this.f3068a.j().f1216d;
    }

    public final int b() {
        return this.f3068a.j().f1213a;
    }

    public final int c() {
        return this.f3068a.j().f1215c;
    }

    public final int d() {
        return this.f3068a.j().f1214b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        return j0.b.a(this.f3068a, ((h2) obj).f3068a);
    }

    public final WindowInsets f() {
        f2 f2Var = this.f3068a;
        if (f2Var instanceof a2) {
            return ((a2) f2Var).f3018c;
        }
        return null;
    }

    public final int hashCode() {
        f2 f2Var = this.f3068a;
        if (f2Var == null) {
            return 0;
        }
        return f2Var.hashCode();
    }

    public h2() {
        this.f3068a = new f2(this);
    }
}
