package p2;

import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4050i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AmProjectActivity amProjectActivity, String str, v2.e eVar, boolean z3) {
        super(eVar);
        this.f4048g = amProjectActivity;
        this.f4049h = str;
        this.f4050i = z3;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new e0(this.f4048g, this.f4049h, eVar, this.f4050i);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((e0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        return AmProjectActivity.p(this.f4048g, this.f4049h, this.f4050i);
    }
}
