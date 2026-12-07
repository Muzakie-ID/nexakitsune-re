package f1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1581a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f1582b;

    public final void a(int i4) {
        if (i4 < 64) {
            this.f1581a &= ~(1 << i4);
            return;
        }
        c cVar = this.f1582b;
        if (cVar != null) {
            cVar.a(i4 - 64);
        }
    }

    public final int b(int i4) {
        c cVar = this.f1582b;
        if (cVar == null) {
            return i4 >= 64 ? Long.bitCount(this.f1581a) : Long.bitCount(this.f1581a & ((1 << i4) - 1));
        }
        if (i4 < 64) {
            return Long.bitCount(this.f1581a & ((1 << i4) - 1));
        }
        return Long.bitCount(this.f1581a) + cVar.b(i4 - 64);
    }

    public final void c() {
        if (this.f1582b == null) {
            this.f1582b = new c();
        }
    }

    public final boolean d(int i4) {
        if (i4 < 64) {
            return (this.f1581a & (1 << i4)) != 0;
        }
        c();
        return this.f1582b.d(i4 - 64);
    }

    public final void e(int i4, boolean z3) {
        if (i4 >= 64) {
            c();
            this.f1582b.e(i4 - 64, z3);
            return;
        }
        long j4 = this.f1581a;
        boolean z4 = (Long.MIN_VALUE & j4) != 0;
        long j5 = (1 << i4) - 1;
        this.f1581a = ((j4 & (~j5)) << 1) | (j4 & j5);
        if (z3) {
            h(i4);
        } else {
            a(i4);
        }
        if (z4 || this.f1582b != null) {
            c();
            this.f1582b.e(0, z4);
        }
    }

    public final boolean f(int i4) {
        if (i4 >= 64) {
            c();
            return this.f1582b.f(i4 - 64);
        }
        long j4 = 1 << i4;
        long j5 = this.f1581a;
        boolean z3 = (j5 & j4) != 0;
        long j6 = j5 & (~j4);
        this.f1581a = j6;
        long j7 = j4 - 1;
        this.f1581a = (j6 & j7) | Long.rotateRight((~j7) & j6, 1);
        c cVar = this.f1582b;
        if (cVar != null) {
            if (cVar.d(0)) {
                h(63);
            }
            this.f1582b.f(0);
        }
        return z3;
    }

    public final void g() {
        this.f1581a = 0L;
        c cVar = this.f1582b;
        if (cVar != null) {
            cVar.g();
        }
    }

    public final void h(int i4) {
        if (i4 < 64) {
            this.f1581a |= 1 << i4;
        } else {
            c();
            this.f1582b.h(i4 - 64);
        }
    }

    public final String toString() {
        if (this.f1582b == null) {
            return Long.toBinaryString(this.f1581a);
        }
        return this.f1582b.toString() + "xx" + Long.toBinaryString(this.f1581a);
    }
}
