package s2;

import g2.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c3.a f4408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Object f4409d = e.f4411a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4410e = this;

    public d(c3.a aVar) {
        this.f4408c = aVar;
    }

    public final Object a() {
        Object objA;
        Object obj = this.f4409d;
        e eVar = e.f4411a;
        if (obj != eVar) {
            return obj;
        }
        synchronized (this.f4410e) {
            objA = this.f4409d;
            if (objA == eVar) {
                c3.a aVar = this.f4408c;
                j.n(aVar);
                objA = aVar.a();
                this.f4409d = objA;
                this.f4408c = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.f4409d != e.f4411a ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
