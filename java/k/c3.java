package k;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class c3 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SearchView f2664d;

    public /* synthetic */ c3(SearchView searchView, int i4) {
        this.f2663c = i4;
        this.f2664d = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f2663c;
        SearchView searchView = this.f2664d;
        switch (i4) {
            case 0:
                searchView.u();
                break;
            default:
                p0.b bVar = searchView.O;
                if (bVar instanceof p3) {
                    bVar.b(null);
                }
                break;
        }
    }
}
