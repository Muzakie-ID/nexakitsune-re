package o2;

import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public final class r extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BlackBoxCore f3836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3838i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(BlackBoxCore blackBoxCore, String str, BoxActivity boxActivity, v2.e eVar) {
        super(eVar);
        this.f3836g = blackBoxCore;
        this.f3837h = str;
        this.f3838i = boxActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new r(this.f3836g, this.f3837h, this.f3838i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((r) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        int i4 = BoxActivity.f1094x;
        this.f3838i.getClass();
        return Boolean.valueOf(this.f3836g.isInstalled(this.f3837h, 0));
    }
}
