package o2;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends d3.h implements c3.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x0 f3898e = new x0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x0 f3899f = new x0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x0 f3900g = new x0(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x0 f3901h = new x0(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0(int i4) {
        super(1);
        this.f3902d = i4;
    }

    @Override // c3.l
    public final Object c(Object obj) {
        s2.g gVar = s2.g.f4412a;
        switch (this.f3902d) {
            case 0:
                g2.j.q((q2) obj, "it");
                return gVar;
            case 1:
                q2 q2Var = (q2) obj;
                g2.j.q(q2Var, "it");
                return q2Var.f3830a;
            case 2:
                View view = (View) obj;
                g2.j.q(view, "view");
                k2.w wVar = new k2.w(2);
                WeakHashMap weakHashMap = k0.w0.f3122a;
                k0.l0.u(view, wVar);
                return gVar;
            default:
                ((Boolean) obj).booleanValue();
                return gVar;
        }
    }
}
