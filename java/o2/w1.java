package o2;

import com.nexa_kitsune.NexSyncActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3893h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(NexSyncActivity nexSyncActivity, v2.e eVar) {
        super(eVar);
        this.f3893h = nexSyncActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new w1(this.f3893h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((w1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3892g;
        if (i4 == 0) {
            e2.a.m0(obj);
            NexSyncActivity nexSyncActivity = this.f3893h;
            String[] strArrScanSources = nexSyncActivity.scanSources();
            String[] strArrScanTargets = nexSyncActivity.scanTargets();
            ArrayList arrayList = nexSyncActivity.f1177z;
            arrayList.clear();
            ArrayList arrayList2 = nexSyncActivity.B;
            arrayList2.clear();
            ArrayList arrayList3 = nexSyncActivity.A;
            arrayList3.clear();
            ArrayList arrayList4 = nexSyncActivity.C;
            arrayList4.clear();
            for (String str : strArrScanSources) {
                if (j3.m.D0(str, "|", false)) {
                    List listT0 = j3.m.T0(str, new String[]{"|"});
                    arrayList2.add(listT0.get(0));
                    arrayList.add(listT0.get(1));
                }
            }
            for (String str2 : strArrScanTargets) {
                if (j3.m.D0(str2, "|", false)) {
                    List listT1 = j3.m.T0(str2, new String[]{"|"});
                    arrayList4.add(listT1.get(0));
                    arrayList3.add(listT1.get(1));
                }
            }
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            v1 v1Var = new v1(nexSyncActivity, null);
            this.f3892g = 1;
            if (e2.a.o0(t0Var, v1Var, this) == aVar) {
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
