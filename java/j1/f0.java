package j1;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f2515d;

    public f0(i iVar, ViewGroup viewGroup, View view, View view2) {
        this.f2515d = iVar;
        this.f2512a = viewGroup;
        this.f2513b = view;
        this.f2514c = view2;
    }

    @Override // j1.q
    public final void b(r rVar) {
        this.f2514c.setTag(R.id.save_overlay_view, null);
        this.f2512a.getOverlay().remove(this.f2513b);
        rVar.v(this);
    }

    @Override // j1.s, j1.q
    public final void c() {
        this.f2512a.getOverlay().remove(this.f2513b);
    }

    @Override // j1.s, j1.q
    public final void d() {
        View view = this.f2513b;
        if (view.getParent() == null) {
            this.f2512a.getOverlay().add(view);
            return;
        }
        i iVar = this.f2515d;
        ArrayList arrayList = iVar.f2567o;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = iVar.f2571s;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) iVar.f2571s.clone();
        int size2 = arrayList3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((q) arrayList3.get(i4)).e();
        }
    }
}
