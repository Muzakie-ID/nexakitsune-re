package o2;

import com.nexa_kitsune.DraftCleaner;
import com.nexa_kitsune.RootEngine;
import com.nexa_kitsune.TimeLineActivity;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ TimeLineActivity f3799j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(String str, String str2, TimeLineActivity timeLineActivity, v2.e eVar) {
        super(eVar);
        this.f3797h = str;
        this.f3798i = str2;
        this.f3799j = timeLineActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new o2(this.f3797h, this.f3798i, this.f3799j, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((o2) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3796g;
        if (i4 == 0) {
            e2.a.m0(obj);
            int i5 = RootEngine.f1178a;
            String str = this.f3797h;
            g2.j.q(str, "pathAsal");
            String str2 = this.f3798i;
            g2.j.q(str2, "pathTujuan");
            boolean zNativeCopyFileDenganRoot = RootEngine.nativeCopyFileDenganRoot(str, str2);
            d3.k kVar = new d3.k();
            if (zNativeCopyFileDenganRoot) {
                kVar.f1318c = DraftCleaner.f1118a.bersihkanDraftNative();
            }
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            n2 n2Var = new n2(zNativeCopyFileDenganRoot, kVar, this.f3799j, null);
            this.f3796g = 1;
            if (e2.a.o0(t0Var, n2Var, this) == aVar) {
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
