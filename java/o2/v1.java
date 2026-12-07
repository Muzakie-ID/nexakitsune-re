package o2;

import android.widget.ListAdapter;
import android.widget.ListView;
import com.nexa_kitsune.NexSyncActivity;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(NexSyncActivity nexSyncActivity, v2.e eVar) {
        super(eVar);
        this.f3887g = nexSyncActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new v1(this.f3887g, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        v1 v1Var = (v1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        v1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        NexSyncActivity nexSyncActivity = this.f3887g;
        nexSyncActivity.F = new u1(nexSyncActivity, nexSyncActivity.B, 0);
        nexSyncActivity.G = new u1(nexSyncActivity, nexSyncActivity.C, 1);
        ListView listView = nexSyncActivity.f1174w;
        if (listView == null) {
            g2.j.K0("listSumber");
            throw null;
        }
        listView.setAdapter((ListAdapter) nexSyncActivity.F);
        ListView listView2 = nexSyncActivity.f1175x;
        if (listView2 != null) {
            listView2.setAdapter((ListAdapter) nexSyncActivity.G);
            return s2.g.f4412a;
        }
        g2.j.K0("listTarget");
        throw null;
    }
}
