package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ConstraintLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f1067s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1068t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g2.g f1069u;

    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.material.timepicker.e] */
    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        g2.g gVar = new g2.g();
        this.f1069u = gVar;
        g2.h hVar = new g2.h(0.5f);
        g2.k kVarE = gVar.f2039a.f2017a.e();
        kVarE.f2071e = hVar;
        kVarE.f2072f = hVar;
        kVarE.f2073g = hVar;
        kVarE.f2074h = hVar;
        gVar.setShapeAppearanceModel(kVarE.a());
        this.f1069u.k(ColorStateList.valueOf(-1));
        g2.g gVar2 = this.f1069u;
        WeakHashMap weakHashMap = w0.f3122a;
        f0.q(this, gVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m1.a.f3526u, R.attr.materialClockStyle, 0);
        this.f1068t = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f1067s = new Runnable() { // from class: com.google.android.material.timepicker.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f1066c.n();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i4, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = w0.f3122a;
            view.setId(g0.a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f1067s;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    public abstract void n();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f1067s;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i4) {
        this.f1069u.k(ColorStateList.valueOf(i4));
    }
}
