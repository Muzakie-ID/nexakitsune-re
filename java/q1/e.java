package q1;

import a.k;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f4234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y.b f4235e;

    public e(SideSheetBehavior sideSheetBehavior) {
        this.f4231a = 1;
        this.f4235e = sideSheetBehavior;
        this.f4234d = new a.d(9, this);
    }

    public final void a(int i4) {
        y.b bVar = this.f4235e;
        int i5 = this.f4231a;
        Runnable runnable = this.f4234d;
        switch (i5) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) bVar;
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f4232b = i4;
                    if (!this.f4233c) {
                        View view = (View) bottomSheetBehavior.U.get();
                        WeakHashMap weakHashMap = w0.f3122a;
                        f0.m(view, runnable);
                        this.f4233c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) bVar;
                WeakReference weakReference2 = sideSheetBehavior.f975p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f4232b = i4;
                    if (!this.f4233c) {
                        View view2 = (View) sideSheetBehavior.f975p.get();
                        WeakHashMap weakHashMap2 = w0.f3122a;
                        f0.m(view2, runnable);
                        this.f4233c = true;
                    }
                    break;
                }
                break;
        }
    }

    public e(BottomSheetBehavior bottomSheetBehavior) {
        this.f4231a = 0;
        this.f4235e = bottomSheetBehavior;
        this.f4234d = new k(8, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(BottomSheetBehavior bottomSheetBehavior, int i4) {
        this(bottomSheetBehavior);
        this.f4231a = 0;
    }
}
