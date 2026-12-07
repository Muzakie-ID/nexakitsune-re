package v0;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f4750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f4751b;

    public w(int i4) {
        this.f4750a = new SparseArray(i4);
    }

    public final void a(q qVar, int i4, int i5) {
        int iA = qVar.a(i4);
        SparseArray sparseArray = this.f4750a;
        w wVar = sparseArray == null ? null : (w) sparseArray.get(iA);
        if (wVar == null) {
            wVar = new w(1);
            sparseArray.put(qVar.a(i4), wVar);
        }
        if (i5 > i4) {
            wVar.a(qVar, i4 + 1, i5);
        } else {
            wVar.f4751b = qVar;
        }
    }
}
