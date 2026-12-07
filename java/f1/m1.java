package f1;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends k0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n1 f1731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakHashMap f1732e = new WeakHashMap();

    public m1(n1 n1Var) {
        this.f1731d = n1Var;
    }

    @Override // k0.c
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        k0.c cVar = (k0.c) this.f1732e.get(view);
        return cVar != null ? cVar.a(view, accessibilityEvent) : this.f3028a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // k0.c
    public final d.a b(View view) {
        k0.c cVar = (k0.c) this.f1732e.get(view);
        return cVar != null ? cVar.b(view) : super.b(view);
    }

    @Override // k0.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        k0.c cVar = (k0.c) this.f1732e.get(view);
        if (cVar != null) {
            cVar.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // k0.c
    public final void d(View view, l0.q qVar) {
        n1 n1Var = this.f1731d;
        boolean zO = n1Var.f1736d.O();
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        View.AccessibilityDelegate accessibilityDelegate = this.f3028a;
        if (!zO) {
            RecyclerView recyclerView = n1Var.f1736d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().Y(view, qVar);
                k0.c cVar = (k0.c) this.f1732e.get(view);
                if (cVar != null) {
                    cVar.d(view, qVar);
                    return;
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // k0.c
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        k0.c cVar = (k0.c) this.f1732e.get(view);
        if (cVar != null) {
            cVar.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // k0.c
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        k0.c cVar = (k0.c) this.f1732e.get(viewGroup);
        return cVar != null ? cVar.f(viewGroup, view, accessibilityEvent) : this.f3028a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // k0.c
    public final boolean g(View view, int i4, Bundle bundle) {
        n1 n1Var = this.f1731d;
        if (!n1Var.f1736d.O()) {
            RecyclerView recyclerView = n1Var.f1736d;
            if (recyclerView.getLayoutManager() != null) {
                k0.c cVar = (k0.c) this.f1732e.get(view);
                if (cVar != null) {
                    if (cVar.g(view, i4, bundle)) {
                        return true;
                    }
                } else if (super.g(view, i4, bundle)) {
                    return true;
                }
                b1 b1Var = recyclerView.getLayoutManager().f1831b.f570c;
                return false;
            }
        }
        return super.g(view, i4, bundle);
    }

    @Override // k0.c
    public final void h(View view, int i4) {
        k0.c cVar = (k0.c) this.f1732e.get(view);
        if (cVar != null) {
            cVar.h(view, i4);
        } else {
            super.h(view, i4);
        }
    }

    @Override // k0.c
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        k0.c cVar = (k0.c) this.f1732e.get(view);
        if (cVar != null) {
            cVar.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
