package f1;

import android.util.SparseArray;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f1560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f1562c;

    public final z0 a(int i4) {
        SparseArray sparseArray = this.f1560a;
        z0 z0Var = (z0) sparseArray.get(i4);
        if (z0Var != null) {
            return z0Var;
        }
        z0 z0Var2 = new z0();
        sparseArray.put(i4, z0Var2);
        return z0Var2;
    }
}
