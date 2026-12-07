package k0;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class f2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h2 f3059b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f3060a;

    static {
        z1 x1Var;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            x1Var = new y1();
        } else {
            x1Var = i4 >= 29 ? new x1() : new w1();
        }
        f3059b = x1Var.b().f3068a.a().f3068a.b().f3068a.c();
    }

    public f2(h2 h2Var) {
        this.f3060a = h2Var;
    }

    public h2 a() {
        return this.f3060a;
    }

    public h2 b() {
        return this.f3060a;
    }

    public h2 c() {
        return this.f3060a;
    }

    public void d(View view) {
    }

    public j e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return n() == f2Var.n() && m() == f2Var.m() && j0.b.a(j(), f2Var.j()) && j0.b.a(h(), f2Var.h()) && j0.b.a(e(), f2Var.e());
    }

    public d0.c f(int i4) {
        return d0.c.f1212e;
    }

    public d0.c g() {
        return j();
    }

    public d0.c h() {
        return d0.c.f1212e;
    }

    public int hashCode() {
        return j0.b.b(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public d0.c i() {
        return j();
    }

    public d0.c j() {
        return d0.c.f1212e;
    }

    public d0.c k() {
        return j();
    }

    public h2 l(int i4, int i5, int i6, int i7) {
        return f3059b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void o(d0.c[] cVarArr) {
    }

    public void p(h2 h2Var) {
    }

    public void q(d0.c cVar) {
    }
}
