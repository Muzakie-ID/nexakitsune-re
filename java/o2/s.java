package o2;

import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public final class s extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BlackBoxCore f3847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3849i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(BlackBoxCore blackBoxCore, String str, BoxActivity boxActivity, v2.e eVar) {
        super(eVar);
        this.f3847g = blackBoxCore;
        this.f3848h = str;
        this.f3849i = boxActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new s(this.f3847g, this.f3848h, this.f3849i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((s) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        int i4 = BoxActivity.f1094x;
        this.f3849i.getClass();
        return this.f3847g.installPackageAsUser(this.f3848h, 0);
    }
}
