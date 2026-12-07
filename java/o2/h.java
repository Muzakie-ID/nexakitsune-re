package o2;

import android.widget.ListAdapter;
import android.widget.ListView;
import com.nexa_kitsune.AutoJJActivity;

/* JADX INFO: loaded from: classes.dex */
public final class h extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AutoJJActivity f3718g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AutoJJActivity autoJJActivity, v2.e eVar) {
        super(eVar);
        this.f3718g = autoJJActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new h(this.f3718g, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        h hVar = (h) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        hVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        AutoJJActivity autoJJActivity = this.f3718g;
        autoJJActivity.D = new g(autoJJActivity, autoJJActivity.A, 0);
        autoJJActivity.E = new g(autoJJActivity, autoJJActivity.A, 1);
        ListView listView = autoJJActivity.f1090w;
        if (listView == null) {
            g2.j.K0("listMaster");
            throw null;
        }
        listView.setAdapter((ListAdapter) autoJJActivity.D);
        ListView listView2 = autoJJActivity.f1091x;
        if (listView2 != null) {
            listView2.setAdapter((ListAdapter) autoJJActivity.E);
            return s2.g.f4412a;
        }
        g2.j.K0("listTarget");
        throw null;
    }
}
