package m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class g implements Iterable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f3502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f3503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakHashMap f3504e = new WeakHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3505f = 0;

    public c a(Object obj) {
        c cVar = this.f3502c;
        while (cVar != null && !cVar.f3493c.equals(obj)) {
            cVar = cVar.f3495e;
        }
        return cVar;
    }

    public Object b(Object obj) {
        c cVarA = a(obj);
        if (cVarA == null) {
            return null;
        }
        this.f3505f--;
        WeakHashMap weakHashMap = this.f3504e;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(cVarA);
            }
        }
        c cVar = cVarA.f3496f;
        if (cVar != null) {
            cVar.f3495e = cVarA.f3495e;
        } else {
            this.f3502c = cVarA.f3495e;
        }
        c cVar2 = cVarA.f3495e;
        if (cVar2 != null) {
            cVar2.f3496f = cVar;
        } else {
            this.f3503d = cVar;
        }
        cVarA.f3495e = null;
        cVarA.f3496f = null;
        return cVarA.f3494d;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f3505f != gVar.f3505f) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = gVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f3502c, this.f3503d, 0);
        this.f3504e.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
