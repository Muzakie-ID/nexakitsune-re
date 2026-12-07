package h1;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import s2.f;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f2168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f2169e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2172c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f2171b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2170a = new HashMap();

    public a(Context context) {
        this.f2172c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f2168d == null) {
            synchronized (f2169e) {
                try {
                    if (f2168d == null) {
                        f2168d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2168d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f2172c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f2171b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e4) {
                throw new f(e4);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object objB;
        if (e2.a.F()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        HashMap map = this.f2170a;
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> listA = bVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                objB = bVar.b(this.f2172c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new f(th2);
            }
        }
        Trace.endSection();
        return objB;
    }
}
