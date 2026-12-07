package k;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class i1 extends TextView implements o0.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f2759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f2760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f2761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f2762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f.r0 f2764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Future f2765g;

    public i1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private b0 getEmojiTextViewHelper() {
        if (this.f2762d == null) {
            this.f2762d = new b0(this);
        }
        return this.f2762d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f2759a;
        if (rVar != null) {
            rVar.a();
        }
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (i4.f2767b) {
            return super.getAutoSizeMaxTextSize();
        }
        f1 f1Var = this.f2760b;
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
        f1 f1Var = this.f2760b;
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
        f1 f1Var = this.f2760b;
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
        f1 f1Var = this.f2760b;
        return f1Var != null ? f1Var.f2713i.f2866f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (i4.f2767b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            return f1Var.f2713i.f2861a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return g2.j.M0(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public g1 getSuperCaller() {
        if (this.f2764f == null) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 28) {
                this.f2764f = new h1(this);
            } else if (i4 >= 26) {
                this.f2764f = new f.r0(6, this);
            }
        }
        return this.f2764f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f2759a;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f2759a;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2760b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2760b.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        l();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        a0 a0Var;
        if (Build.VERSION.SDK_INT >= 28 || (a0Var = this.f2761c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) a0Var.f2620c;
        return textClassifier == null ? x0.a((TextView) a0Var.f2619b) : textClassifier;
    }

    public i0.g getTextMetricsParamsCompat() {
        return g2.j.R(this);
    }

    public final void l() {
        Future future = this.f2765g;
        if (future == null) {
            return;
        }
        try {
            this.f2765g = null;
            androidx.lifecycle.x.q(future.get());
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            g2.j.R(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f2760b.getClass();
        f1.h(this, inputConnectionOnCreateInputConnection, editorInfo);
        d3.g.t(this, editorInfo, inputConnectionOnCreateInputConnection);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        f1 f1Var = this.f2760b;
        if (f1Var == null || i4.f2767b) {
            return;
        }
        f1Var.f2713i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i4, int i5) {
        l();
        super.onMeasure(i4, i5);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        super.onTextChanged(charSequence, i4, i5, i6);
        f1 f1Var = this.f2760b;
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
        f1 f1Var = this.f2760b;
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
        f1 f1Var = this.f2760b;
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
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.k(i4);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f2759a;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        r rVar = this.f2759a;
        if (rVar != null) {
            rVar.g(i4);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.b();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().o(i4);
        } else {
            g2.j.F0(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().e(i4);
        } else {
            g2.j.G0(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i4) {
        d3.g.b(i4);
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i4 != fontMetricsInt) {
            setLineSpacing(i4 - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(i0.h hVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        g2.j.R(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f2759a;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f2759a;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    @Override // o0.w
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        f1 f1Var = this.f2760b;
        f1Var.l(colorStateList);
        f1Var.b();
    }

    @Override // o0.w
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        f1 f1Var = this.f2760b;
        f1Var.m(mode);
        f1Var.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.g(context, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        a0 a0Var;
        if (Build.VERSION.SDK_INT >= 28 || (a0Var = this.f2761c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            a0Var.f2620c = textClassifier;
        }
    }

    public void setTextFuture(Future<i0.h> future) {
        this.f2765g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(i0.g gVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = gVar.f2267b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i4 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i4 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i4 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i4 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i4 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i4 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i4 = 7;
            }
        }
        o0.p.h(this, i4);
        getPaint().set(gVar.f2266a);
        o0.q.e(this, gVar.f2268c);
        o0.q.h(this, gVar.f2269d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i4, float f4) {
        boolean z3 = i4.f2767b;
        if (z3) {
            super.setTextSize(i4, f4);
            return;
        }
        f1 f1Var = this.f2760b;
        if (f1Var == null || z3) {
            return;
        }
        p1 p1Var = f1Var.f2713i;
        if (p1Var.f()) {
            return;
        }
        p1Var.g(i4, f4);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i4) {
        Typeface typefaceCreate;
        if (this.f2763e) {
            return;
        }
        if (typeface == null || i4 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            f.r0 r0Var = d0.g.f1220a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i4);
        }
        this.f2763e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i4);
        } finally {
            this.f2763e = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        r3.a(context);
        this.f2763e = false;
        this.f2764f = null;
        q3.a(this, getContext());
        r rVar = new r(this);
        this.f2759a = rVar;
        rVar.e(attributeSet, i4);
        f1 f1Var = new f1(this);
        this.f2760b = f1Var;
        f1Var.f(attributeSet, i4);
        f1Var.b();
        this.f2761c = new a0(this);
        getEmojiTextViewHelper().a(attributeSet, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i4 != 0 ? d3.g.j(context, i4) : null, i5 != 0 ? d3.g.j(context, i5) : null, i6 != 0 ? d3.g.j(context, i6) : null, i7 != 0 ? d3.g.j(context, i7) : null);
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i4 != 0 ? d3.g.j(context, i4) : null, i5 != 0 ? d3.g.j(context, i5) : null, i6 != 0 ? d3.g.j(context, i6) : null, i7 != 0 ? d3.g.j(context, i7) : null);
        f1 f1Var = this.f2760b;
        if (f1Var != null) {
            f1Var.b();
        }
    }
}
