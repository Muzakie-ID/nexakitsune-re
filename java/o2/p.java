package o2;

import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public final class p extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BlackBoxCore f3800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f3803j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(BlackBoxCore blackBoxCore, String str, BoxActivity boxActivity, String str2, v2.e eVar) {
        super(eVar);
        this.f3800g = blackBoxCore;
        this.f3801h = str;
        this.f3802i = boxActivity;
        this.f3803j = str2;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new p(this.f3800g, this.f3801h, this.f3802i, this.f3803j, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        p pVar = (p) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        pVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        d3.k kVar = new d3.k();
        int i4 = BoxActivity.f1094x;
        BoxActivity boxActivity = this.f3802i;
        boxActivity.getClass();
        boolean zLaunchApk = this.f3800g.launchApk(this.f3801h, 0);
        kVar.f1318c = zLaunchApk;
        if (!zLaunchApk) {
            Toast.makeText(boxActivity, "Memperbaiki " + this.f3803j + "...", 0).show();
            e2.a.H(g2.j.P(boxActivity), k3.v.f3438b, new o(this.f3800g, this.f3801h, this.f3802i, kVar, this.f3803j, null), 2);
        }
        return s2.g.f4412a;
    }
}
