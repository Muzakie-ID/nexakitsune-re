package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.x;
import m1.a;
import y.b;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior<T> extends b {
    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior() {
    }

    @Override // y.b
    public final /* bridge */ /* synthetic */ boolean e(View view, Rect rect) {
        x.m(view);
        throw null;
    }

    @Override // y.b
    public final void g(e eVar) {
        if (eVar.f5008h == 0) {
            eVar.f5008h = 80;
        }
    }

    @Override // y.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        x.m(view);
        throw null;
    }

    @Override // y.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
        x.m(view);
        throw null;
    }

    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f3511f);
        typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
