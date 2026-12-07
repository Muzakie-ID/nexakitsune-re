package a;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f56a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f58c = new ArrayList();

    public r(n nVar, e eVar) {
    }

    public final void a() {
        synchronized (this.f56a) {
            try {
                this.f57b = true;
                Iterator it = this.f58c.iterator();
                while (it.hasNext()) {
                    ((c3.a) it.next()).a();
                }
                this.f58c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
