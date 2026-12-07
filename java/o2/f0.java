package o2;

import android.widget.Toast;
import com.nexa_kitsune.DaftarProyekActivity;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ DaftarProyekActivity f3702g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(DaftarProyekActivity daftarProyekActivity, v2.e eVar) {
        super(eVar);
        this.f3702g = daftarProyekActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new f0(this.f3702g, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        f0 f0Var = (f0) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        f0Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        Toast.makeText(this.f3702g, "Akses Root Ditolak!", 1).show();
        return s2.g.f4412a;
    }
}
