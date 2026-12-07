package o2;

import android.app.Dialog;
import android.content.Context;
import com.nexa_kitsune.MediaHelper;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String[] f3731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Dialog f3732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3733i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(String[] strArr, Dialog dialog, Context context, v2.e eVar) {
        super(eVar);
        this.f3731g = strArr;
        this.f3732h = dialog;
        this.f3733i = context;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new i1(this.f3731g, this.f3732h, this.f3733i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        i1 i1Var = (i1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        i1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        MediaHelper.d(this.f3732h, this.f3733i, this.f3731g);
        return s2.g.f4412a;
    }
}
