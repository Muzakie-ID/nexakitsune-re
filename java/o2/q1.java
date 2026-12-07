package o2;

import android.widget.Button;
import android.widget.Toast;
import com.nexa_kitsune.NexSyncActivity;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f3827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3.k f3828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3829i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(boolean z3, d3.k kVar, NexSyncActivity nexSyncActivity, v2.e eVar) {
        super(eVar);
        this.f3827g = z3;
        this.f3828h = kVar;
        this.f3829i = nexSyncActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new q1(this.f3827g, this.f3828h, this.f3829i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        q1 q1Var = (q1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        q1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        boolean z3 = this.f3827g;
        NexSyncActivity nexSyncActivity = this.f3829i;
        if (!z3) {
            Toast.makeText(nexSyncActivity, "Sync gagal", 0).show();
        } else if (this.f3828h.f1318c) {
            Toast.makeText(nexSyncActivity, "Sync sukses & draft mini dibersihkan", 1).show();
        } else {
            Toast.makeText(nexSyncActivity, "Sync sukses, tapi gagal hapus draft mini", 0).show();
        }
        Button button = nexSyncActivity.f1176y;
        if (button != null) {
            button.setEnabled(true);
            return s2.g.f4412a;
        }
        g2.j.K0("btnExecuteSync");
        throw null;
    }
}
