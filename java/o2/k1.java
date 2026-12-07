package o2;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f3754g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(Context context, v2.e eVar) {
        super(eVar);
        this.f3754g = context;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new k1(this.f3754g, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        k1 k1Var = (k1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        k1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        Toast.makeText(this.f3754g, "Gagal memodifikasi file!", 0).show();
        return s2.g.f4412a;
    }
}
