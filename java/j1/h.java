package j1;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2525c;

    public /* synthetic */ h(Object obj, int i4, Object obj2) {
        this.f2523a = i4;
        this.f2525c = obj;
        this.f2524b = obj2;
    }

    @Override // j1.q
    public final void b(r rVar) {
        int i4 = this.f2523a;
        Object obj = this.f2524b;
        switch (i4) {
            case 0:
                d0 d0Var = z.f2588a;
                d0Var.e((View) obj, 1.0f);
                d0Var.getClass();
                rVar.v(this);
                break;
            case 1:
                ((ArrayList) ((p.b) obj).getOrDefault(((t) this.f2525c).f2576b, null)).remove(rVar);
                rVar.v(this);
                break;
            default:
                ((r) obj).y();
                rVar.v(this);
                break;
        }
    }
}
