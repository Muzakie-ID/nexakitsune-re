package o2;

import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.pm.InstallResult;

/* JADX INFO: loaded from: classes.dex */
public final class n extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InstallResult f3774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3.k f3775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BlackBoxCore f3776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f3777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f3779l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(InstallResult installResult, d3.k kVar, BlackBoxCore blackBoxCore, String str, BoxActivity boxActivity, String str2, v2.e eVar) {
        super(eVar);
        this.f3774g = installResult;
        this.f3775h = kVar;
        this.f3776i = blackBoxCore;
        this.f3777j = str;
        this.f3778k = boxActivity;
        this.f3779l = str2;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new n(this.f3774g, this.f3775h, this.f3776i, this.f3777j, this.f3778k, this.f3779l, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        n nVar = (n) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        nVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        boolean z3 = this.f3774g.success;
        BoxActivity boxActivity = this.f3778k;
        d3.k kVar = this.f3775h;
        if (z3) {
            int i4 = BoxActivity.f1094x;
            boxActivity.getClass();
            kVar.f1318c = this.f3776i.launchApk(this.f3777j, 0);
        }
        if (!kVar.f1318c) {
            Toast.makeText(boxActivity, "Gagal membuka " + this.f3779l, 1).show();
        }
        return s2.g.f4412a;
    }
}
