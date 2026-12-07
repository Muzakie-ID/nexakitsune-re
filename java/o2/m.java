package o2;

import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.entity.pm.InstallResult;

/* JADX INFO: loaded from: classes.dex */
public final class m extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InstallResult f3768h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(BoxActivity boxActivity, InstallResult installResult, v2.e eVar) {
        super(eVar);
        this.f3767g = boxActivity;
        this.f3768h = installResult;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new m(this.f3767g, this.f3768h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        m mVar = (m) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        mVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        InstallResult installResult = this.f3768h;
        String str = installResult != null ? installResult.msg : null;
        if (str == null) {
            str = "Timeout";
        }
        Toast.makeText(this.f3767g, "Gagal clone: ".concat(str), 1).show();
        return s2.g.f4412a;
    }
}
