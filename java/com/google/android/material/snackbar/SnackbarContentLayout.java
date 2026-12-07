package com.google.android.material.snackbar;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import g2.j;
import java.util.WeakHashMap;
import k0.g0;
import k0.w0;
import n1.a;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f986c;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.B0(context, R.attr.motionEasingEmphasizedInterpolator, a.f3544b);
    }

    public final boolean a(int i4, int i5, int i6) {
        boolean z3;
        if (i4 != getOrientation()) {
            setOrientation(i4);
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f984a.getPaddingTop() == i5 && this.f984a.getPaddingBottom() == i6) {
            return z3;
        }
        TextView textView = this.f984a;
        WeakHashMap weakHashMap = w0.f3122a;
        if (g0.g(textView)) {
            g0.k(textView, g0.f(textView), i5, g0.e(textView), i6);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i5, textView.getPaddingRight(), i6);
        return true;
    }

    public Button getActionView() {
        return this.f985b;
    }

    public TextView getMessageView() {
        return this.f984a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f984a = (TextView) findViewById(R.id.snackbar_text);
        this.f985b = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f984a.getLayout();
        boolean z3 = layout != null && layout.getLineCount() > 1;
        if (!z3 || this.f986c <= 0 || this.f985b.getMeasuredWidth() <= this.f986c) {
            if (!z3) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i4, i5);
    }

    public void setMaxInlineActionWidth(int i4) {
        this.f986c = i4;
    }
}
