package k;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {
    public static boolean a(AbsListView absListView) {
        return absListView.isSelectedChildViewEnabled();
    }

    public static void b(AbsListView absListView, boolean z3) {
        absListView.setSelectedChildViewEnabled(z3);
    }
}
