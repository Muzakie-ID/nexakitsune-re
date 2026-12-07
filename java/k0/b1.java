package k0;

import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements i3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3025b;

    public /* synthetic */ b1(int i4, Object obj) {
        this.f3024a = i4;
        this.f3025b = obj;
    }

    @Override // i3.d
    public final Iterator iterator() {
        int i4 = this.f3024a;
        Object obj = this.f3025b;
        switch (i4) {
            case 0:
                return new d1(0, (ViewGroup) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                c3.p pVar = (c3.p) obj;
                g2.j.q(pVar, "block");
                i3.e eVar = new i3.e();
                eVar.f2299f = g2.j.B(eVar, eVar, pVar);
                return eVar;
            default:
                return (Iterator) obj;
        }
    }
}
