package o2;

import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BlackBoxCore f3644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f3647k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(BlackBoxCore blackBoxCore, String str, BoxActivity boxActivity, String str2, v2.e eVar) {
        super(eVar);
        this.f3644h = blackBoxCore;
        this.f3645i = str;
        this.f3646j = boxActivity;
        this.f3647k = str2;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new b0(this.f3644h, this.f3645i, this.f3646j, this.f3647k, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((b0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3643g;
        if (i4 == 0) {
            e2.a.m0(obj);
            int i5 = BoxActivity.f1094x;
            BoxActivity boxActivity = this.f3646j;
            boxActivity.getClass();
            this.f3644h.uninstallPackageAsUser(this.f3645i, 0);
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            a0 a0Var = new a0(boxActivity, this.f3647k, null);
            this.f3643g = 1;
            if (e2.a.o0(t0Var, a0Var, this) == aVar) {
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
