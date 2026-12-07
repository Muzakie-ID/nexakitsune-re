package j1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f2542g;

    public l(m mVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f2542g = mVar;
        this.f2536a = obj;
        this.f2537b = arrayList;
        this.f2538c = obj2;
        this.f2539d = arrayList2;
        this.f2540e = obj3;
        this.f2541f = arrayList3;
    }

    @Override // j1.s, j1.q
    public final void a() {
        m mVar = this.f2542g;
        Object obj = this.f2536a;
        if (obj != null) {
            mVar.u(obj, this.f2537b, null);
        }
        Object obj2 = this.f2538c;
        if (obj2 != null) {
            mVar.u(obj2, this.f2539d, null);
        }
        Object obj3 = this.f2540e;
        if (obj3 != null) {
            mVar.u(obj3, this.f2541f, null);
        }
    }

    @Override // j1.q
    public final void b(r rVar) {
        rVar.v(this);
    }
}
