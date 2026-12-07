package d3;

import c3.p;
import c3.q;
import c3.r;
import c3.s;
import c3.t;
import c3.u;
import c3.v;
import c3.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h3.b, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f1310b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1311a;

    static {
        int i4 = 0;
        List listK = e2.a.K(c3.a.class, c3.l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, c3.b.class, c3.c.class, c3.d.class, c3.e.class, c3.f.class, c3.g.class, c3.h.class, c3.i.class, c3.j.class, c3.k.class, c3.m.class, c3.n.class, c3.o.class);
        ArrayList arrayList = new ArrayList(b3.k.t0(listK, 10));
        for (Object obj : listK) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                e2.a.l0();
                throw null;
            }
            arrayList.add(new s2.a((Class) obj, Integer.valueOf(i4)));
            i4 = i5;
        }
        f1310b = i3.g.P0(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        g2.j.p(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            g2.j.n(str);
            sb.append(j3.m.X0(str, '.', str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f1310b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(g2.j.f0(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, j3.m.X0(str2, '.', str2));
        }
    }

    public d(Class cls) {
        g2.j.q(cls, "jClass");
        this.f1311a = cls;
    }

    @Override // d3.c
    public final Class a() {
        return this.f1311a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && g2.j.d(e2.a.z(this), e2.a.z((h3.b) obj));
    }

    public final int hashCode() {
        return e2.a.z(this).hashCode();
    }

    public final String toString() {
        return this.f1311a.toString() + " (Kotlin reflection is not available)";
    }
}
