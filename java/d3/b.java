package d3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements h3.a, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient h3.a f1304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f1306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1309h;

    public b(Object obj, Class cls, String str, String str2, boolean z3) {
        this.f1305d = obj;
        this.f1306e = cls;
        this.f1307f = str;
        this.f1308g = str2;
        this.f1309h = z3;
    }

    public final c d() {
        c dVar;
        Class cls = this.f1306e;
        if (cls == null) {
            return null;
        }
        if (this.f1309h) {
            n.f1321a.getClass();
            dVar = new i(cls);
        } else {
            n.f1321a.getClass();
            dVar = new d(cls);
        }
        return dVar;
    }
}
