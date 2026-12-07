package o2;

import com.nexa_kitsune.DaftarProyekActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ DaftarProyekActivity f3720h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(DaftarProyekActivity daftarProyekActivity, v2.e eVar) {
        super(eVar);
        this.f3720h = daftarProyekActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new h0(this.f3720h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((h0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3719g;
        s2.g gVar = s2.g.f4412a;
        if (i4 != 0) {
            if (i4 == 1) {
                e2.a.m0(obj);
            }
            if (i4 == 2) {
                e2.a.m0(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e2.a.m0(obj);
        DaftarProyekActivity daftarProyekActivity = this.f3720h;
        if (!daftarProyekActivity.initRootWarmup()) {
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            f0 f0Var = new f0(daftarProyekActivity, null);
            this.f3719g = 1;
            return e2.a.o0(t0Var, f0Var, this) == aVar ? aVar : gVar;
        }
        String[] strArrScanTargets = daftarProyekActivity.scanTargets();
        ArrayList arrayList = daftarProyekActivity.f1115x;
        arrayList.clear();
        ArrayList arrayList2 = daftarProyekActivity.f1116y;
        arrayList2.clear();
        for (String str : strArrScanTargets) {
            if (j3.m.D0(str, "|", false)) {
                List listT0 = j3.m.T0(str, new String[]{"|"});
                arrayList2.add(listT0.get(0));
                arrayList.add(listT0.get(1));
            }
        }
        p3.d dVar2 = k3.v.f3437a;
        k3.t0 t0Var2 = o3.m.f3951a;
        g0 g0Var = new g0(daftarProyekActivity, null);
        this.f3719g = 2;
        return e2.a.o0(t0Var2, g0Var, this) == aVar ? aVar : gVar;
    }
}
