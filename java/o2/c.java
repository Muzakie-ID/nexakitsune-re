package o2;

import android.widget.Button;
import android.widget.Toast;
import com.nexa_kitsune.AutoJJActivity;

/* JADX INFO: loaded from: classes.dex */
public final class c extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f3655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3.k f3656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AutoJJActivity f3657i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z3, d3.k kVar, AutoJJActivity autoJJActivity, v2.e eVar) {
        super(eVar);
        this.f3655g = z3;
        this.f3656h = kVar;
        this.f3657i = autoJJActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new c(this.f3655g, this.f3656h, this.f3657i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        c cVar = (c) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        cVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        boolean z3 = this.f3655g;
        AutoJJActivity autoJJActivity = this.f3657i;
        if (!z3) {
            Toast.makeText(autoJJActivity, "Gagal menerapkan perubahan.", 0).show();
        } else if (this.f3656h.f1318c) {
            Toast.makeText(autoJJActivity, "Auto JJ Sukses & Draft mini dibersihkan! Buka CapCut.", 1).show();
        } else {
            Toast.makeText(autoJJActivity, "Auto JJ Sukses, tapi gagal bersihkan draft mini (Buka ulang CapCut).", 1).show();
        }
        Button button = autoJJActivity.f1092y;
        if (button != null) {
            button.setEnabled(true);
            return s2.g.f4412a;
        }
        g2.j.K0("btnSuntikBeat");
        throw null;
    }
}
