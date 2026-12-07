package o2;

import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;

/* JADX INFO: loaded from: classes.dex */
public final class l extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3758h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BoxActivity boxActivity, String str, v2.e eVar) {
        super(eVar);
        this.f3757g = boxActivity;
        this.f3758h = str;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new l(this.f3757g, this.f3758h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        l lVar = (l) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        lVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        Toast.makeText(this.f3757g, "Mengkloning " + this.f3758h + " ke ruang virtual...", 0).show();
        return s2.g.f4412a;
    }
}
