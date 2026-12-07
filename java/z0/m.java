package z0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class m extends g2.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f5174f;

    public m(r rVar) {
        this.f5174f = rVar;
    }

    @Override // g2.j
    public final View j0(int i4) {
        r rVar = this.f5174f;
        View view = rVar.E;
        if (view != null) {
            return view.findViewById(i4);
        }
        throw new IllegalStateException("Fragment " + rVar + " does not have a view");
    }

    @Override // g2.j
    public final boolean n0() {
        return this.f5174f.E != null;
    }
}
