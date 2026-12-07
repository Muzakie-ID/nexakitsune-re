package z0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5119b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j0 f5120c;

    public i0(j0 j0Var, int i4) {
        this.f5120c = j0Var;
        this.f5118a = i4;
    }

    @Override // z0.h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        j0 j0Var = this.f5120c;
        r rVar = j0Var.f5140s;
        int i4 = this.f5118a;
        if (rVar == null || i4 >= 0 || !rVar.g().K()) {
            return j0Var.L(arrayList, arrayList2, i4, this.f5119b);
        }
        return false;
    }
}
