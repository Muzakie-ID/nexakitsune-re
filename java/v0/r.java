package v0;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4729a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f4730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w f4731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f4732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4734f;

    public r(w wVar) {
        this.f4730b = wVar;
        this.f4731c = wVar;
    }

    public final int a(int i4) {
        SparseArray sparseArray = this.f4731c.f4750a;
        w wVar = sparseArray == null ? null : (w) sparseArray.get(i4);
        int i5 = 1;
        int i6 = 2;
        if (this.f4729a == 2) {
            if (wVar != null) {
                this.f4731c = wVar;
                this.f4734f++;
            } else if (i4 == 65038) {
                b();
            } else if (i4 != 65039) {
                w wVar2 = this.f4731c;
                if (wVar2.f4751b != null) {
                    i6 = 3;
                    if (this.f4734f != 1) {
                        this.f4732d = wVar2;
                        b();
                    } else if (c()) {
                        this.f4732d = this.f4731c;
                        b();
                    } else {
                        b();
                    }
                } else {
                    b();
                }
            }
            i5 = i6;
        } else if (wVar == null) {
            b();
        } else {
            this.f4729a = 2;
            this.f4731c = wVar;
            this.f4734f = 1;
            i5 = i6;
        }
        this.f4733e = i4;
        return i5;
    }

    public final void b() {
        this.f4729a = 1;
        this.f4731c = this.f4730b;
        this.f4734f = 0;
    }

    public final boolean c() {
        w0.a aVarC = this.f4731c.f4751b.c();
        int iA = aVarC.a(6);
        return !(iA == 0 || aVarC.f4949b.get(iA + aVarC.f4948a) == 0) || this.f4733e == 65039;
    }
}
