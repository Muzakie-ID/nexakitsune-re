package i3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t2.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends g {
    public static List R0(d dVar) {
        Iterator it = dVar.iterator();
        if (!it.hasNext()) {
            return l.f4569c;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return e2.a.J(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
