package p2;

import android.graphics.Bitmap;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f4044h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AmProjectActivity amProjectActivity, Bitmap bitmap, v2.e eVar) {
        super(eVar);
        this.f4043g = amProjectActivity;
        this.f4044h = bitmap;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new d0(this.f4043g, this.f4044h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        d0 d0Var = (d0) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        d0Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        m mVar = q0.f4124a;
        AmProjectActivity amProjectActivity = this.f4043g;
        String str = amProjectActivity.f1204w;
        if (str != null) {
            q0.z(amProjectActivity, str, this.f4044h);
            return s2.g.f4412a;
        }
        g2.j.K0("projectId");
        throw null;
    }
}
