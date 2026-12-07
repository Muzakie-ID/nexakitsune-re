package o2;

import android.widget.Toast;
import com.nexa_kitsune.HomeActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f3914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f3915h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(HomeActivity homeActivity, List list, v2.e eVar) {
        super(eVar);
        this.f3914g = homeActivity;
        this.f3915h = list;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new z0(this.f3914g, this.f3915h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        z0 z0Var = (z0) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        z0Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        Toast.makeText(this.f3914g, this.f3915h.size() + " media berhasil disinkronkan", 0).show();
        return s2.g.f4412a;
    }
}
