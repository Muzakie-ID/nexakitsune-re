package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f2945b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f2946c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2947d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2948e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f2950g;

    public /* synthetic */ v(TextView textView, int i4) {
        this.f2944a = i4;
        this.f2950g = textView;
    }

    public final void a() {
        TextView textView = this.f2950g;
        Drawable drawableA = o0.c.a((CompoundButton) textView);
        if (drawableA != null) {
            if (this.f2947d || this.f2948e) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f2947d) {
                    e0.b.h(drawableMutate, this.f2945b);
                }
                if (this.f2948e) {
                    e0.b.i(drawableMutate, this.f2946c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(((CompoundButton) textView).getDrawableState());
                }
                ((CompoundButton) textView).setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b() {
        TextView textView = this.f2950g;
        Drawable checkMarkDrawable = ((CheckedTextView) textView).getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f2947d || this.f2948e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f2947d) {
                    e0.b.h(drawableMutate, this.f2945b);
                }
                if (this.f2948e) {
                    e0.b.i(drawableMutate, this.f2946c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(((CheckedTextView) textView).getDrawableState());
                }
                ((CheckedTextView) textView).setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public final void c(AttributeSet attributeSet, int i4) {
        int iR;
        int iR2;
        int iR3;
        int iR4;
        int i5 = this.f2944a;
        TextView textView = this.f2950g;
        switch (i5) {
            case 0:
                CheckedTextView checkedTextView = (CheckedTextView) textView;
                Context context = checkedTextView.getContext();
                int[] iArr = e.a.f1333l;
                f.c cVarW = f.c.w(context, attributeSet, iArr, i4);
                k0.w0.k(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, (TypedArray) cVarW.f1371c, i4);
                try {
                    if (cVarW.u(1) && (iR2 = cVarW.r(1, 0)) != 0) {
                        try {
                            ((CheckedTextView) textView).setCheckMarkDrawable(d3.g.j(((CheckedTextView) textView).getContext(), iR2));
                        } catch (Resources.NotFoundException unused) {
                            if (cVarW.u(0)) {
                                ((CheckedTextView) textView).setCheckMarkDrawable(d3.g.j(((CheckedTextView) textView).getContext(), iR));
                            }
                        }
                        break;
                    } else if (cVarW.u(0) && (iR = cVarW.r(0, 0)) != 0) {
                        ((CheckedTextView) textView).setCheckMarkDrawable(d3.g.j(((CheckedTextView) textView).getContext(), iR));
                    }
                    if (cVarW.u(2)) {
                        ((CheckedTextView) textView).setCheckMarkTintList(cVarW.j(2));
                    }
                    if (cVarW.u(3)) {
                        ((CheckedTextView) textView).setCheckMarkTintMode(u1.b(cVarW.p(3, -1), null));
                        break;
                    }
                    return;
                } finally {
                    cVarW.x();
                }
            default:
                CompoundButton compoundButton = (CompoundButton) textView;
                Context context2 = compoundButton.getContext();
                int[] iArr2 = e.a.f1334m;
                f.c cVarW2 = f.c.w(context2, attributeSet, iArr2, i4);
                k0.w0.k(compoundButton, compoundButton.getContext(), iArr2, attributeSet, (TypedArray) cVarW2.f1371c, i4);
                try {
                    if (cVarW2.u(1) && (iR4 = cVarW2.r(1, 0)) != 0) {
                        try {
                            ((CompoundButton) textView).setButtonDrawable(d3.g.j(((CompoundButton) textView).getContext(), iR4));
                        } catch (Resources.NotFoundException unused2) {
                            if (cVarW2.u(0)) {
                                ((CompoundButton) textView).setButtonDrawable(d3.g.j(((CompoundButton) textView).getContext(), iR3));
                            }
                        }
                        break;
                    } else if (cVarW2.u(0) && (iR3 = cVarW2.r(0, 0)) != 0) {
                        ((CompoundButton) textView).setButtonDrawable(d3.g.j(((CompoundButton) textView).getContext(), iR3));
                    }
                    if (cVarW2.u(2)) {
                        o0.b.c((CompoundButton) textView, cVarW2.j(2));
                    }
                    if (cVarW2.u(3)) {
                        o0.b.d((CompoundButton) textView, u1.b(cVarW2.p(3, -1), null));
                        break;
                    }
                    return;
                } finally {
                    cVarW2.x();
                }
        }
    }
}
