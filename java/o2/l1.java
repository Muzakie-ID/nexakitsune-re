package o2;

import android.app.Dialog;
import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f3761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3.k f3762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Dialog f3764j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(boolean z3, d3.k kVar, Context context, Dialog dialog, v2.e eVar) {
        super(eVar);
        this.f3761g = z3;
        this.f3762h = kVar;
        this.f3763i = context;
        this.f3764j = dialog;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new l1(this.f3761g, this.f3762h, this.f3763i, this.f3764j, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        l1 l1Var = (l1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        l1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        Context context = this.f3763i;
        boolean z3 = this.f3761g;
        if (z3 && this.f3762h.f1318c) {
            Toast.makeText(context, "Tersimpan Permanen & Draft dibersihkan!", 0).show();
        } else if (z3) {
            Toast.makeText(context, "Tersimpan, namun gagal hapus draft mini.", 0).show();
        } else {
            Toast.makeText(context, "Gagal menyimpan ke sistem root.", 0).show();
        }
        this.f3764j.dismiss();
        return s2.g.f4412a;
    }
}
