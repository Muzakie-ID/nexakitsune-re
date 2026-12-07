package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import d3.g;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k0.w0;
import m1.a;
import o1.d;
import y.b;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout$ScrollingViewBehavior extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f760c;

    public AppBarLayout$ScrollingViewBehavior() {
        new Rect();
        new Rect();
    }

    public static void x(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
        }
    }

    @Override // y.b
    public final boolean f(View view, View view2) {
        return false;
    }

    @Override // y.b
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        b bVar = ((e) view2.getLayoutParams()).f5001a;
        if (bVar instanceof AppBarLayout$BaseBehavior) {
            int bottom = view2.getBottom() - view.getTop();
            ((AppBarLayout$BaseBehavior) bVar).getClass();
            int i4 = this.f760c;
            int iE = bottom - (i4 == 0 ? 0 : g.e((int) (0.0f * i4), 0, i4));
            WeakHashMap weakHashMap = w0.f3122a;
            view.offsetTopAndBottom(iE);
        }
        return false;
    }

    @Override // y.b
    public final void i() {
    }

    @Override // y.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i4, int i5, int i6) {
        int i7 = view.getLayoutParams().height;
        if (i7 != -1 && i7 != -2) {
            return false;
        }
        x(coordinatorLayout.j(view));
        return false;
    }

    @Override // y.b
    public final void q(CoordinatorLayout coordinatorLayout, View view) {
        x(coordinatorLayout.j(view));
    }

    @Override // o1.d
    public final void w(CoordinatorLayout coordinatorLayout, View view, int i4) {
        x(coordinatorLayout.j(view));
        coordinatorLayout.q(view, i4);
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        new Rect();
        new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f3527v);
        this.f760c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
