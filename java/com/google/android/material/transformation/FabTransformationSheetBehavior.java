package com.google.android.material.transformation;

import a2.f;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.HashMap;
import java.util.WeakHashMap;
import k.a0;
import k0.f0;
import k0.w0;
import n1.c;
import top.niunaijun.blackbox.R;
import y.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f1088i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    public final a0 D(Context context, boolean z3) {
        int i4 = z3 ? R.animator.mtrl_fab_transformation_sheet_expand_spec : R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        a0 a0Var = new a0();
        a0Var.f2619b = c.b(context, i4);
        a0Var.f2620c = new f();
        return a0Var;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public final void w(View view, View view2, boolean z3, boolean z4) {
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z3) {
                this.f1088i = new HashMap(childCount);
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = coordinatorLayout.getChildAt(i4);
                boolean z5 = (childAt.getLayoutParams() instanceof e) && (((e) childAt.getLayoutParams()).f5001a instanceof FabTransformationScrimBehavior);
                if (childAt != view2 && !z5) {
                    if (z3) {
                        this.f1088i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap weakHashMap = w0.f3122a;
                        f0.s(childAt, 4);
                    } else {
                        HashMap map = this.f1088i;
                        if (map != null && map.containsKey(childAt)) {
                            int iIntValue = ((Integer) this.f1088i.get(childAt)).intValue();
                            WeakHashMap weakHashMap2 = w0.f3122a;
                            f0.s(childAt, iIntValue);
                        }
                    }
                }
            }
            if (!z3) {
                this.f1088i = null;
            }
        }
        super.w(view, view2, z3, z4);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
