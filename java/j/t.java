package j;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class t extends FrameLayout implements i.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f2485a;

    /* JADX WARN: Multi-variable type inference failed */
    public t(View view) {
        super(view.getContext());
        this.f2485a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // i.d
    public final void b() {
        this.f2485a.onActionViewExpanded();
    }

    @Override // i.d
    public final void e() {
        this.f2485a.onActionViewCollapsed();
    }
}
