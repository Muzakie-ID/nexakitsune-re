package h0;

import java.util.ArrayList;
import k.a0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2153b;

    public /* synthetic */ f(int i4, Object obj) {
        this.f2152a = i4;
        this.f2153b = obj;
    }

    public final void a(g gVar) {
        switch (this.f2152a) {
            case 0:
                if (gVar == null) {
                    gVar = new g(-3);
                }
                ((a0) this.f2153b).u(gVar);
                return;
            default:
                synchronized (h.f2158c) {
                    try {
                        p.k kVar = h.f2159d;
                        ArrayList arrayList = (ArrayList) kVar.getOrDefault((String) this.f2153b, null);
                        if (arrayList == null) {
                            return;
                        }
                        kVar.remove((String) this.f2153b);
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ((f) ((j0.a) arrayList.get(i4))).b(gVar);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    public final /* bridge */ /* synthetic */ void b(Object obj) {
        switch (this.f2152a) {
            case 0:
                a((g) obj);
                break;
            default:
                a((g) obj);
                break;
        }
    }
}
