package t2;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends i {
    public static String A0(Iterable iterable, String str, String str2, String str3, c3.l lVar, int i4) {
        if ((i4 & 1) != 0) {
            str = ", ";
        }
        if ((i4 & 2) != 0) {
            str2 = "";
        }
        if ((i4 & 4) != 0) {
            str3 = "";
        }
        int i5 = 0;
        int i6 = (i4 & 8) != 0 ? -1 : 0;
        String str4 = (i4 & 16) != 0 ? "..." : null;
        if ((i4 & 32) != 0) {
            lVar = null;
        }
        g2.j.q(iterable, "<this>");
        g2.j.q(str2, "prefix");
        g2.j.q(str3, "postfix");
        g2.j.q(str4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        for (Object obj : iterable) {
            i5++;
            if (i5 > 1) {
                sb.append((CharSequence) str);
            }
            if (i6 >= 0 && i5 > i6) {
                break;
            }
            if (lVar != null) {
                sb.append((CharSequence) lVar.c(obj));
            } else if (obj == null || (obj instanceof CharSequence)) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        if (i6 >= 0 && i5 > i6) {
            sb.append((CharSequence) str4);
        }
        sb.append((CharSequence) str3);
        String string = sb.toString();
        g2.j.p(string, "toString(...)");
        return string;
    }

    public static List B0(ArrayList arrayList, Comparator comparator) {
        if (arrayList.size() <= 1) {
            return E0(arrayList);
        }
        Object[] array = arrayList.toArray(new Object[0]);
        g2.j.q(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return b3.k.s0(array);
    }

    public static final void C0(Iterable iterable, AbstractCollection abstractCollection) {
        g2.j.q(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static float[] D0(ArrayList arrayList) {
        float[] fArr = new float[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            fArr[i4] = ((Number) it.next()).floatValue();
            i4++;
        }
        return fArr;
    }

    public static List E0(Iterable iterable) {
        ArrayList arrayList;
        g2.j.q(iterable, "<this>");
        boolean z3 = iterable instanceof Collection;
        l lVar = l.f4569c;
        if (z3) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return lVar;
            }
            if (size != 1) {
                return new ArrayList(collection);
            }
            return e2.a.J(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z3) {
            arrayList = new ArrayList((Collection) iterable);
        } else {
            arrayList = new ArrayList();
            C0(iterable, arrayList);
        }
        int size2 = arrayList.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayList : e2.a.J(arrayList.get(0));
        }
        return lVar;
    }

    public static Object z0(List list, int i4) {
        if (i4 < 0 || i4 > e2.a.A(list)) {
            return null;
        }
        return list.get(i4);
    }
}
