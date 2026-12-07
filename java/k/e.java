package k;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f2683d;

    public /* synthetic */ e(ActionBarOverlayLayout actionBarOverlayLayout, int i4) {
        this.f2682c = i4;
        this.f2683d = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f2682c;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2683d;
        switch (i4) {
            case 0:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f268w = actionBarOverlayLayout.f249d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f269x);
                break;
            default:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f268w = actionBarOverlayLayout.f249d.animate().translationY(-actionBarOverlayLayout.f249d.getHeight()).setListener(actionBarOverlayLayout.f269x);
                break;
        }
    }
}
