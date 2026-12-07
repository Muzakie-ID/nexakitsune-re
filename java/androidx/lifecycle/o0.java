package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements g1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1.e f529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s2.d f532d;

    public o0(g1.e eVar, z0.v vVar) {
        g2.j.q(eVar, "savedStateRegistry");
        this.f529a = eVar;
        this.f532d = new s2.d(new n0(vVar, 0));
    }

    @Override // g1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f531c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((p0) this.f532d.a()).f535c.entrySet().iterator();
        if (!it.hasNext()) {
            this.f530b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        x.q(entry.getValue());
        throw null;
    }
}
