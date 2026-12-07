package d;

import android.os.Build;
import android.os.Bundle;
import f1.n0;
import l0.q;
import l0.s;
import l0.t;
import z0.d1;
import z0.u;

/* JADX INFO: loaded from: classes.dex */
public class a implements n0, g0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1209a;

    public /* synthetic */ a(Object obj) {
        this.f1209a = obj;
    }

    public q a(int i4) {
        return null;
    }

    public q b(int i4) {
        return null;
    }

    @Override // g0.c
    public void c() {
        ((d1) this.f1209a).a();
    }

    public void d() {
        ((u) this.f1209a).f5265i.J();
    }

    public boolean e(int i4, int i5, Bundle bundle) {
        return false;
    }

    public a() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1209a = new t(this);
        } else {
            this.f1209a = new s(this);
        }
    }
}
