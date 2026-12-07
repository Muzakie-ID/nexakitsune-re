package androidx.lifecycle;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f496c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f497d;

    public d(h[] hVarArr) {
        this.f497d = hVarArr;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, l lVar) {
        int i4 = this.f496c;
        Object obj = this.f497d;
        switch (i4) {
            case 0:
                new HashMap();
                h[] hVarArr = (h[]) obj;
                if (hVarArr.length > 0) {
                    h hVar = hVarArr[0];
                    throw null;
                }
                if (hVarArr.length <= 0) {
                    return;
                }
                h hVar2 = hVarArr[0];
                throw null;
            case 1:
                if (lVar != l.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + lVar).toString());
                }
                uVar.h().b(this);
                o0 o0Var = (o0) obj;
                if (o0Var.f530b) {
                    return;
                }
                Bundle bundleA = o0Var.f529a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle = new Bundle();
                Bundle bundle2 = o0Var.f531c;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                if (bundleA != null) {
                    bundle.putAll(bundleA);
                }
                o0Var.f531c = bundle;
                o0Var.f530b = true;
                return;
            default:
                x.q(obj);
                throw null;
        }
    }

    public d(o0 o0Var) {
        this.f497d = o0Var;
    }
}
