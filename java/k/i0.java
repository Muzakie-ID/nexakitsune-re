package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends RadioButton implements o0.v, o0.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f2755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f2756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f2757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f2758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        r3.a(context);
        q3.a(this, getContext());
        v vVar = new v(this, 1);
        this.f2755a = vVar;
        vVar.c(attributeSet, R.attr.radioButtonStyle);
        r rVar = new r(this);
        this.f2756b = rVar;
        rVar.e(attributeSet, R.attr.radioButtonStyle);
        f1 f1Var = new f1(this);
        this.f2757c = f1Var;
        f1Var.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private b0 getEmojiTextViewHelper() {
        if (this.f2758d == null) {
            this.f2758d = new b0(this);
        }
        return this.f2758d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f2756b;
        if (rVar != null) {
            rVar.a();
        }
        f1 f1Var = this.f2757c;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        v vVar = this.f2755a;
        if (vVar != null) {
            vVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f2756b;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f2756b;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    @Override // o0.v
    public ColorStateList getSupportButtonTintList() {
        v vVar = this.f2755a;
        if (vVar != null) {
            return vVar.f2945b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        v vVar = this.f2755a;
        if (vVar != null) {
            return vVar.f2946c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2757c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2757c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        getEmojiTextViewHelper().b(z3);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f2756b;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        r rVar = this.f2756b;
        if (rVar != null) {
            rVar.g(i4);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        v vVar = this.f2755a;
        if (vVar != null) {
            if (vVar.f2949f) {
                vVar.f2949f = false;
            } else {
                vVar.f2949f = true;
                vVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        f1 f1Var = this.f2757c;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        f1 f1Var = this.f2757c;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z3) {
        getEmojiTextViewHelper().c(z3);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((g2.e) getEmojiTextViewHelper().f2637b.f1508b).c(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f2756b;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f2756b;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    @Override // o0.v
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        v vVar = this.f2755a;
        if (vVar != null) {
            vVar.f2945b = colorStateList;
            vVar.f2947d = true;
            vVar.a();
        }
    }

    @Override // o0.v
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        v vVar = this.f2755a;
        if (vVar != null) {
            vVar.f2946c = mode;
            vVar.f2948e = true;
            vVar.a();
        }
    }

    @Override // o0.w
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        f1 f1Var = this.f2757c;
        f1Var.l(colorStateList);
        f1Var.b();
    }

    @Override // o0.w
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        f1 f1Var = this.f2757c;
        f1Var.m(mode);
        f1Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i4) {
        setButtonDrawable(d3.g.j(getContext(), i4));
    }
}
