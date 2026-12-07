package f1;

import android.util.Log;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Interpolator f1634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1636g;

    public final void a(RecyclerView recyclerView) {
        int i4 = this.f1633d;
        if (i4 >= 0) {
            this.f1633d = -1;
            recyclerView.Q(i4);
            this.f1635f = false;
            return;
        }
        if (!this.f1635f) {
            this.f1636g = 0;
            return;
        }
        Interpolator interpolator = this.f1634e;
        if (interpolator != null && this.f1632c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i5 = this.f1632c;
        if (i5 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f575e0.c(this.f1630a, this.f1631b, i5, interpolator);
        int i6 = this.f1636g + 1;
        this.f1636g = i6;
        if (i6 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f1635f = false;
    }
}
