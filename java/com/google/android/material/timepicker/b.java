package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f1064a;

    public b(ClockFaceView clockFaceView) {
        this.f1064a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f1064a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f1043v.f1051d) - clockFaceView.D;
        if (height != clockFaceView.f1068t) {
            clockFaceView.f1068t = height;
            clockFaceView.n();
            int i4 = clockFaceView.f1068t;
            ClockHandView clockHandView = clockFaceView.f1043v;
            clockHandView.f1059l = i4;
            clockHandView.invalidate();
        }
        return true;
    }
}
