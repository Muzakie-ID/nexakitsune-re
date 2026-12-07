package a2;

import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f183a;

    public final void a(int i4, boolean z3) {
        super.setVisibility(i4);
        if (z3) {
            this.f183a = i4;
        }
    }

    public final int getUserSetVisibility() {
        return this.f183a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i4) {
        a(i4, true);
    }
}
