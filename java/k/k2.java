package k;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2776b;

    public /* synthetic */ k2(int i4, Object obj) {
        this.f2775a = i4;
        this.f2776b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i4 = this.f2775a;
        Object obj = this.f2776b;
        switch (i4) {
            case 0:
                n2 n2Var = (n2) obj;
                if (n2Var.f2841z.isShowing()) {
                    n2Var.c();
                }
                break;
            default:
                p0.b bVar = (p0.b) obj;
                bVar.f4013a = true;
                bVar.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        int i4 = this.f2775a;
        Object obj = this.f2776b;
        switch (i4) {
            case 0:
                ((n2) obj).dismiss();
                break;
            default:
                p0.b bVar = (p0.b) obj;
                bVar.f4013a = false;
                bVar.notifyDataSetInvalidated();
                break;
        }
    }
}
