package k0;

import android.R;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class x extends g2.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f3134c;

    public x(View view) {
        super(7);
        this.f3134c = view;
    }

    @Override // g2.e
    public void p() {
        View viewFindViewById;
        View view = this.f3134c;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new a.d(5, viewFindViewById));
    }
}
