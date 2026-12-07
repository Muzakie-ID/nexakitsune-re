package o2;

import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;

/* JADX INFO: loaded from: classes.dex */
public final class q extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Throwable f3824h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(BoxActivity boxActivity, Throwable th, v2.e eVar) {
        super(eVar);
        this.f3823g = boxActivity;
        this.f3824h = th;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new q(this.f3823g, this.f3824h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        q qVar = (q) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        qVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        Toast.makeText(this.f3823g, "Error: " + this.f3824h.getMessage(), 1).show();
        return s2.g.f4412a;
    }
}
