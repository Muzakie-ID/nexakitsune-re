package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k0.i0;
import k0.w0;
import y.b;
import y1.a;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1078a = 0;

    public ExpandableBehavior() {
    }

    @Override // y.b
    public abstract boolean f(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (a) view2;
        boolean z3 = ((FloatingActionButton) obj).f946o.f2250a;
        if (z3) {
            int i4 = this.f1078a;
            if (i4 != 0 && i4 != 2) {
                return false;
            }
        } else if (this.f1078a != 1) {
            return false;
        }
        this.f1078a = z3 ? 1 : 2;
        w((View) obj, view, z3, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
        a aVar;
        int i5;
        WeakHashMap weakHashMap = w0.f3122a;
        if (!i0.c(view)) {
            ArrayList arrayListJ = coordinatorLayout.j(view);
            int size = arrayListJ.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) arrayListJ.get(i6);
                if (f(view, view2)) {
                    aVar = (a) view2;
                    break;
                }
                i6++;
            }
            if (aVar != null) {
                boolean z3 = ((FloatingActionButton) aVar).f946o.f2250a;
                if (!z3 ? this.f1078a == 1 : !((i5 = this.f1078a) != 0 && i5 != 2)) {
                    int i7 = z3 ? 1 : 2;
                    this.f1078a = i7;
                    view.getViewTreeObserver().addOnPreDrawListener(new n2.a(this, view, i7, aVar));
                }
            }
        }
        return false;
    }

    public abstract void w(View view, View view2, boolean z3, boolean z4);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
