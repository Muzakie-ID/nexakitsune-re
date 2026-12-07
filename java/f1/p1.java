package f1;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f1777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f1778g;

    public p1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f1778g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f1772a = -1;
        this.f1773b = Integer.MIN_VALUE;
        this.f1774c = false;
        this.f1775d = false;
        this.f1776e = false;
        int[] iArr = this.f1777f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
