package c1;

import androidx.lifecycle.q0;
import androidx.lifecycle.x;
import g2.e;
import p.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f755d = new e(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f756c = new l();

    @Override // androidx.lifecycle.q0
    public final void a() {
        l lVar = this.f756c;
        int i4 = lVar.f4010e;
        if (i4 > 0) {
            x.q(lVar.f4009d[0]);
            throw null;
        }
        Object[] objArr = lVar.f4009d;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        lVar.f4010e = 0;
    }
}
