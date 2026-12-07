package z0;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class s implements g1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f5256a;

    public s(f.m mVar) {
        this.f5256a = mVar;
    }

    @Override // g1.d
    public final Bundle a() {
        v vVar;
        Bundle bundle = new Bundle();
        do {
            vVar = this.f5256a;
        } while (v.m(((u) vVar.f5269q.f1209a).f5265i));
        vVar.f5270r.e(androidx.lifecycle.l.ON_STOP);
        k0 k0VarP = ((u) vVar.f5269q.f1209a).f5265i.P();
        if (k0VarP != null) {
            bundle.putParcelable("android:support:fragments", k0VarP);
        }
        return bundle;
    }
}
