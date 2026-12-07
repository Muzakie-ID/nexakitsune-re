package o2;

import android.widget.Button;
import android.widget.Toast;
import com.nexa_kitsune.NexSyncActivity;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Exception f3844h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(NexSyncActivity nexSyncActivity, Exception exc, v2.e eVar) {
        super(eVar);
        this.f3843g = nexSyncActivity;
        this.f3844h = exc;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new r1(this.f3843g, this.f3844h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        r1 r1Var = (r1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        r1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        String str = "Error sistem: " + this.f3844h.getMessage();
        NexSyncActivity nexSyncActivity = this.f3843g;
        Toast.makeText(nexSyncActivity, str, 0).show();
        Button button = nexSyncActivity.f1176y;
        if (button != null) {
            button.setEnabled(true);
            return s2.g.f4412a;
        }
        g2.j.K0("btnExecuteSync");
        throw null;
    }
}
