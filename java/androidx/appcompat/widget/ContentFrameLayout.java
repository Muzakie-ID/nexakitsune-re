package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import f.g0;
import f.t;
import j.o;
import k.b4;
import k.h;
import k.m;
import k.r1;
import k.s1;
import k0.j1;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TypedValue f287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TypedValue f288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypedValue f290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r1 f294h;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f293g = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f291e == null) {
            this.f291e = new TypedValue();
        }
        return this.f291e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f292f == null) {
            this.f292f = new TypedValue();
        }
        return this.f292f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f289c == null) {
            this.f289c = new TypedValue();
        }
        return this.f289c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f290d == null) {
            this.f290d = new TypedValue();
        }
        return this.f290d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f287a == null) {
            this.f287a = new TypedValue();
        }
        return this.f287a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f288b == null) {
            this.f288b = new TypedValue();
        }
        return this.f288b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r1 r1Var = this.f294h;
        if (r1Var != null) {
            r1Var.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        m mVar;
        super.onDetachedFromWindow();
        r1 r1Var = this.f294h;
        if (r1Var != null) {
            g0 g0Var = ((t) r1Var).f1512b;
            s1 s1Var = g0Var.f1432r;
            if (s1Var != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) s1Var;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((b4) actionBarOverlayLayout.f250e).f2640a.f319a;
                if (actionMenuView != null && (mVar = actionMenuView.f276t) != null) {
                    mVar.c();
                    h hVar = mVar.f2803t;
                    if (hVar != null && hVar.b()) {
                        hVar.f2348j.dismiss();
                    }
                }
            }
            if (g0Var.f1437w != null) {
                g0Var.f1426l.getDecorView().removeCallbacks(g0Var.f1438x);
                if (g0Var.f1437w.isShowing()) {
                    try {
                        g0Var.f1437w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                g0Var.f1437w = null;
            }
            j1 j1Var = g0Var.f1439y;
            if (j1Var != null) {
                j1Var.b();
            }
            o oVar = g0Var.B(0).f1404h;
            if (oVar != null) {
                oVar.c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        int iMakeMeasureSpec;
        boolean z3;
        int iMakeMeasureSpec2;
        int i6;
        int i7;
        float fraction;
        int i8;
        int i9;
        float fraction2;
        int i10;
        int i11;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z4 = true;
        boolean z5 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        Rect rect = this.f293g;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i4;
            z3 = false;
        } else {
            TypedValue typedValue = z5 ? this.f290d : this.f289c;
            if (typedValue == null || (i10 = typedValue.type) == 0) {
                iMakeMeasureSpec = i4;
                z3 = false;
            } else {
                if (i10 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i10 == 6) {
                        int i12 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i12, i12);
                    } else {
                        i11 = 0;
                    }
                    if (i11 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect.left + rect.right), View.MeasureSpec.getSize(i4)), 1073741824);
                        z3 = true;
                    } else {
                        iMakeMeasureSpec = i4;
                        z3 = false;
                    }
                }
                i11 = (int) fraction3;
                if (i11 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect.left + rect.right), View.MeasureSpec.getSize(i4)), 1073741824);
                    z3 = true;
                } else {
                    iMakeMeasureSpec = i4;
                    z3 = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i5;
        } else {
            TypedValue typedValue2 = z5 ? this.f291e : this.f292f;
            if (typedValue2 == null || (i8 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i5;
            } else {
                if (i8 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i8 == 6) {
                        int i13 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i13, i13);
                    } else {
                        i9 = 0;
                    }
                    if (i9 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i5)), 1073741824);
                    } else {
                        iMakeMeasureSpec2 = i5;
                    }
                }
                i9 = (int) fraction2;
                if (i9 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i5)), 1073741824);
                } else {
                    iMakeMeasureSpec2 = i5;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z3 || mode != Integer.MIN_VALUE) {
            z4 = false;
        } else {
            TypedValue typedValue3 = z5 ? this.f288b : this.f287a;
            if (typedValue3 == null || (i6 = typedValue3.type) == 0) {
                z4 = false;
            } else {
                if (i6 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i6 == 6) {
                        int i14 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i14, i14);
                    } else {
                        i7 = 0;
                    }
                    if (i7 > 0) {
                        i7 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i7) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                    } else {
                        z4 = false;
                    }
                }
                i7 = (int) fraction;
                if (i7 > 0) {
                    i7 -= rect.left + rect.right;
                }
                if (measuredWidth < i7) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                } else {
                    z4 = false;
                }
            }
        }
        if (z4) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(r1 r1Var) {
        this.f294h = r1Var;
    }
}
