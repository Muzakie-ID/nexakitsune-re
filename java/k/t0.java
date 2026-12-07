package k;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends n2 implements v0 {
    public CharSequence D;
    public ListAdapter E;
    public final Rect F;
    public int G;
    public final /* synthetic */ w0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(w0 w0Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.H = w0Var;
        this.F = new Rect();
        this.f2830o = w0Var;
        this.f2840y = true;
        this.f2841z.setFocusable(true);
        this.f2831p = new f.d(this, 1, w0Var);
    }

    @Override // k.v0
    public final void g(CharSequence charSequence) {
        this.D = charSequence;
    }

    @Override // k.v0
    public final void j(int i4) {
        this.G = i4;
    }

    @Override // k.v0
    public final void m(int i4, int i5) {
        ViewTreeObserver viewTreeObserver;
        g0 g0Var = this.f2841z;
        boolean zIsShowing = g0Var.isShowing();
        s();
        this.f2841z.setInputMethodMode(2);
        c();
        a2 a2Var = this.f2818c;
        a2Var.setChoiceMode(1);
        o0.d(a2Var, i4);
        o0.c(a2Var, i5);
        w0 w0Var = this.H;
        int selectedItemPosition = w0Var.getSelectedItemPosition();
        a2 a2Var2 = this.f2818c;
        if (g0Var.isShowing() && a2Var2 != null) {
            a2Var2.setListSelectionHidden(false);
            a2Var2.setSelection(selectedItemPosition);
            if (a2Var2.getChoiceMode() != 0) {
                a2Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = w0Var.getViewTreeObserver()) == null) {
            return;
        }
        j.e eVar = new j.e(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(eVar);
        this.f2841z.setOnDismissListener(new s0(this, eVar));
    }

    @Override // k.v0
    public final CharSequence o() {
        return this.D;
    }

    @Override // k.n2, k.v0
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.E = listAdapter;
    }

    public final void s() {
        int i4;
        g0 g0Var = this.f2841z;
        Drawable background = g0Var.getBackground();
        w0 w0Var = this.H;
        if (background != null) {
            background.getPadding(w0Var.f2966h);
            boolean zA = i4.a(w0Var);
            Rect rect = w0Var.f2966h;
            i4 = zA ? rect.right : -rect.left;
        } else {
            Rect rect2 = w0Var.f2966h;
            rect2.right = 0;
            rect2.left = 0;
            i4 = 0;
        }
        int paddingLeft = w0Var.getPaddingLeft();
        int paddingRight = w0Var.getPaddingRight();
        int width = w0Var.getWidth();
        int i5 = w0Var.f2965g;
        if (i5 == -2) {
            int iA = w0Var.a((SpinnerAdapter) this.E, g0Var.getBackground());
            int i6 = w0Var.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = w0Var.f2966h;
            int i7 = (i6 - rect3.left) - rect3.right;
            if (iA > i7) {
                iA = i7;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i5 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i5);
        }
        this.f2821f = i4.a(w0Var) ? (((width - paddingRight) - this.f2820e) - this.G) + i4 : paddingLeft + this.G + i4;
    }
}
