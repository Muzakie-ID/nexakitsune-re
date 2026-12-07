package o3;

import androidx.lifecycle.x;
import java.util.Iterator;
import java.util.List;
import k0.b1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3926a;

    static {
        Iterator itJ = x.j();
        g2.j.q(itJ, "<this>");
        b1 b1Var = new b1(3, itJ);
        boolean z3 = b1Var instanceof i3.a;
        i3.d aVar = b1Var;
        if (!z3) {
            aVar = new i3.a(b1Var);
        }
        f3926a = i3.f.R0(aVar);
    }
}
