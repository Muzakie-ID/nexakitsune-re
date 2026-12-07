package com.google.android.material.theme;

import a2.l;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import c2.a;
import com.google.android.material.button.MaterialButton;
import f.l0;
import g2.j;
import k.i0;
import k.i1;
import k.q;
import k.s;
import k2.t;
import o0.b;
import t1.c;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends l0 {
    @Override // f.l0
    public final q a(Context context, AttributeSet attributeSet) {
        return new t(context, attributeSet);
    }

    @Override // f.l0
    public final s b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // f.l0
    public final k.t c(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // f.l0
    public final i0 d(Context context, AttributeSet attributeSet) {
        a aVar = new a(m2.a.a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = aVar.getContext();
        TypedArray typedArrayE = l.e(context2, attributeSet, m1.a.f3521p, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayE.hasValue(0)) {
            b.c(aVar, j.J(context2, typedArrayE, 0));
        }
        aVar.f759f = typedArrayE.getBoolean(1, false);
        typedArrayE.recycle();
        return aVar;
    }

    @Override // f.l0
    public final i1 e(Context context, AttributeSet attributeSet) {
        l2.a aVar = new l2.a(m2.a.a(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = aVar.getContext();
        if (e2.a.d0(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = m1.a.f3524s;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iM = l2.a.m(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iM == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, m1.a.f3523r);
                    int iM2 = l2.a.m(aVar.getContext(), typedArrayObtainStyledAttributes3, 1, 2);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iM2 >= 0) {
                        aVar.setLineHeight(iM2);
                    }
                }
            }
        }
        return aVar;
    }
}
