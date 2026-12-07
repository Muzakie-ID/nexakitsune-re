package p3;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f4182f = new d(j.f4190c, j.f4191d, j.f4192e, j.f4188a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // k3.k
    public final String toString() {
        return "Dispatchers.Default";
    }
}
