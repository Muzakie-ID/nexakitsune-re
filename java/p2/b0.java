package p2;

import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f4033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4035i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AmProjectActivity amProjectActivity, String str, v2.e eVar, boolean z3) {
        super(eVar);
        this.f4033g = str;
        this.f4034h = amProjectActivity;
        this.f4035i = z3;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new b0(this.f4034h, this.f4033g, eVar, this.f4035i);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        b0 b0Var = (b0) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        b0Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        String str = this.f4033g;
        AmProjectActivity amProjectActivity = this.f4034h;
        if (str != null) {
            int i4 = AmProjectActivity.f1201c0;
            amProjectActivity.N(amProjectActivity.H(), "WARN_203", "Sound not injected: " + str);
            Toast.makeText(amProjectActivity, "Sound gagal: " + str, 1).show();
        }
        if (this.f4035i) {
            int i5 = AmProjectActivity.f1201c0;
            amProjectActivity.N(amProjectActivity.E(), "STATUS_200", "Project & Cleanup synchronized successfully");
            Toast.makeText(amProjectActivity, "Berhasil disuntik & draft mini dibersihkan", 0).show();
        } else {
            int i6 = AmProjectActivity.f1201c0;
            amProjectActivity.N(amProjectActivity.H(), "WARN_202", "Project synchronized, but cleanup failed");
            Toast.makeText(amProjectActivity, "Tersimpan, tapi gagal hapus draft mini (Buka ulang CapCut jika lag)", 1).show();
        }
        return s2.g.f4412a;
    }
}
