package o2;

import com.nexa_kitsune.AutoJJActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AutoJJActivity f3726h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AutoJJActivity autoJJActivity, v2.e eVar) {
        super(eVar);
        this.f3726h = autoJJActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new i(this.f3726h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((i) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3725g;
        if (i4 == 0) {
            e2.a.m0(obj);
            AutoJJActivity autoJJActivity = this.f3726h;
            String[] strArrScanTargets = autoJJActivity.scanTargets();
            ArrayList arrayList = autoJJActivity.f1093z;
            arrayList.clear();
            ArrayList arrayList2 = autoJJActivity.A;
            arrayList2.clear();
            for (String str : strArrScanTargets) {
                if (j3.m.D0(str, "|", false)) {
                    List listT0 = j3.m.T0(str, new String[]{"|"});
                    arrayList2.add(listT0.get(0));
                    arrayList.add(listT0.get(1));
                }
            }
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            h hVar = new h(autoJJActivity, null);
            this.f3725g = 1;
            if (e2.a.o0(t0Var, hVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        return s2.g.f4412a;
    }
}
