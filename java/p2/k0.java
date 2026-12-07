package p2;

import android.view.View;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends ScrollView {
    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        int iMin = (int) (getResources().getDisplayMetrics().heightPixels * 0.6f);
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (mode != 0) {
            iMin = Math.min(iMin, size);
        }
        super.onMeasure(i4, View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE));
    }
}
