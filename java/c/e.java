package c;

import android.os.Bundle;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e2.a f680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f681f;

    public e(i iVar, String str, c cVar, e2.a aVar) {
        this.f681f = iVar;
        this.f678c = str;
        this.f679d = cVar;
        this.f680e = aVar;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, androidx.lifecycle.l lVar) {
        boolean zEquals = androidx.lifecycle.l.ON_START.equals(lVar);
        String str = this.f678c;
        i iVar = this.f681f;
        if (!zEquals) {
            if (androidx.lifecycle.l.ON_STOP.equals(lVar)) {
                iVar.f694e.remove(str);
                return;
            } else {
                if (androidx.lifecycle.l.ON_DESTROY.equals(lVar)) {
                    iVar.f(str);
                    return;
                }
                return;
            }
        }
        HashMap map = iVar.f694e;
        c cVar = this.f679d;
        e2.a aVar = this.f680e;
        map.put(str, new g(cVar, aVar));
        HashMap map2 = iVar.f695f;
        if (map2.containsKey(str)) {
            Object obj = map2.get(str);
            map2.remove(str);
            cVar.a(obj);
        }
        Bundle bundle = iVar.f696g;
        b bVar = (b) bundle.getParcelable(str);
        if (bVar != null) {
            bundle.remove(str);
            cVar.a(aVar.T(bVar.f676c, bVar.f677d));
        }
    }
}
