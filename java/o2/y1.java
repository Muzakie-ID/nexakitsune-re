package o2;

import com.nexa_kitsune.NexSyncActivity;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3911h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(NexSyncActivity nexSyncActivity, v2.e eVar) {
        super(eVar);
        this.f3911h = nexSyncActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new y1(this.f3911h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((y1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3910g;
        if (i4 == 0) {
            e2.a.m0(obj);
            NexSyncActivity nexSyncActivity = this.f3911h;
            boolean zInitRootWarmup = nexSyncActivity.initRootWarmup();
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            x1 x1Var = new x1(zInitRootWarmup, nexSyncActivity, null);
            this.f3910g = 1;
            if (e2.a.o0(t0Var, x1Var, this) == aVar) {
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
