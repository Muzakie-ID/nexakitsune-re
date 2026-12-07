package o2;

import android.widget.Toast;
import com.nexa_kitsune.TimeLineActivity;

/* JADX INFO: loaded from: classes.dex */
public final class n2 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f3783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3.k f3784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TimeLineActivity f3785i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(boolean z3, d3.k kVar, TimeLineActivity timeLineActivity, v2.e eVar) {
        super(eVar);
        this.f3783g = z3;
        this.f3784h = kVar;
        this.f3785i = timeLineActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new n2(this.f3783g, this.f3784h, this.f3785i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        n2 n2Var = (n2) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        n2Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        boolean z3 = this.f3783g;
        TimeLineActivity timeLineActivity = this.f3785i;
        if (!z3) {
            Toast.makeText(timeLineActivity, "Gagal menyimpan. Cek izin Root!", 1).show();
        } else if (this.f3784h.f1318c) {
            Toast.makeText(timeLineActivity, "Tersimpan & Draft mini dibersihkan!", 0).show();
        } else {
            Toast.makeText(timeLineActivity, "Tersimpan, namun gagal hapus draft mini.", 1).show();
        }
        return s2.g.f4412a;
    }
}
