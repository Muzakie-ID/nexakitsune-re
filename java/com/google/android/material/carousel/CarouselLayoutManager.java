package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import f1.b1;
import f1.g1;
import f1.h0;
import f1.h1;
import f1.u0;
import f1.v0;
import java.util.List;
import k.a0;
import s1.a;
import s1.b;
import s1.c;
import s1.e;

/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends u0 implements g1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f836q;

    /* JADX WARN: Type inference failed for: r0v1, types: [s1.a] */
    public CarouselLayoutManager() {
        new b();
        final int i4 = 0;
        this.f836q = new View.OnLayoutChangeListener(this) { // from class: s1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CarouselLayoutManager f4398b;

            {
                this.f4398b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                int i13 = i4;
                CarouselLayoutManager carouselLayoutManager = this.f4398b;
                switch (i13) {
                    case 0:
                        carouselLayoutManager.getClass();
                        if (i5 != i9 || i6 != i10 || i7 != i11 || i8 != i12) {
                            view.post(new a.d(7, carouselLayoutManager));
                        }
                        break;
                    default:
                        carouselLayoutManager.getClass();
                        if (i5 != i9 || i6 != i10 || i7 != i11 || i8 != i12) {
                            view.post(new a.d(7, carouselLayoutManager));
                        }
                        break;
                }
            }
        };
        p0();
        L0(0);
    }

    public static float G0(float f4, a0 a0Var) {
        e eVar = (e) a0Var.f2619b;
        eVar.getClass();
        e eVar2 = (e) a0Var.f2620c;
        eVar2.getClass();
        eVar.getClass();
        eVar2.getClass();
        return n1.a.b(0.0f, 0.0f, 0.0f, 0.0f, f4);
    }

    public static a0 H0(float f4, List list, boolean z3) {
        float f5 = Float.MAX_VALUE;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        float f6 = -3.4028235E38f;
        float f7 = Float.MAX_VALUE;
        float f8 = Float.MAX_VALUE;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((e) list.get(i8)).getClass();
            float fAbs = Math.abs(0.0f - f4);
            if (0.0f <= f4 && fAbs <= f5) {
                i4 = i8;
                f5 = fAbs;
            }
            if (0.0f > f4 && fAbs <= f7) {
                i6 = i8;
                f7 = fAbs;
            }
            if (0.0f <= f8) {
                i5 = i8;
                f8 = 0.0f;
            }
            if (0.0f > f6) {
                i7 = i8;
                f6 = 0.0f;
            }
        }
        if (i4 == -1) {
            i4 = i5;
        }
        if (i6 == -1) {
            i6 = i7;
        }
        return new a0((e) list.get(i4), (e) list.get(i6));
    }

    @Override // f1.u0
    public final void B0(RecyclerView recyclerView, int i4) {
        h0 h0Var = new h0(this, recyclerView.getContext(), 1);
        h0Var.f1607a = i4;
        C0(h0Var);
    }

    public final void E0(int i4) {
        c cVar = this.f835p;
        int i5 = cVar.f4401b;
        CarouselLayoutManager carouselLayoutManager = cVar.f4402c;
        switch (i5) {
            case 0:
                switch (i5) {
                    case 0:
                        break;
                    default:
                        carouselLayoutManager.I();
                        break;
                }
                break;
            default:
                if (!carouselLayoutManager.J0()) {
                    switch (cVar.f4401b) {
                        case 0:
                            carouselLayoutManager.G();
                    }
                } else {
                    cVar.a();
                }
                break;
        }
        throw null;
    }

    public final int F0() {
        return I0() ? this.f1843n : this.f1844o;
    }

    public final boolean I0() {
        return this.f835p.f4403a == 0;
    }

    public final boolean J0() {
        return I0() && E() == 1;
    }

    public final void K0() {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final void L0(int i4) {
        c cVar;
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException(x.f("invalid orientation:", i4));
        }
        c(null);
        c cVar2 = this.f835p;
        if (cVar2 == null || i4 != cVar2.f4403a) {
            if (i4 == 0) {
                cVar = new c(0, this, 1);
            } else {
                if (i4 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                cVar = new c(1, this, 0);
            }
            this.f835p = cVar;
            p0();
        }
    }

    @Override // f1.u0
    public final void T(RecyclerView recyclerView) {
        p0();
        recyclerView.addOnLayoutChangeListener(this.f836q);
    }

    @Override // f1.u0
    public final void U(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f836q);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    @Override // f1.u0
    public final View V(View view, int i4, b1 b1Var, h1 h1Var) {
        byte b4;
        if (v() == 0) {
            return null;
        }
        int i5 = this.f835p.f4403a;
        if (i4 == 1) {
            b4 = -1;
        } else if (i4 == 2) {
            b4 = 1;
        } else if (i4 != 17) {
            if (i4 != 33) {
                if (i4 != 66) {
                    if (i4 != 130) {
                        Log.d("CarouselLayoutManager", "Unknown focus request:" + i4);
                    } else if (i5 == 1) {
                        b4 = 1;
                    }
                    b4 = -2147483648;
                } else if (i5 != 0) {
                    b4 = -2147483648;
                } else if (J0()) {
                    b4 = -1;
                } else {
                    b4 = 1;
                }
            } else if (i5 == 1) {
                b4 = -1;
            } else {
                b4 = -2147483648;
            }
        } else if (i5 != 0) {
            b4 = -2147483648;
        } else if (J0()) {
            b4 = 1;
        } else {
            b4 = -1;
        }
        if (b4 == -2147483648) {
            return null;
        }
        if (b4 == -1) {
            if (u0.J(view) == 0) {
                return null;
            }
            int iJ = u0.J(u(0)) - 1;
            if (iJ < 0 || iJ >= D()) {
                return u(J0() ? v() - 1 : 0);
            }
            E0(iJ);
            b1Var.d(iJ);
            K0();
            throw null;
        }
        if (u0.J(view) == D() - 1) {
            return null;
        }
        int iJ2 = u0.J(u(v() - 1)) + 1;
        if (iJ2 < 0 || iJ2 >= D()) {
            return u(J0() ? 0 : v() - 1);
        }
        E0(iJ2);
        b1Var.d(iJ2);
        K0();
        throw null;
    }

    @Override // f1.u0
    public final void W(AccessibilityEvent accessibilityEvent) {
        super.W(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(u0.J(u(0)));
            accessibilityEvent.setToIndex(u0.J(u(v() - 1)));
        }
    }

    @Override // f1.g1
    public final PointF a(int i4) {
        return null;
    }

    @Override // f1.u0
    public final void a0(int i4, int i5) {
        D();
    }

    @Override // f1.u0
    public final boolean d() {
        return I0();
    }

    @Override // f1.u0
    public final void d0(int i4, int i5) {
        D();
    }

    @Override // f1.u0
    public final boolean e() {
        return !I0();
    }

    @Override // f1.u0
    public final void f0(b1 b1Var, h1 h1Var) {
        if (h1Var.b() <= 0 || F0() <= 0.0f) {
            k0(b1Var);
            return;
        }
        J0();
        b1Var.d(0);
        K0();
        throw null;
    }

    @Override // f1.u0
    public final void g0(h1 h1Var) {
        if (v() == 0) {
            return;
        }
        u0.J(u(0));
    }

    @Override // f1.u0
    public final int j(h1 h1Var) {
        v();
        return 0;
    }

    @Override // f1.u0
    public final int k(h1 h1Var) {
        return 0;
    }

    @Override // f1.u0
    public final int l(h1 h1Var) {
        return 0;
    }

    @Override // f1.u0
    public final int m(h1 h1Var) {
        v();
        return 0;
    }

    @Override // f1.u0
    public final int n(h1 h1Var) {
        return 0;
    }

    @Override // f1.u0
    public final int o(h1 h1Var) {
        return 0;
    }

    @Override // f1.u0
    public final boolean o0(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z4) {
        return false;
    }

    @Override // f1.u0
    public final int q0(int i4, b1 b1Var, h1 h1Var) {
        if (!I0() || v() == 0 || i4 == 0) {
            return 0;
        }
        b1Var.d(0);
        K0();
        throw null;
    }

    @Override // f1.u0
    public final v0 r() {
        return new v0(-2, -2);
    }

    @Override // f1.u0
    public final void r0(int i4) {
    }

    @Override // f1.u0
    public final int s0(int i4, b1 b1Var, h1 h1Var) {
        if (!e() || v() == 0 || i4 == 0) {
            return 0;
        }
        b1Var.d(0);
        K0();
        throw null;
    }

    @Override // f1.u0
    public final void z(View view, Rect rect) {
        super.z(view, rect);
        rect.centerY();
        if (I0()) {
            rect.centerX();
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [s1.a] */
    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        new b();
        final int i6 = 1;
        this.f836q = new View.OnLayoutChangeListener(this) { // from class: s1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CarouselLayoutManager f4398b;

            {
                this.f4398b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
                int i15 = i6;
                CarouselLayoutManager carouselLayoutManager = this.f4398b;
                switch (i15) {
                    case 0:
                        carouselLayoutManager.getClass();
                        if (i7 != i11 || i8 != i12 || i9 != i13 || i10 != i14) {
                            view.post(new a.d(7, carouselLayoutManager));
                        }
                        break;
                    default:
                        carouselLayoutManager.getClass();
                        if (i7 != i11 || i8 != i12 || i9 != i13 || i10 != i14) {
                            view.post(new a.d(7, carouselLayoutManager));
                        }
                        break;
                }
            }
        };
        p0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m1.a.f3507b);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            p0();
            L0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
