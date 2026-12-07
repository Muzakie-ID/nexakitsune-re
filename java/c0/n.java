package c0;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f737e;

    public /* synthetic */ n(int i4, int i5, Object obj) {
        this.f735c = i5;
        this.f737e = obj;
        this.f736d = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f735c;
        int i5 = this.f736d;
        Object obj = this.f737e;
        switch (i4) {
            case 0:
                ((g2.j) obj).k0(i5);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.f975p.get();
                if (view != null) {
                    sideSheetBehavior.z(view, i5, false);
                }
                break;
        }
    }
}
