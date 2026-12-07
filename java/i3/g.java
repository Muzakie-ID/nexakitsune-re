package i3;

import g2.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import t2.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends j {
    public static Map P0(ArrayList arrayList) {
        m mVar = m.f4570c;
        int size = arrayList.size();
        if (size == 0) {
            return mVar;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(j.f0(arrayList.size()));
            Q0(arrayList, linkedHashMap);
            return linkedHashMap;
        }
        s2.a aVar = (s2.a) arrayList.get(0);
        j.q(aVar, "pair");
        Map mapSingletonMap = Collections.singletonMap(aVar.f4404c, aVar.f4405d);
        j.p(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final void Q0(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            s2.a aVar = (s2.a) it.next();
            linkedHashMap.put(aVar.f4404c, aVar.f4405d);
        }
    }
}
