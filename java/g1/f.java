package g1;

import android.os.Bundle;
import androidx.lifecycle.l;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import g2.j;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f2010b = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2011c;

    public f(g gVar) {
        this.f2009a = gVar;
    }

    public final void a() {
        g gVar = this.f2009a;
        w wVarH = gVar.h();
        if (wVarH.f546d != m.f516d) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        wVarH.a(new a(gVar));
        final e eVar = this.f2010b;
        eVar.getClass();
        if (!(!eVar.f2006b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        wVarH.a(new s() { // from class: g1.b
            @Override // androidx.lifecycle.s
            public final void a(u uVar, l lVar) {
                j.q(eVar, "this$0");
            }
        });
        eVar.f2006b = true;
        this.f2011c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.f2011c) {
            a();
        }
        w wVarH = this.f2009a.h();
        if (!(!(wVarH.f546d.compareTo(m.f518f) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + wVarH.f546d).toString());
        }
        e eVar = this.f2010b;
        if (!eVar.f2006b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!eVar.f2008d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        eVar.f2007c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f2008d = true;
    }

    public final void c(Bundle bundle) {
        j.q(bundle, "outBundle");
        e eVar = this.f2010b;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f2007c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        m.g gVar = eVar.f2005a;
        gVar.getClass();
        m.d dVar = new m.d(gVar);
        gVar.f3504e.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
