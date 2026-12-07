package p3;

import java.util.concurrent.TimeUnit;
import k3.p;
import o3.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f4192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f4193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g2.e f4194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g2.e f4195h;

    static {
        String property;
        int i4 = r.f3954a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f4188a = property;
        f4189b = p.w("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i5 = r.f3954a;
        if (i5 < 2) {
            i5 = 2;
        }
        f4190c = p.x("kotlinx.coroutines.scheduler.core.pool.size", i5, 1, 0, 8);
        f4191d = p.x("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f4192e = TimeUnit.SECONDS.toNanos(p.w("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f4193f = f.f4183d;
        f4194g = new g2.e(0);
        f4195h = new g2.e(1);
    }
}
