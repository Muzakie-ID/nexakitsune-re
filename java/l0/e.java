package l0;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f3453a;

    public e(d dVar) {
        this.f3453a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f3453a.equals(((e) obj).f3453a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3453a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        k2.k kVar = (k2.k) ((n0.d) this.f3453a).f3539b;
        AutoCompleteTextView autoCompleteTextView = kVar.f3257h;
        if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
            return;
        }
        int i4 = z3 ? 2 : 1;
        WeakHashMap weakHashMap = w0.f3122a;
        f0.s(kVar.f3296d, i4);
    }
}
