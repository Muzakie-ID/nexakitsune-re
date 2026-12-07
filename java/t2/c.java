package t2;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f4559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4561e;

    public c(d dVar, int i4, int i5) {
        g2.j.q(dVar, "list");
        this.f4559c = dVar;
        this.f4560d = i4;
        int iA = dVar.a();
        if (i4 < 0 || i5 > iA) {
            throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + iA);
        }
        if (i4 <= i5) {
            this.f4561e = i5 - i4;
            return;
        }
        throw new IllegalArgumentException("fromIndex: " + i4 + " > toIndex: " + i5);
    }

    @Override // t2.a
    public final int a() {
        return this.f4561e;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int i5 = this.f4561e;
        if (i4 >= 0 && i4 < i5) {
            return this.f4559c.get(this.f4560d + i4);
        }
        throw new IndexOutOfBoundsException("index: " + i4 + ", size: " + i5);
    }
}
