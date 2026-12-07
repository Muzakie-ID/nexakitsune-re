package k3;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f3431a;

    static {
        String property;
        s sVar;
        int i4 = o3.r.f3954a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null || !Boolean.parseBoolean(property)) {
            sVar = q.f3425k;
        } else {
            p3.d dVar = v.f3437a;
            v2.h hVar = o3.m.f3951a;
            l3.d dVar2 = ((l3.d) hVar).f3490h;
            sVar = !(hVar instanceof s) ? q.f3425k : (s) hVar;
        }
        f3431a = sVar;
    }
}
