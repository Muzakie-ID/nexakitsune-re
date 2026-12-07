package x2;

import v2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements v2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f4993c = new b();

    @Override // v2.e
    public final j d() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // v2.e
    public final void f(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
