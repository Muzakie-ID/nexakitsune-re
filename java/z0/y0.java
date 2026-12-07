package z0;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5295g;

    public y0(int i4, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f5291c = i4;
        this.f5292d = arrayList;
        this.f5293e = arrayList2;
        this.f5294f = arrayList3;
        this.f5295g = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i4 = 0; i4 < this.f5291c; i4++) {
            View view = (View) this.f5292d.get(i4);
            String str = (String) this.f5293e.get(i4);
            WeakHashMap weakHashMap = k0.w0.f3122a;
            k0.l0.v(view, str);
            k0.l0.v((View) this.f5294f.get(i4), (String) this.f5295g.get(i4));
        }
    }
}
