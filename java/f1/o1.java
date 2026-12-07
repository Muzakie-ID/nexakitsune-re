package f1;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1740a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f1741b;

    public o1(i0 i0Var) {
        this.f1741b = i0Var;
    }

    @Override // f1.y0
    public final void a(RecyclerView recyclerView, int i4) {
        if (i4 == 0 && this.f1740a) {
            this.f1740a = false;
            this.f1741b.f();
        }
    }

    @Override // f1.y0
    public final void b(RecyclerView recyclerView, int i4, int i5) {
        if (i4 == 0 && i5 == 0) {
            return;
        }
        this.f1740a = true;
    }
}
