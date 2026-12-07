package o2;

import android.widget.Toast;
import com.nexa_kitsune.DaftarProyekActivity;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ DaftarProyekActivity f3711g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(DaftarProyekActivity daftarProyekActivity, v2.e eVar) {
        super(eVar);
        this.f3711g = daftarProyekActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new g0(this.f3711g, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        g0 g0Var = (g0) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        g0Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        DaftarProyekActivity daftarProyekActivity = this.f3711g;
        j0 j0Var = daftarProyekActivity.f1117z;
        if (j0Var != null) {
            j0Var.notifyDataSetChanged();
        }
        if (daftarProyekActivity.f1116y.isEmpty()) {
            Toast.makeText(daftarProyekActivity, "Tidak ada draf ditemukan.", 0).show();
        }
        return s2.g.f4412a;
    }
}
