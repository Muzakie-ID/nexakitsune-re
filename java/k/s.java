package k;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: loaded from: classes.dex */
public class s extends Button implements o0.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f2917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f2918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f2919c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        r3.a(context);
        q3.a(this, getContext());
        r rVar = new r(this);
        this.f2917a = rVar;
        rVar.e(attributeSet, i4);
        f1 f1Var = new f1(this);
        this.f2918b = f1Var;
        f1Var.f(attributeSet, i4);
        f1Var.b();
        getEmojiTextViewHelper().a(attributeSet, i4);
    }

    private b0 getEmojiTextViewHelper() {
        if (this.f2919c == null) {
            this.f2919c = new b0(this);
        }
        return this.f2919c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f2917a;
        if (rVar != null) {
            rVar.a();
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (i4.f2767b) {
            return super.getAutoSizeMaxTextSize();
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            return Math.round(f1Var.f2713i.f2865e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (i4.f2767b) {
            return super.getAutoSizeMinTextSize();
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            return Math.round(f1Var.f2713i.f2864d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (i4.f2767b) {
            return super.getAutoSizeStepGranularity();
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            return Math.round(f1Var.f2713i.f2863c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (i4.f2767b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        f1 f1Var = this.f2918b;
        return f1Var != null ? f1Var.f2713i.f2866f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (i4.f2767b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            return f1Var.f2713i.f2861a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return g2.j.M0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f2917a;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f2917a;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2918b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2918b.e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        f1 f1Var = this.f2918b;
        if (f1Var == null || i4.f2767b) {
            return;
        }
        f1Var.f2713i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        super.onTextChanged(charSequence, i4, i5, i6);
        f1 f1Var = this.f2918b;
        if (f1Var == null || i4.f2767b) {
            return;
        }
        p1 p1Var = f1Var.f2713i;
        if (p1Var.f()) {
            p1Var.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        getEmojiTextViewHelper().b(z3);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i4, int i5, int i6, int i7) {
        if (i4.f2767b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i4, i5, i6, i7);
            return;
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            f1Var.i(i4, i5, i6, i7);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i4) {
        if (i4.f2767b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i4);
            return;
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            f1Var.j(iArr, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i4) {
        if (i4.f2767b) {
            super.setAutoSizeTextTypeWithDefaults(i4);
            return;
        }
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            f1Var.k(i4);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f2917a;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        r rVar = this.f2917a;
        if (rVar != null) {
            rVar.g(i4);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g2.j.O0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        getEmojiTextViewHelper().c(z3);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((g2.e) getEmojiTextViewHelper().f2637b.f1508b).c(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z3) {
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            f1Var.f2705a.setAllCaps(z3);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f2917a;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f2917a;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    @Override // o0.w
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        f1 f1Var = this.f2918b;
        f1Var.l(colorStateList);
        f1Var.b();
    }

    @Override // o0.w
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        f1 f1Var = this.f2918b;
        f1Var.m(mode);
        f1Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        f1 f1Var = this.f2918b;
        if (f1Var != null) {
            f1Var.g(context, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i4, float f4) {
        boolean z3 = i4.f2767b;
        if (z3) {
            super.setTextSize(i4, f4);
            return;
        }
        f1 f1Var = this.f2918b;
        if (f1Var == null || z3) {
            return;
        }
        p1 p1Var = f1Var.f2713i;
        if (p1Var.f()) {
            return;
        }
        p1Var.g(i4, f4);
    }
}
