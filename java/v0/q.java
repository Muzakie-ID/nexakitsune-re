package v0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f4725d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.h f4727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f4728c = 0;

    public q(i.h hVar, int i4) {
        this.f4727b = hVar;
        this.f4726a = i4;
    }

    public final int a(int i4) {
        w0.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarC.f4949b;
        int i5 = iA + aVarC.f4948a;
        return byteBuffer.getInt((i4 * 4) + byteBuffer.getInt(i5) + i5 + 4);
    }

    public final int b() {
        w0.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i4 = iA + aVarC.f4948a;
        return aVarC.f4949b.getInt(aVarC.f4949b.getInt(i4) + i4);
    }

    public final w0.a c() {
        ThreadLocal threadLocal = f4725d;
        w0.a aVar = (w0.a) threadLocal.get();
        if (aVar == null) {
            aVar = new w0.a();
            threadLocal.set(aVar);
        }
        w0.b bVar = (w0.b) this.f4727b.f2199a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.f4948a;
            int i5 = (this.f4726a * 4) + bVar.f4949b.getInt(i4) + i4 + 4;
            int i6 = bVar.f4949b.getInt(i5) + i5;
            ByteBuffer byteBuffer = bVar.f4949b;
            aVar.f4949b = byteBuffer;
            if (byteBuffer != null) {
                aVar.f4948a = i6;
                int i7 = i6 - byteBuffer.getInt(i6);
                aVar.f4950c = i7;
                aVar.f4951d = aVar.f4949b.getShort(i7);
            } else {
                aVar.f4948a = 0;
                aVar.f4950c = 0;
                aVar.f4951d = 0;
            }
        }
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        w0.a aVarC = c();
        int iA = aVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? aVarC.f4949b.getInt(iA + aVarC.f4948a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i4 = 0; i4 < iB; i4++) {
            sb.append(Integer.toHexString(a(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
