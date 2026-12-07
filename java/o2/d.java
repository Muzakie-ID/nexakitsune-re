package o2;

import android.widget.Button;
import android.widget.Toast;
import com.nexa_kitsune.AutoJJActivity;

/* JADX INFO: loaded from: classes.dex */
public final class d extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AutoJJActivity f3672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Exception f3673h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AutoJJActivity autoJJActivity, Exception exc, v2.e eVar) {
        super(eVar);
        this.f3672g = autoJJActivity;
        this.f3673h = exc;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new d(this.f3672g, this.f3673h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        d dVar = (d) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        dVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        String message = this.f3673h.getMessage();
        AutoJJActivity autoJJActivity = this.f3672g;
        Toast.makeText(autoJJActivity, message, 1).show();
        Button button = autoJJActivity.f1092y;
        if (button != null) {
            button.setEnabled(true);
            return s2.g.f4412a;
        }
        g2.j.K0("btnSuntikBeat");
        throw null;
    }
}
