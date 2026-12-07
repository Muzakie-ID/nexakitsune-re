package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import l0.q;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f1065d;

    public c(ClockFaceView clockFaceView) {
        this.f1065d = clockFaceView;
    }

    @Override // k0.c
    public final void d(View view, q qVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f3028a;
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f1065d.f1047z.get(iIntValue - 1));
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, iIntValue, 1, false, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        qVar.b(l0.i.f3456g);
    }

    @Override // k0.c
    public final boolean g(View view, int i4, Bundle bundle) {
        if (i4 != 16) {
            return super.g(view, i4, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f1065d;
        view.getHitRect(clockFaceView.f1044w);
        float fCenterX = clockFaceView.f1044w.centerX();
        float fCenterY = clockFaceView.f1044w.centerY();
        clockFaceView.f1043v.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.f1043v.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}
