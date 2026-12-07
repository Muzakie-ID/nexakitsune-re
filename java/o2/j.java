package o2;

import com.nexa_kitsune.AutoJJActivity;

/* JADX INFO: loaded from: classes.dex */
public final class j extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AutoJJActivity f3737h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AutoJJActivity autoJJActivity, v2.e eVar) {
        super(eVar);
        this.f3737h = autoJJActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new j(this.f3737h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((j) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) throws Throwable {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3736g;
        s2.g gVar = s2.g.f4412a;
        if (i4 == 0) {
            e2.a.m0(obj);
            this.f3736g = 1;
            int i5 = AutoJJActivity.F;
            AutoJJActivity autoJJActivity = this.f3737h;
            autoJJActivity.getClass();
            Object objO0 = e2.a.o0(k3.v.f3438b, new i(autoJJActivity, null), this);
            if (objO0 != aVar) {
                objO0 = gVar;
            }
            if (objO0 == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        return gVar;
    }
}
