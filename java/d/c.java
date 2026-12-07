package d;

import a.o;
import android.content.Intent;
import b0.e;
import b3.k;
import g2.j;
import i3.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import t2.m;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e2.a {
    @Override // e2.a
    public final a B(o oVar, Object obj) {
        String[] strArr = (String[]) obj;
        j.q(oVar, "context");
        if (strArr.length == 0) {
            return new a(m.f4570c);
        }
        for (String str : strArr) {
            if (e.a(oVar, str) != 0) {
                return null;
            }
        }
        int iF0 = j.f0(strArr.length);
        if (iF0 < 16) {
            iF0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF0);
        for (String str2 : strArr) {
            linkedHashMap.put(str2, Boolean.TRUE);
        }
        return new a(linkedHashMap);
    }

    @Override // e2.a
    public final Object T(int i4, Intent intent) {
        m mVar = m.f4570c;
        if (i4 != -1 || intent == null) {
            return mVar;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return mVar;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i5 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i5 == 0));
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : stringArrayExtra) {
            if (str != null) {
                arrayList2.add(str);
            }
        }
        Iterator it = arrayList2.iterator();
        Iterator it2 = arrayList.iterator();
        ArrayList arrayList3 = new ArrayList(Math.min(k.t0(arrayList2, 10), k.t0(arrayList, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList3.add(new s2.a(it.next(), it2.next()));
        }
        return g.P0(arrayList3);
    }

    @Override // e2.a
    public final Intent t(o oVar, Object obj) {
        j.q(oVar, "context");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) obj);
        j.p(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return intentPutExtra;
    }
}
