package l0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static p a(int i4, int i5, int i6, int i7, boolean z3) {
        return new p(AccessibilityNodeInfo.CollectionItemInfo.obtain(i4, i5, i6, i7, z3));
    }

    public static Object b(int i4, float f4, float f5, float f6) {
        return AccessibilityNodeInfo.RangeInfo.obtain(i4, f4, f5, f6);
    }

    public static Bundle c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtras();
    }
}
