package k;

import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k0.k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2615a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActionBarContextView f2617c;

    public a(ActionBarContextView actionBarContextView) {
        this.f2617c = actionBarContextView;
    }

    @Override // k0.k1
    public final void a() {
        if (this.f2615a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.f2617c;
        actionBarContextView.f231f = null;
        super/*android.view.ViewGroup*/.setVisibility(this.f2616b);
    }

    @Override // k0.k1
    public final void b(View view) {
        this.f2615a = true;
    }

    @Override // k0.k1
    public final void c() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.f2615a = false;
    }
}
