package o2;

import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3631h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(BoxActivity boxActivity, String str, v2.e eVar) {
        super(eVar);
        this.f3630g = boxActivity;
        this.f3631h = str;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new a0(this.f3630g, this.f3631h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        a0 a0Var = (a0) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        a0Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        String str = this.f3631h + " dihapus dari virtual";
        BoxActivity boxActivity = this.f3630g;
        Toast.makeText(boxActivity, str, 0).show();
        int i4 = BoxActivity.f1094x;
        boxActivity.r();
        return s2.g.f4412a;
    }
}
