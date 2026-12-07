package v1;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f4759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4762d;

    public a(Dialog dialog, Rect rect) {
        this.f4759a = dialog;
        this.f4760b = rect.left;
        this.f4761c = rect.top;
        this.f4762d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f4760b;
        int width = viewFindViewById.getWidth() + left;
        int top2 = viewFindViewById.getTop() + this.f4761c;
        if (new RectF(left, top2, width, viewFindViewById.getHeight() + top2).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i4 = this.f4762d;
            motionEventObtain.setLocation((-i4) - 1, (-i4) - 1);
        }
        view.performClick();
        return this.f4759a.onTouchEvent(motionEventObtain);
    }
}
