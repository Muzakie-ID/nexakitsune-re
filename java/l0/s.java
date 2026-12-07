package l0;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public class s extends r {
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i4) {
        q qVarB = this.f3473a.b(i4);
        if (qVarB == null) {
            return null;
        }
        return qVarB.f3470a;
    }
}
