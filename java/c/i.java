package c;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import z0.c0;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f690a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f691b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f692c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f693d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient HashMap f694e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f695f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f696g = new Bundle();

    public final boolean a(int i4, int i5, Intent intent) {
        c cVar;
        String str = (String) this.f690a.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        g gVar = (g) this.f694e.get(str);
        if (gVar == null || (cVar = gVar.f686a) == null || !this.f693d.contains(str)) {
            this.f695f.remove(str);
            this.f696g.putParcelable(str, new b(i5, intent));
            return true;
        }
        cVar.a(gVar.f687b.T(i5, intent));
        this.f693d.remove(str);
        return true;
    }

    public abstract void b(int i4, e2.a aVar, Object obj);

    public final f c(String str, u uVar, e2.a aVar, c cVar) {
        w wVarH = uVar.h();
        if (wVarH.f546d.compareTo(m.f518f) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + uVar + " is attempting to register while current state is " + wVarH.f546d + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.f692c;
        h hVar = (h) map.get(str);
        if (hVar == null) {
            hVar = new h(wVarH);
        }
        e eVar = new e(this, str, cVar, aVar);
        hVar.f688a.a(eVar);
        hVar.f689b.add(eVar);
        map.put(str, hVar);
        return new f(this, str, aVar, 0);
    }

    public final f d(String str, e2.a aVar, c0 c0Var) {
        e(str);
        this.f694e.put(str, new g(c0Var, aVar));
        HashMap map = this.f695f;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            c0Var.a(obj);
        }
        Bundle bundle = this.f696g;
        b bVar = (b) bundle.getParcelable(str);
        if (bVar != null) {
            bundle.remove(str);
            c0Var.a(aVar.T(bVar.f676c, bVar.f677d));
        }
        return new f(this, str, aVar, 1);
    }

    public final void e(String str) {
        HashMap map = this.f691b;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        e3.e.f1355c.getClass();
        int iNextInt = e3.e.f1356d.a().nextInt(2147418112);
        while (true) {
            int i4 = iNextInt + 65536;
            HashMap map2 = this.f690a;
            if (!map2.containsKey(Integer.valueOf(i4))) {
                map2.put(Integer.valueOf(i4), str);
                map.put(str, Integer.valueOf(i4));
                return;
            } else {
                e3.e.f1355c.getClass();
                iNextInt = e3.e.f1356d.a().nextInt(2147418112);
            }
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.f693d.contains(str) && (num = (Integer) this.f691b.remove(str)) != null) {
            this.f690a.remove(num);
        }
        this.f694e.remove(str);
        HashMap map = this.f695f;
        if (map.containsKey(str)) {
            StringBuilder sbI = x.i("Dropping pending result for request ", str, ": ");
            sbI.append(map.get(str));
            Log.w("ActivityResultRegistry", sbI.toString());
            map.remove(str);
        }
        Bundle bundle = this.f696g;
        if (bundle.containsKey(str)) {
            StringBuilder sbI2 = x.i("Dropping pending result for request ", str, ": ");
            sbI2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", sbI2.toString());
            bundle.remove(str);
        }
        HashMap map2 = this.f692c;
        h hVar = (h) map2.get(str);
        if (hVar != null) {
            ArrayList arrayList = hVar.f689b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hVar.f688a.b((s) it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
