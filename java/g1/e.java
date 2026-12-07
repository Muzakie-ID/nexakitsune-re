package g1;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m.g f2005a = new m.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f2007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2008d;

    public final Bundle a(String str) {
        if (!this.f2008d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f2007c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f2007c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f2007c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f2007c = null;
        }
        return bundle2;
    }

    public final void b(String str, d dVar) {
        Object obj;
        m.g gVar = this.f2005a;
        m.c cVarA = gVar.a(str);
        if (cVarA != null) {
            obj = cVarA.f3494d;
        } else {
            m.c cVar = new m.c(str, dVar);
            gVar.f3505f++;
            m.c cVar2 = gVar.f3503d;
            if (cVar2 == null) {
                gVar.f3502c = cVar;
                gVar.f3503d = cVar;
            } else {
                cVar2.f3495e = cVar;
                cVar.f3496f = cVar2;
                gVar.f3503d = cVar;
            }
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }
}
