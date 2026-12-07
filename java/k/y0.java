package k;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends g2.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f2990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f1 f2991i;

    public y0(f1 f1Var, int i4, int i5, WeakReference weakReference) {
        this.f2991i = f1Var;
        this.f2988f = i4;
        this.f2989g = i5;
        this.f2990h = weakReference;
    }

    @Override // g2.j
    public final void k0(int i4) {
    }

    @Override // g2.j
    public final void l0(Typeface typeface) {
        int i4;
        if (Build.VERSION.SDK_INT >= 28 && (i4 = this.f2988f) != -1) {
            typeface = e1.a(typeface, i4, (this.f2989g & 2) != 0);
        }
        f1 f1Var = this.f2991i;
        if (f1Var.f2717m) {
            f1Var.f2716l = typeface;
            TextView textView = (TextView) this.f2990h.get();
            if (textView != null) {
                WeakHashMap weakHashMap = k0.w0.f3122a;
                if (k0.i0.b(textView)) {
                    textView.post(new z0(textView, typeface, f1Var.f2714j));
                } else {
                    textView.setTypeface(typeface, f1Var.f2714j);
                }
            }
        }
    }
}
