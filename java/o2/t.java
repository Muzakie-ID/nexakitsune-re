package o2;

import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.location.BCell;
import top.niunaijun.blackbox.entity.pm.InstallResult;

/* JADX INFO: loaded from: classes.dex */
public final class t extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BlackBoxCore f3858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f3861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f3862k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(BoxActivity boxActivity, String str, String str2, v2.e eVar) {
        super(eVar);
        this.f3860i = boxActivity;
        this.f3861j = str;
        this.f3862k = str2;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new t(this.f3860i, this.f3861j, this.f3862k, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((t) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:10:0x0023, B:13:0x002a, B:37:0x008b, B:39:0x008f, B:42:0x0094, B:43:0x009a, B:46:0x00b7, B:16:0x0030, B:34:0x0078, B:19:0x0036, B:25:0x0054, B:27:0x0058, B:31:0x0061, B:22:0x003d), top: B:54:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x008f A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:10:0x0023, B:13:0x002a, B:37:0x008b, B:39:0x008f, B:42:0x0094, B:43:0x009a, B:46:0x00b7, B:16:0x0030, B:34:0x0078, B:19:0x0036, B:25:0x0054, B:27:0x0058, B:31:0x0061, B:22:0x003d), top: B:54:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e2 A[RETURN] */
    @Override // x2.a
    public final Object h(Object obj) {
        BlackBoxCore blackBoxCore;
        Boolean bool;
        k3.t0 t0Var;
        l lVar;
        k3.t0 t0Var2;
        p pVar;
        InstallResult installResult;
        k3.t0 t0Var3;
        m mVar;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3859h;
        s2.g gVar = s2.g.f4412a;
        String str = this.f3861j;
        BoxActivity boxActivity = this.f3860i;
        try {
            switch (i4) {
                case 0:
                    e2.a.m0(obj);
                    blackBoxCore = BlackBoxCore.get();
                    r rVar = new r(blackBoxCore, str, boxActivity, null);
                    this.f3858g = blackBoxCore;
                    this.f3859h = 1;
                    obj = k3.p.z(4000L, rVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    bool = (Boolean) obj;
                    if (bool != null) {
                        if (!bool.booleanValue()) {
                        }
                        BlackBoxCore blackBoxCore2 = blackBoxCore;
                        p3.d dVar = k3.v.f3437a;
                        t0Var2 = o3.m.f3951a;
                        pVar = new p(blackBoxCore2, this.f3861j, this.f3860i, this.f3862k, null);
                        this.f3858g = null;
                        this.f3859h = 5;
                        if (e2.a.o0(t0Var2, pVar, this) == aVar) {
                            return aVar;
                        }
                        return gVar;
                    }
                    p3.d dVar2 = k3.v.f3437a;
                    t0Var = o3.m.f3951a;
                    lVar = new l(boxActivity, this.f3862k, null);
                    this.f3858g = blackBoxCore;
                    this.f3859h = 2;
                    if (e2.a.o0(t0Var, lVar, this) == aVar) {
                        return aVar;
                    }
                    s sVar = new s(blackBoxCore, str, boxActivity, null);
                    this.f3858g = blackBoxCore;
                    this.f3859h = 3;
                    obj = k3.p.z(25000L, sVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    installResult = (InstallResult) obj;
                    if (installResult != null && installResult.success) {
                        int i5 = BoxActivity.f1094x;
                        boxActivity.r();
                        BlackBoxCore blackBoxCore3 = blackBoxCore;
                        p3.d dVar3 = k3.v.f3437a;
                        t0Var2 = o3.m.f3951a;
                        pVar = new p(blackBoxCore3, this.f3861j, this.f3860i, this.f3862k, null);
                        this.f3858g = null;
                        this.f3859h = 5;
                        if (e2.a.o0(t0Var2, pVar, this) == aVar) {
                            return aVar;
                        }
                        return gVar;
                    }
                    p3.d dVar4 = k3.v.f3437a;
                    t0Var3 = o3.m.f3951a;
                    mVar = new m(boxActivity, installResult, null);
                    this.f3858g = null;
                    this.f3859h = 4;
                    if (e2.a.o0(t0Var3, mVar, this) == aVar) {
                        return aVar;
                    }
                    return gVar;
                case 1:
                    blackBoxCore = this.f3858g;
                    e2.a.m0(obj);
                    bool = (Boolean) obj;
                    if (bool != null) {
                        if (!bool.booleanValue()) {
                        }
                        BlackBoxCore blackBoxCore4 = blackBoxCore;
                        p3.d dVar5 = k3.v.f3437a;
                        t0Var2 = o3.m.f3951a;
                        pVar = new p(blackBoxCore4, this.f3861j, this.f3860i, this.f3862k, null);
                        this.f3858g = null;
                        this.f3859h = 5;
                        if (e2.a.o0(t0Var2, pVar, this) == aVar) {
                            return aVar;
                        }
                        return gVar;
                    }
                    p3.d dVar6 = k3.v.f3437a;
                    t0Var = o3.m.f3951a;
                    lVar = new l(boxActivity, this.f3862k, null);
                    this.f3858g = blackBoxCore;
                    this.f3859h = 2;
                    if (e2.a.o0(t0Var, lVar, this) == aVar) {
                        return aVar;
                    }
                    s sVar2 = new s(blackBoxCore, str, boxActivity, null);
                    this.f3858g = blackBoxCore;
                    this.f3859h = 3;
                    obj = k3.p.z(25000L, sVar2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    installResult = (InstallResult) obj;
                    if (installResult != null) {
                        int i6 = BoxActivity.f1094x;
                        boxActivity.r();
                        BlackBoxCore blackBoxCore5 = blackBoxCore;
                        p3.d dVar7 = k3.v.f3437a;
                        t0Var2 = o3.m.f3951a;
                        pVar = new p(blackBoxCore5, this.f3861j, this.f3860i, this.f3862k, null);
                        this.f3858g = null;
                        this.f3859h = 5;
                        if (e2.a.o0(t0Var2, pVar, this) == aVar) {
                            return aVar;
                        }
                        return gVar;
                    }
                    p3.d dVar8 = k3.v.f3437a;
                    t0Var3 = o3.m.f3951a;
                    mVar = new m(boxActivity, installResult, null);
                    this.f3858g = null;
                    this.f3859h = 4;
                    if (e2.a.o0(t0Var3, mVar, this) == aVar) {
                        return aVar;
                    }
                    return gVar;
                case 2:
                    blackBoxCore = this.f3858g;
                    e2.a.m0(obj);
                    s sVar3 = new s(blackBoxCore, str, boxActivity, null);
                    this.f3858g = blackBoxCore;
                    this.f3859h = 3;
                    obj = k3.p.z(25000L, sVar3, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    installResult = (InstallResult) obj;
                    if (installResult != null) {
                        int i7 = BoxActivity.f1094x;
                        boxActivity.r();
                        BlackBoxCore blackBoxCore6 = blackBoxCore;
                        p3.d dVar9 = k3.v.f3437a;
                        t0Var2 = o3.m.f3951a;
                        pVar = new p(blackBoxCore6, this.f3861j, this.f3860i, this.f3862k, null);
                        this.f3858g = null;
                        this.f3859h = 5;
                        if (e2.a.o0(t0Var2, pVar, this) == aVar) {
                            return aVar;
                        }
                        return gVar;
                    }
                    p3.d dVar10 = k3.v.f3437a;
                    t0Var3 = o3.m.f3951a;
                    mVar = new m(boxActivity, installResult, null);
                    this.f3858g = null;
                    this.f3859h = 4;
                    if (e2.a.o0(t0Var3, mVar, this) == aVar) {
                        return aVar;
                    }
                    return gVar;
                case 3:
                    blackBoxCore = this.f3858g;
                    e2.a.m0(obj);
                    installResult = (InstallResult) obj;
                    if (installResult != null) {
                        int i8 = BoxActivity.f1094x;
                        boxActivity.r();
                        BlackBoxCore blackBoxCore7 = blackBoxCore;
                        p3.d dVar11 = k3.v.f3437a;
                        t0Var2 = o3.m.f3951a;
                        pVar = new p(blackBoxCore7, this.f3861j, this.f3860i, this.f3862k, null);
                        this.f3858g = null;
                        this.f3859h = 5;
                        if (e2.a.o0(t0Var2, pVar, this) == aVar) {
                            return aVar;
                        }
                        return gVar;
                    }
                    p3.d dVar12 = k3.v.f3437a;
                    t0Var3 = o3.m.f3951a;
                    mVar = new m(boxActivity, installResult, null);
                    this.f3858g = null;
                    this.f3859h = 4;
                    if (e2.a.o0(t0Var3, mVar, this) == aVar) {
                        return aVar;
                    }
                    return gVar;
                case 4:
                    e2.a.m0(obj);
                    return gVar;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    e2.a.m0(obj);
                    return gVar;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    e2.a.m0(obj);
                    return gVar;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            p3.d dVar13 = k3.v.f3437a;
            k3.t0 t0Var4 = o3.m.f3951a;
            q qVar = new q(boxActivity, th, null);
            this.f3858g = null;
            this.f3859h = 6;
            if (e2.a.o0(t0Var4, qVar, this) == aVar) {
                return aVar;
            }
        }
    }
}
