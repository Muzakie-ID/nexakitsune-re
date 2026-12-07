package m;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f3491g = new HashMap();

    @Override // m.g
    public final c a(Object obj) {
        return (c) this.f3491g.get(obj);
    }

    @Override // m.g
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f3491g.remove(obj);
        return objB;
    }

    public final Object c(Object obj, Object obj2) {
        c cVarA = a(obj);
        if (cVarA != null) {
            return cVarA.f3494d;
        }
        HashMap map = this.f3491g;
        c cVar = new c(obj, obj2);
        this.f3505f++;
        c cVar2 = this.f3503d;
        if (cVar2 == null) {
            this.f3502c = cVar;
            this.f3503d = cVar;
        } else {
            cVar2.f3495e = cVar;
            cVar.f3496f = cVar2;
            this.f3503d = cVar;
        }
        map.put(obj, cVar);
        return null;
    }
}
