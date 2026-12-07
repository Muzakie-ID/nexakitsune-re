package o2;

import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.pm.InstallResult;

/* JADX INFO: loaded from: classes.dex */
public final class o extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BlackBoxCore f3787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d3.k f3790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f3791l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(BlackBoxCore blackBoxCore, String str, BoxActivity boxActivity, d3.k kVar, String str2, v2.e eVar) {
        super(eVar);
        this.f3787h = blackBoxCore;
        this.f3788i = str;
        this.f3789j = boxActivity;
        this.f3790k = kVar;
        this.f3791l = str2;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new o(this.f3787h, this.f3788i, this.f3789j, this.f3790k, this.f3791l, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((o) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3786g;
        if (i4 == 0) {
            e2.a.m0(obj);
            int i5 = BoxActivity.f1094x;
            this.f3789j.getClass();
            BlackBoxCore blackBoxCore = this.f3787h;
            String str = this.f3788i;
            blackBoxCore.stopPackage(str, 0);
            InstallResult installResultInstallPackageAsUser = blackBoxCore.installPackageAsUser(str, 0);
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            n nVar = new n(installResultInstallPackageAsUser, this.f3790k, this.f3787h, this.f3788i, this.f3789j, this.f3791l, null);
            this.f3786g = 1;
            if (e2.a.o0(t0Var, nVar, this) == aVar) {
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
