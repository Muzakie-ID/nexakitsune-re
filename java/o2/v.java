package o2;

import com.nexa_kitsune.BoxActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f3884h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(BoxActivity boxActivity, List list, v2.e eVar) {
        super(eVar);
        this.f3883g = boxActivity;
        this.f3884h = list;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new v(this.f3883g, this.f3884h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        v vVar = (v) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        vVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        c1 c1Var = this.f3883g.f1095w;
        if (c1Var == null) {
            g2.j.K0("adapter");
            throw null;
        }
        List list = this.f3884h;
        g2.j.q(list, "newItems");
        List list2 = c1Var.f3664d;
        list2.clear();
        list2.addAll(list);
        c1Var.c();
        return s2.g.f4412a;
    }
}
