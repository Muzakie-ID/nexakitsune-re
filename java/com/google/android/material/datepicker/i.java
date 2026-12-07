package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f881e;

    public /* synthetic */ i(int i4, Object obj) {
        this.f880d = i4;
        this.f881e = obj;
    }

    @Override // k0.c
    public final void d(View view, l0.q qVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        int i4 = this.f880d;
        View.AccessibilityDelegate accessibilityDelegate = this.f3028a;
        switch (i4) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setCollectionInfo(null);
                break;
            case 1:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setScrollable(false);
                break;
            case 2:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                m mVar = (m) this.f881e;
                qVar.j(mVar.f891e0.getVisibility() == 0 ? mVar.m().getString(R.string.mtrl_picker_toggle_to_year_selection) : mVar.m().getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setCollectionInfo(null);
                break;
        }
    }
}
