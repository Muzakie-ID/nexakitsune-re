package r;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4302c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4306g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4313n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4303d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4304e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4305f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4307h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f4308i = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f4309j = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c[] f4310k = new c[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4311l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4312m = 0;

    public i(int i4) {
        this.f4313n = i4;
    }

    public final void a(c cVar) {
        int i4 = 0;
        while (true) {
            int i5 = this.f4311l;
            if (i4 >= i5) {
                c[] cVarArr = this.f4310k;
                if (i5 >= cVarArr.length) {
                    this.f4310k = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                }
                c[] cVarArr2 = this.f4310k;
                int i6 = this.f4311l;
                cVarArr2[i6] = cVar;
                this.f4311l = i6 + 1;
                return;
            }
            if (this.f4310k[i4] == cVar) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void b(c cVar) {
        int i4 = this.f4311l;
        int i5 = 0;
        while (i5 < i4) {
            if (this.f4310k[i5] == cVar) {
                while (i5 < i4 - 1) {
                    c[] cVarArr = this.f4310k;
                    int i6 = i5 + 1;
                    cVarArr[i5] = cVarArr[i6];
                    i5 = i6;
                }
                this.f4311l--;
                return;
            }
            i5++;
        }
    }

    public final void c() {
        this.f4313n = 5;
        this.f4305f = 0;
        this.f4303d = -1;
        this.f4304e = -1;
        this.f4306g = 0.0f;
        this.f4307h = false;
        int i4 = this.f4311l;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f4310k[i5] = null;
        }
        this.f4311l = 0;
        this.f4312m = 0;
        this.f4302c = false;
        Arrays.fill(this.f4309j, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f4303d - ((i) obj).f4303d;
    }

    public final void d(d dVar, float f4) {
        this.f4306g = f4;
        this.f4307h = true;
        int i4 = this.f4311l;
        this.f4304e = -1;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f4310k[i5].h(dVar, this, false);
        }
        this.f4311l = 0;
    }

    public final void e(d dVar, c cVar) {
        int i4 = this.f4311l;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f4310k[i5].i(dVar, cVar, false);
        }
        this.f4311l = 0;
    }

    public final String toString() {
        return "" + this.f4303d;
    }
}
