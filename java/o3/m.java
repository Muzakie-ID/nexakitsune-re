package o3;

import androidx.lifecycle.x;
import java.util.Iterator;
import java.util.List;
import k0.b1;
import k3.t0;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f3951a;

    static {
        String property;
        Object next;
        int i4 = r.f3954a;
        t0 t0VarB = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        Iterator itO = x.o();
        g2.j.q(itO, "<this>");
        b1 b1Var = new b1(3, itO);
        boolean z3 = b1Var instanceof i3.a;
        i3.d aVar = b1Var;
        if (!z3) {
            aVar = new i3.a(b1Var);
        }
        List listR0 = i3.f.R0(aVar);
        Iterator it = listR0.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iC = ((l) next).c();
                do {
                    Object next2 = it.next();
                    int iC2 = ((l) next2).c();
                    if (iC < iC2) {
                        next = next2;
                        iC = iC2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        l lVar = (l) next;
        if (lVar != null) {
            try {
                t0VarB = lVar.b(listR0);
            } catch (Throwable unused2) {
                lVar.a();
            }
            if (t0VarB != null) {
                f3951a = t0VarB;
                return;
            }
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
