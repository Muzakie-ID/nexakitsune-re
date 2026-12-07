package z0;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5200a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5201b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f5202c;

    public final void a(r rVar) {
        if (this.f5200a.contains(rVar)) {
            throw new IllegalStateException("Fragment already added: " + rVar);
        }
        synchronized (this.f5200a) {
            this.f5200a.add(rVar);
        }
        rVar.f5236k = true;
    }

    public final r b(String str) {
        o0 o0Var = (o0) this.f5201b.get(str);
        if (o0Var != null) {
            return o0Var.f5192c;
        }
        return null;
    }

    public final r c(String str) {
        for (o0 o0Var : this.f5201b.values()) {
            if (o0Var != null) {
                r rVarC = o0Var.f5192c;
                if (!str.equals(rVarC.f5230e)) {
                    rVarC = rVarC.f5245t.f5124c.c(str);
                }
                if (rVarC != null) {
                    return rVarC;
                }
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (o0 o0Var : this.f5201b.values()) {
            if (o0Var != null) {
                arrayList.add(o0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (o0 o0Var : this.f5201b.values()) {
            if (o0Var != null) {
                arrayList.add(o0Var.f5192c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.f5200a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f5200a) {
            arrayList = new ArrayList(this.f5200a);
        }
        return arrayList;
    }

    public final void g(o0 o0Var) {
        r rVar = o0Var.f5192c;
        String str = rVar.f5230e;
        HashMap map = this.f5201b;
        if (map.get(str) != null) {
            return;
        }
        map.put(rVar.f5230e, o0Var);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + rVar);
        }
    }

    public final void h(o0 o0Var) {
        r rVar = o0Var.f5192c;
        if (rVar.A) {
            this.f5202c.b(rVar);
        }
        if (((o0) this.f5201b.put(rVar.f5230e, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + rVar);
        }
    }
}
