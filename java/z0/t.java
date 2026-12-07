package z0;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class t implements b.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f5259a;

    public t(f.m mVar) {
        this.f5259a = mVar;
    }

    @Override // b.b
    public final void a() {
        v vVar = this.f5259a;
        u uVar = (u) vVar.f5269q.f1209a;
        uVar.f5265i.b(uVar, uVar, null);
        Bundle bundleA = vVar.f41e.f2010b.a("android:support:fragments");
        if (bundleA != null) {
            Parcelable parcelable = bundleA.getParcelable("android:support:fragments");
            u uVar2 = (u) vVar.f5269q.f1209a;
            if (!(uVar2 instanceof androidx.lifecycle.u0)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            uVar2.f5265i.O(parcelable);
        }
    }
}
