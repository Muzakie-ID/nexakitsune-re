package k3;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final q f3425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f3426l;

    static {
        Long l4;
        q qVar = new q();
        f3425k = qVar;
        qVar.f3369e = 1 + qVar.f3369e;
        qVar.f3370f = true;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l4 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l4 = 1000L;
        }
        f3426l = timeUnit.toNanos(l4.longValue());
    }

    @Override // k3.c0, k3.s
    public final w c(long j4, Runnable runnable, v2.j jVar) {
        long j5 = 0;
        if (j4 > 0) {
            j5 = j4 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j4;
        }
        if (j5 >= 4611686018427387903L) {
            return v0.f3439c;
        }
        long jNanoTime = System.nanoTime();
        z zVar = new z(runnable, j5 + jNanoTime);
        r(jNanoTime, zVar);
        return zVar;
    }

    @Override // k3.d0
    public final Thread j() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // k3.d0
    public final void l(long j4, a0 a0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // k3.c0, k3.d0
    public final void m() {
        debugStatus = 4;
        super.m();
    }

    @Override // k3.c0
    public final void n(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1.f3360a.set(this);
        try {
            synchronized (this) {
                int i4 = debugStatus;
                if (i4 != 2 && i4 != 3) {
                    debugStatus = 1;
                    notifyAll();
                    long j4 = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long jQ = q();
                        if (jQ == Long.MAX_VALUE) {
                            long jNanoTime = System.nanoTime();
                            if (j4 == Long.MAX_VALUE) {
                                j4 = f3426l + jNanoTime;
                            }
                            long j5 = j4 - jNanoTime;
                            if (j5 <= 0) {
                                _thread = null;
                                s();
                                if (p()) {
                                    return;
                                }
                                j();
                                return;
                            }
                            if (jQ > j5) {
                                jQ = j5;
                            }
                        } else {
                            j4 = Long.MAX_VALUE;
                        }
                        if (jQ > 0) {
                            int i5 = debugStatus;
                            if (i5 == 2 || i5 == 3) {
                                break;
                                break;
                            }
                            LockSupport.parkNanos(this, jQ);
                        }
                    }
                    _thread = null;
                    s();
                    if (p()) {
                        return;
                    }
                    j();
                    return;
                }
                _thread = null;
                s();
                if (p()) {
                    return;
                }
                j();
            }
        } catch (Throwable th) {
            _thread = null;
            s();
            if (!p()) {
                j();
            }
            throw th;
        }
    }

    public final synchronized void s() {
        int i4 = debugStatus;
        if (i4 == 2 || i4 == 3) {
            debugStatus = 3;
            c0.f3364h.set(this, null);
            c0.f3365i.set(this, null);
            notifyAll();
        }
    }
}
