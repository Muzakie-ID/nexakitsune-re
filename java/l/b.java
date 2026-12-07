package l;

import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile b f3446g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f3447f = new d();

    public static b P0() {
        if (f3446g != null) {
            return f3446g;
        }
        synchronized (b.class) {
            try {
                if (f3446g == null) {
                    f3446g = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f3446g;
    }
}
