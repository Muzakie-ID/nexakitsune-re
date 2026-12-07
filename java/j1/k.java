package j1;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f2534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2535b;

    public k(View view, ArrayList arrayList) {
        this.f2534a = view;
        this.f2535b = arrayList;
    }

    @Override // j1.q
    public final void a() {
    }

    @Override // j1.q
    public final void b(r rVar) {
        rVar.v(this);
        this.f2534a.setVisibility(8);
        ArrayList arrayList = this.f2535b;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((View) arrayList.get(i4)).setVisibility(0);
        }
    }

    @Override // j1.q
    public final void c() {
    }

    @Override // j1.q
    public final void d() {
    }

    @Override // j1.q
    public final void e() {
    }
}
