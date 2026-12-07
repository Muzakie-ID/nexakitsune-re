package w0;

import g2.e;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f4949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4951d;

    public c() {
        if (e.f2015b == null) {
            e.f2015b = new e();
        }
    }

    public final int a(int i4) {
        if (i4 < this.f4951d) {
            return this.f4949b.getShort(this.f4950c + i4);
        }
        return 0;
    }
}
