package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f475a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f476b;

    public a(HashMap map) {
        this.f476b = map;
        for (Map.Entry entry : map.entrySet()) {
            l lVar = (l) entry.getValue();
            List arrayList = (List) this.f475a.get(lVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f475a.put(lVar, arrayList);
            }
            arrayList.add((b) entry.getKey());
        }
    }

    public static void a(List list, u uVar, l lVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                b bVar = (b) list.get(size);
                bVar.getClass();
                try {
                    int i4 = bVar.f481a;
                    Method method = bVar.f482b;
                    if (i4 == 0) {
                        method.invoke(obj, new Object[0]);
                    } else if (i4 == 1) {
                        method.invoke(obj, uVar);
                    } else if (i4 == 2) {
                        method.invoke(obj, uVar, lVar);
                    }
                } catch (IllegalAccessException e4) {
                    throw new RuntimeException(e4);
                } catch (InvocationTargetException e5) {
                    throw new RuntimeException("Failed to call observer method", e5.getCause());
                }
            }
        }
    }
}
