package k1;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0.f[] f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3193d;

    public l() {
        this.f3190a = null;
        this.f3192c = 0;
    }

    public d0.f[] getPathData() {
        return this.f3190a;
    }

    public String getPathName() {
        return this.f3191b;
    }

    public void setPathData(d0.f[] fVarArr) {
        if (!k3.p.b(this.f3190a, fVarArr)) {
            this.f3190a = k3.p.f(fVarArr);
            return;
        }
        d0.f[] fVarArr2 = this.f3190a;
        for (int i4 = 0; i4 < fVarArr.length; i4++) {
            fVarArr2[i4].f1218a = fVarArr[i4].f1218a;
            int i5 = 0;
            while (true) {
                float[] fArr = fVarArr[i4].f1219b;
                if (i5 < fArr.length) {
                    fVarArr2[i4].f1219b[i5] = fArr[i5];
                    i5++;
                }
            }
        }
    }

    public l(l lVar) {
        this.f3190a = null;
        this.f3192c = 0;
        this.f3191b = lVar.f3191b;
        this.f3193d = lVar.f3193d;
        this.f3190a = k3.p.f(lVar.f3190a);
    }
}
