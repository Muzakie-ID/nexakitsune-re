package f1;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p extends r0 implements x0 {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final l B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f1744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f1745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f1748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f1749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1755n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1756o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1757p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f1760s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f1767z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1758q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1759r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1761t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1762u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1763v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1764w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f1765x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f1766y = new int[2];

    public p(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i4, int i5, int i6) {
        int i7 = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1767z = valueAnimatorOfFloat;
        this.A = 0;
        l lVar = new l(i7, this);
        this.B = lVar;
        m mVar = new m(this);
        this.f1744c = stateListDrawable;
        this.f1745d = drawable;
        this.f1748g = stateListDrawable2;
        this.f1749h = drawable2;
        this.f1746e = Math.max(i4, stateListDrawable.getIntrinsicWidth());
        this.f1747f = Math.max(i4, drawable.getIntrinsicWidth());
        this.f1750i = Math.max(i4, stateListDrawable2.getIntrinsicWidth());
        this.f1751j = Math.max(i4, drawable2.getIntrinsicWidth());
        this.f1742a = i5;
        this.f1743b = i6;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new n(this));
        valueAnimatorOfFloat.addUpdateListener(new o(i7, this));
        RecyclerView recyclerView2 = this.f1760s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.c0(this);
            RecyclerView recyclerView3 = this.f1760s;
            recyclerView3.f598q.remove(this);
            if (recyclerView3.f600r == this) {
                recyclerView3.f600r = null;
            }
            ArrayList arrayList = this.f1760s.f585j0;
            if (arrayList != null) {
                arrayList.remove(mVar);
            }
            this.f1760s.removeCallbacks(lVar);
        }
        this.f1760s = recyclerView;
        if (recyclerView != null) {
            recyclerView.i(this);
            this.f1760s.f598q.add(this);
            this.f1760s.j(mVar);
        }
    }

    public static int i(float f4, float f5, int[] iArr, int i4, int i5, int i6) {
        int i7 = iArr[1] - iArr[0];
        if (i7 == 0) {
            return 0;
        }
        int i8 = i4 - i6;
        int i9 = (int) (((f5 - f4) / i7) * i8);
        int i10 = i5 + i9;
        if (i10 >= i8 || i10 < 0) {
            return 0;
        }
        return i9;
    }

    @Override // f1.x0
    public final void a(MotionEvent motionEvent) {
        if (this.f1763v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zH = h(motionEvent.getX(), motionEvent.getY());
            boolean zG = g(motionEvent.getX(), motionEvent.getY());
            if (zH || zG) {
                if (zG) {
                    this.f1764w = 1;
                    this.f1757p = (int) motionEvent.getX();
                } else if (zH) {
                    this.f1764w = 2;
                    this.f1754m = (int) motionEvent.getY();
                }
                j(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f1763v == 2) {
            this.f1754m = 0.0f;
            this.f1757p = 0.0f;
            j(1);
            this.f1764w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f1763v == 2) {
            k();
            int i4 = this.f1764w;
            int i5 = this.f1743b;
            if (i4 == 1) {
                float x3 = motionEvent.getX();
                int[] iArr = this.f1766y;
                iArr[0] = i5;
                int i6 = this.f1758q - i5;
                iArr[1] = i6;
                float fMax = Math.max(i5, Math.min(i6, x3));
                if (Math.abs(this.f1756o - fMax) >= 2.0f) {
                    int i7 = i(this.f1757p, fMax, iArr, this.f1760s.computeHorizontalScrollRange(), this.f1760s.computeHorizontalScrollOffset(), this.f1758q);
                    if (i7 != 0) {
                        this.f1760s.scrollBy(i7, 0);
                    }
                    this.f1757p = fMax;
                }
            }
            if (this.f1764w == 2) {
                float y3 = motionEvent.getY();
                int[] iArr2 = this.f1765x;
                iArr2[0] = i5;
                int i8 = this.f1759r - i5;
                iArr2[1] = i8;
                float fMax2 = Math.max(i5, Math.min(i8, y3));
                if (Math.abs(this.f1753l - fMax2) < 2.0f) {
                    return;
                }
                int i9 = i(this.f1754m, fMax2, iArr2, this.f1760s.computeVerticalScrollRange(), this.f1760s.computeVerticalScrollOffset(), this.f1759r);
                if (i9 != 0) {
                    this.f1760s.scrollBy(0, i9);
                }
                this.f1754m = fMax2;
            }
        }
    }

    @Override // f1.x0
    public final boolean b(MotionEvent motionEvent) {
        int i4 = this.f1763v;
        if (i4 == 1) {
            boolean zH = h(motionEvent.getX(), motionEvent.getY());
            boolean zG = g(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zH && !zG) {
                return false;
            }
            if (zG) {
                this.f1764w = 1;
                this.f1757p = (int) motionEvent.getX();
            } else if (zH) {
                this.f1764w = 2;
                this.f1754m = (int) motionEvent.getY();
            }
            j(2);
        } else if (i4 != 2) {
            return false;
        }
        return true;
    }

    @Override // f1.x0
    public final void c(boolean z3) {
    }

    @Override // f1.r0
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        if (this.f1758q != this.f1760s.getWidth() || this.f1759r != this.f1760s.getHeight()) {
            this.f1758q = this.f1760s.getWidth();
            this.f1759r = this.f1760s.getHeight();
            j(0);
            return;
        }
        if (this.A != 0) {
            if (this.f1761t) {
                int i4 = this.f1758q;
                int i5 = this.f1746e;
                int i6 = i4 - i5;
                int i7 = this.f1753l;
                int i8 = this.f1752k;
                int i9 = i7 - (i8 / 2);
                StateListDrawable stateListDrawable = this.f1744c;
                stateListDrawable.setBounds(0, 0, i5, i8);
                int i10 = this.f1759r;
                int i11 = this.f1747f;
                Drawable drawable = this.f1745d;
                drawable.setBounds(0, 0, i11, i10);
                RecyclerView recyclerView2 = this.f1760s;
                WeakHashMap weakHashMap = k0.w0.f3122a;
                if (k0.g0.d(recyclerView2) == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i5, i9);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i5, -i9);
                } else {
                    canvas.translate(i6, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i9);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i6, -i9);
                }
            }
            if (this.f1762u) {
                int i12 = this.f1759r;
                int i13 = this.f1750i;
                int i14 = i12 - i13;
                int i15 = this.f1756o;
                int i16 = this.f1755n;
                int i17 = i15 - (i16 / 2);
                StateListDrawable stateListDrawable2 = this.f1748g;
                stateListDrawable2.setBounds(0, 0, i16, i13);
                int i18 = this.f1758q;
                int i19 = this.f1751j;
                Drawable drawable2 = this.f1749h;
                drawable2.setBounds(0, 0, i18, i19);
                canvas.translate(0.0f, i14);
                drawable2.draw(canvas);
                canvas.translate(i17, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i17, -i14);
            }
        }
    }

    public final boolean g(float f4, float f5) {
        if (f5 >= this.f1759r - this.f1750i) {
            int i4 = this.f1756o;
            int i5 = this.f1755n;
            if (f4 >= i4 - (i5 / 2) && f4 <= (i5 / 2) + i4) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(float f4, float f5) {
        RecyclerView recyclerView = this.f1760s;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        boolean z3 = k0.g0.d(recyclerView) == 1;
        int i4 = this.f1746e;
        if (z3) {
            if (f4 > i4) {
                return false;
            }
        } else if (f4 < this.f1758q - i4) {
            return false;
        }
        int i5 = this.f1753l;
        int i6 = this.f1752k / 2;
        return f5 >= ((float) (i5 - i6)) && f5 <= ((float) (i6 + i5));
    }

    public final void j(int i4) {
        l lVar = this.B;
        StateListDrawable stateListDrawable = this.f1744c;
        if (i4 == 2 && this.f1763v != 2) {
            stateListDrawable.setState(C);
            this.f1760s.removeCallbacks(lVar);
        }
        if (i4 == 0) {
            this.f1760s.invalidate();
        } else {
            k();
        }
        if (this.f1763v == 2 && i4 != 2) {
            stateListDrawable.setState(D);
            this.f1760s.removeCallbacks(lVar);
            this.f1760s.postDelayed(lVar, 1200);
        } else if (i4 == 1) {
            this.f1760s.removeCallbacks(lVar);
            this.f1760s.postDelayed(lVar, 1500);
        }
        this.f1763v = i4;
    }

    public final void k() {
        int i4 = this.A;
        ValueAnimator valueAnimator = this.f1767z;
        if (i4 != 0) {
            if (i4 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
