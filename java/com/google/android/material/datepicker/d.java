package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.r f868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k.r f869b;

    public d(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e2.a.e0(context, m.class.getCanonicalName(), R.attr.materialCalendarStyle).data, m1.a.f3518m);
        k.r.b(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        k.r.b(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        k.r.b(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        k.r.b(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListJ = g2.j.J(context, typedArrayObtainStyledAttributes, 7);
        this.f868a = k.r.b(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        k.r.b(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f869b = k.r.b(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(colorStateListJ.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
