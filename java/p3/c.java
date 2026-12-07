package p3;

import androidx.lifecycle.x;
import java.util.concurrent.Executor;
import k3.e0;
import k3.p;
import o3.r;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e0 implements Executor {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f4180e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k3.k f4181f;

    static {
        k kVar = k.f4196e;
        int i4 = r.f3954a;
        if (64 >= i4) {
            i4 = 64;
        }
        int iX = p.x("kotlinx.coroutines.io.parallelism", i4, 0, 0, 12);
        kVar.getClass();
        if (iX < 1) {
            throw new IllegalArgumentException(x.f("Expected positive parallelism level, but got ", iX).toString());
        }
        k3.k fVar = kVar;
        if (iX < j.f4191d) {
            if (iX < 1) {
                throw new IllegalArgumentException(x.f("Expected positive parallelism level, but got ", iX).toString());
            }
            fVar = new o3.f(kVar, iX);
        }
        f4181f = fVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // k3.k
    public final void d(v2.j jVar, Runnable runnable) {
        f4181f.d(jVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(v2.k.f4773c, runnable);
    }

    @Override // k3.k
    public final String toString() {
        return "Dispatchers.IO";
    }
}
