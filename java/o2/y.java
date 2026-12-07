package o2;

import com.nexa_kitsune.BoxActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f3907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f3908i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(BoxActivity boxActivity, String[] strArr, List list, v2.e eVar) {
        super(eVar);
        this.f3906g = boxActivity;
        this.f3907h = strArr;
        this.f3908i = list;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new y(this.f3906g, this.f3907h, this.f3908i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((y) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Serializable, java.lang.String[]] */
    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        BoxActivity boxActivity = this.f3906g;
        boolean zIsFinishing = boxActivity.isFinishing();
        s2.g gVar = s2.g.f4412a;
        if (zIsFinishing) {
            return gVar;
        }
        f.i iVar = new f.i(boxActivity);
        iVar.b("Tambah Aplikasi ke Virtual");
        ?? r3 = this.f3907h;
        x xVar = new x(boxActivity, this.f3908i, r3, 0);
        f.e eVar = (f.e) iVar.f1469b;
        eVar.f1388j = (CharSequence[]) r3;
        eVar.f1390l = xVar;
        iVar.a().show();
        return gVar;
    }
}
