package s0;

import a.k;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import g2.j;
import java.util.Arrays;
import java.util.WeakHashMap;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f4373x = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4375b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f4377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f4378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f4379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f4381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f4382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f4385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f4386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OverScroller f4391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j f4392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f4393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f4395v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4376c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final k f4396w = new k(5, this);

    public e(Context context, ViewGroup viewGroup, j jVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (jVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f4395v = viewGroup;
        this.f4392s = jVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i4 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f4389p = i4;
        this.f4388o = i4;
        this.f4375b = viewConfiguration.getScaledTouchSlop();
        this.f4386m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4387n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4391r = new OverScroller(context, f4373x);
    }

    public final void a() {
        this.f4376c = -1;
        float[] fArr = this.f4377d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f4378e, 0.0f);
            Arrays.fill(this.f4379f, 0.0f);
            Arrays.fill(this.f4380g, 0.0f);
            Arrays.fill(this.f4381h, 0);
            Arrays.fill(this.f4382i, 0);
            Arrays.fill(this.f4383j, 0);
            this.f4384k = 0;
        }
        VelocityTracker velocityTracker = this.f4385l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4385l = null;
        }
    }

    public final void b(View view, int i4) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f4395v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f4393t = view;
        this.f4376c = i4;
        this.f4392s.p0(view, i4);
        p(1);
    }

    public final boolean c(float f4, float f5, int i4, int i5) {
        float fAbs = Math.abs(f4);
        float fAbs2 = Math.abs(f5);
        if ((this.f4381h[i4] & i5) != i5 || (this.f4390q & i5) == 0 || (this.f4383j[i4] & i5) == i5 || (this.f4382i[i4] & i5) == i5) {
            return false;
        }
        int i6 = this.f4375b;
        if (fAbs <= i6 && fAbs2 <= i6) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f4392s.getClass();
        }
        return (this.f4382i[i4] & i5) == 0 && fAbs > ((float) this.f4375b);
    }

    public final boolean d(View view, float f4, float f5) {
        if (view == null) {
            return false;
        }
        j jVar = this.f4392s;
        boolean z3 = jVar.S(view) > 0;
        boolean z4 = jVar.T() > 0;
        if (z3 && z4) {
            float f6 = (f5 * f5) + (f4 * f4);
            int i4 = this.f4375b;
            return f6 > ((float) (i4 * i4));
        }
        if (z3) {
            return Math.abs(f4) > ((float) this.f4375b);
        }
        return z4 && Math.abs(f5) > ((float) this.f4375b);
    }

    public final void e(int i4) {
        float[] fArr = this.f4377d;
        if (fArr != null) {
            int i5 = this.f4384k;
            int i6 = 1 << i4;
            if ((i5 & i6) != 0) {
                fArr[i4] = 0.0f;
                this.f4378e[i4] = 0.0f;
                this.f4379f[i4] = 0.0f;
                this.f4380g[i4] = 0.0f;
                this.f4381h[i4] = 0;
                this.f4382i[i4] = 0;
                this.f4383j[i4] = 0;
                this.f4384k = (~i6) & i5;
            }
        }
    }

    public final int f(int i4, int i5, int i6) {
        if (i4 == 0) {
            return 0;
        }
        int width = this.f4395v.getWidth();
        float f4 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i4) / width) - 0.5f) * 0.47123894f)) * f4) + f4;
        int iAbs = Math.abs(i5);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i4) / i6) + 1.0f) * 256.0f), 600);
    }

    public final boolean g() {
        if (this.f4374a == 2) {
            OverScroller overScroller = this.f4391r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f4393t.getLeft();
            int top2 = currY - this.f4393t.getTop();
            if (left != 0) {
                View view = this.f4393t;
                WeakHashMap weakHashMap = w0.f3122a;
                view.offsetLeftAndRight(left);
            }
            if (top2 != 0) {
                View view2 = this.f4393t;
                WeakHashMap weakHashMap2 = w0.f3122a;
                view2.offsetTopAndBottom(top2);
            }
            if (left != 0 || top2 != 0) {
                this.f4392s.r0(this.f4393t, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
            } else if (!zComputeScrollOffset) {
            }
            this.f4395v.post(this.f4396w);
        }
        return this.f4374a == 2;
    }

    public final View h(int i4, int i5) {
        ViewGroup viewGroup = this.f4395v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f4392s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i4 >= childAt.getLeft() && i4 < childAt.getRight() && i5 >= childAt.getTop() && i5 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i4, int i5, int i6, int i7) {
        float f4;
        float f5;
        float f6;
        float f7;
        int left = this.f4393t.getLeft();
        int top2 = this.f4393t.getTop();
        int i8 = i4 - left;
        int i9 = i5 - top2;
        OverScroller overScroller = this.f4391r;
        int i10 = 0;
        if (i8 == 0 && i9 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f4393t;
        int i11 = (int) this.f4387n;
        int i12 = (int) this.f4386m;
        int iAbs = Math.abs(i6);
        if (iAbs < i11) {
            i6 = 0;
        } else if (iAbs > i12) {
            i6 = i6 > 0 ? i12 : -i12;
        }
        int i13 = (int) this.f4387n;
        int iAbs2 = Math.abs(i7);
        if (iAbs2 < i13) {
            i7 = i10;
        } else if (iAbs2 > i12) {
            if (i7 > 0) {
                i7 = i12;
            } else {
                i10 = -i12;
                i7 = i10;
            }
        }
        int iAbs3 = Math.abs(i8);
        int iAbs4 = Math.abs(i9);
        int iAbs5 = Math.abs(i6);
        int iAbs6 = Math.abs(i7);
        int i14 = iAbs5 + iAbs6;
        int i15 = iAbs3 + iAbs4;
        if (i6 != 0) {
            f4 = iAbs5;
            f5 = i14;
        } else {
            f4 = iAbs3;
            f5 = i15;
        }
        float f8 = f4 / f5;
        if (i7 != 0) {
            f6 = iAbs6;
            f7 = i14;
        } else {
            f6 = iAbs4;
            f7 = i15;
        }
        float f9 = f6 / f7;
        j jVar = this.f4392s;
        overScroller.startScroll(left, top2, i8, i9, (int) ((f(i9, i7, jVar.T()) * f9) + (f(i8, i6, jVar.S(view)) * f8)));
        p(2);
        return true;
    }

    public final boolean j(int i4) {
        if ((this.f4384k & (1 << i4)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i4 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void k(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4385l == null) {
            this.f4385l = VelocityTracker.obtain();
        }
        this.f4385l.addMovement(motionEvent);
        int i4 = 0;
        j jVar = this.f4392s;
        if (actionMasked == 0) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewH = h((int) x3, (int) y3);
            n(x3, y3, pointerId);
            t(viewH, pointerId);
            if ((this.f4381h[pointerId] & this.f4390q) != 0) {
                jVar.i0();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f4374a == 1) {
                l();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f4374a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i4 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i4);
                    if (j(pointerId2)) {
                        float x4 = motionEvent.getX(i4);
                        float y4 = motionEvent.getY(i4);
                        float f4 = x4 - this.f4377d[pointerId2];
                        float f5 = y4 - this.f4378e[pointerId2];
                        m(f4, f5, pointerId2);
                        if (this.f4374a != 1) {
                            View viewH2 = h((int) x4, (int) y4);
                            if (d(viewH2, f4, f5) && t(viewH2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i4++;
                }
                o(motionEvent);
                return;
            }
            if (j(this.f4376c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f4376c);
                float x5 = motionEvent.getX(iFindPointerIndex);
                float y5 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f4379f;
                int i5 = this.f4376c;
                int i6 = (int) (x5 - fArr[i5]);
                int i7 = (int) (y5 - this.f4380g[i5]);
                int left = this.f4393t.getLeft() + i6;
                int top2 = this.f4393t.getTop() + i7;
                int left2 = this.f4393t.getLeft();
                int top3 = this.f4393t.getTop();
                if (i6 != 0) {
                    left = jVar.r(this.f4393t, left);
                    WeakHashMap weakHashMap = w0.f3122a;
                    this.f4393t.offsetLeftAndRight(left - left2);
                }
                if (i7 != 0) {
                    top2 = jVar.s(this.f4393t, top2);
                    WeakHashMap weakHashMap2 = w0.f3122a;
                    this.f4393t.offsetTopAndBottom(top2 - top3);
                }
                if (i6 != 0 || i7 != 0) {
                    jVar.r0(this.f4393t, left, top2);
                }
                o(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f4374a == 1) {
                this.f4394u = true;
                jVar.s0(this.f4393t, 0.0f, 0.0f);
                this.f4394u = false;
                if (this.f4374a == 1) {
                    p(0);
                }
            }
            a();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f4374a == 1 && pointerId3 == this.f4376c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (i4 < pointerCount2) {
                    int pointerId4 = motionEvent.getPointerId(i4);
                    if (pointerId4 != this.f4376c) {
                        View viewH3 = h((int) motionEvent.getX(i4), (int) motionEvent.getY(i4));
                        View view = this.f4393t;
                        if (viewH3 == view && t(view, pointerId4)) {
                            if (this.f4376c == -1) {
                                break;
                            }
                        }
                    }
                    i4++;
                }
                l();
            }
            e(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x6 = motionEvent.getX(actionIndex);
        float y6 = motionEvent.getY(actionIndex);
        n(x6, y6, pointerId5);
        if (this.f4374a == 0) {
            t(h((int) x6, (int) y6), pointerId5);
            if ((this.f4381h[pointerId5] & this.f4390q) != 0) {
                jVar.i0();
                return;
            }
            return;
        }
        int i8 = (int) x6;
        int i9 = (int) y6;
        View view2 = this.f4393t;
        if (view2 != null && i8 >= view2.getLeft() && i8 < view2.getRight() && i9 >= view2.getTop() && i9 < view2.getBottom()) {
            t(this.f4393t, pointerId5);
        }
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f4385l;
        float f4 = this.f4386m;
        velocityTracker.computeCurrentVelocity(1000, f4);
        float xVelocity = this.f4385l.getXVelocity(this.f4376c);
        float f5 = this.f4387n;
        float fAbs = Math.abs(xVelocity);
        float f6 = 0.0f;
        if (fAbs < f5) {
            xVelocity = 0.0f;
        } else if (fAbs > f4) {
            xVelocity = xVelocity > 0.0f ? f4 : -f4;
        }
        float yVelocity = this.f4385l.getYVelocity(this.f4376c);
        float f7 = this.f4387n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f7) {
            if (fAbs2 > f4) {
                if (yVelocity <= 0.0f) {
                    f4 = -f4;
                }
                f6 = f4;
            } else {
                f6 = yVelocity;
            }
        }
        this.f4394u = true;
        this.f4392s.s0(this.f4393t, xVelocity, f6);
        this.f4394u = false;
        if (this.f4374a == 1) {
            p(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [g2.j] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(float f4, float f5, int i4) {
        boolean zC = c(f4, f5, i4, 1);
        ?? r3 = zC;
        if (c(f5, f4, i4, 4)) {
            r3 = (zC ? 1 : 0) | 4;
        }
        ?? r4 = r3;
        if (c(f4, f5, i4, 2)) {
            r4 = (r3 == true ? 1 : 0) | 2;
        }
        ?? r5 = r4;
        if (c(f5, f4, i4, 8)) {
            r5 = (r4 == true ? 1 : 0) | 8;
        }
        if (r5 != 0) {
            int[] iArr = this.f4382i;
            iArr[i4] = (iArr[i4] | r5) == true ? 1 : 0;
            this.f4392s.h0(r5, i4);
        }
    }

    public final void n(float f4, float f5, int i4) {
        float[] fArr = this.f4377d;
        if (fArr == null || fArr.length <= i4) {
            int i5 = i4 + 1;
            float[] fArr2 = new float[i5];
            float[] fArr3 = new float[i5];
            float[] fArr4 = new float[i5];
            float[] fArr5 = new float[i5];
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f4378e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f4379f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f4380g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f4381h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f4382i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f4383j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4377d = fArr2;
            this.f4378e = fArr3;
            this.f4379f = fArr4;
            this.f4380g = fArr5;
            this.f4381h = iArr;
            this.f4382i = iArr2;
            this.f4383j = iArr3;
        }
        float[] fArr9 = this.f4377d;
        this.f4379f[i4] = f4;
        fArr9[i4] = f4;
        float[] fArr10 = this.f4378e;
        this.f4380g[i4] = f5;
        fArr10[i4] = f5;
        int[] iArr7 = this.f4381h;
        int i6 = (int) f4;
        int i7 = (int) f5;
        ViewGroup viewGroup = this.f4395v;
        int i8 = i6 < viewGroup.getLeft() + this.f4388o ? 1 : 0;
        if (i7 < viewGroup.getTop() + this.f4388o) {
            i8 |= 4;
        }
        if (i6 > viewGroup.getRight() - this.f4388o) {
            i8 |= 2;
        }
        if (i7 > viewGroup.getBottom() - this.f4388o) {
            i8 |= 8;
        }
        iArr7[i4] = i8;
        this.f4384k |= 1 << i4;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i4 = 0; i4 < pointerCount; i4++) {
            int pointerId = motionEvent.getPointerId(i4);
            if (j(pointerId)) {
                float x3 = motionEvent.getX(i4);
                float y3 = motionEvent.getY(i4);
                this.f4379f[pointerId] = x3;
                this.f4380g[pointerId] = y3;
            }
        }
    }

    public final void p(int i4) {
        this.f4395v.removeCallbacks(this.f4396w);
        if (this.f4374a != i4) {
            this.f4374a = i4;
            this.f4392s.q0(i4);
            if (this.f4374a == 0) {
                this.f4393t = null;
            }
        }
    }

    public final boolean q(int i4, int i5) {
        if (this.f4394u) {
            return i(i4, i5, (int) this.f4385l.getXVelocity(this.f4376c), (int) this.f4385l.getYVelocity(this.f4376c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    public final boolean r(MotionEvent motionEvent) {
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4385l == null) {
            this.f4385l = VelocityTracker.obtain();
        }
        this.f4385l.addMovement(motionEvent);
        j jVar = this.f4392s;
        if (actionMasked == 0) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            n(x3, y3, pointerId);
            View viewH2 = h((int) x3, (int) y3);
            if (viewH2 == this.f4393t && this.f4374a == 2) {
                t(viewH2, pointerId);
            }
            if ((this.f4381h[pointerId] & this.f4390q) != 0) {
                jVar.i0();
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                n(x4, y4, pointerId2);
                int i4 = this.f4374a;
                if (i4 == 0) {
                    if ((this.f4381h[pointerId2] & this.f4390q) != 0) {
                        jVar.i0();
                    }
                } else if (i4 == 2 && (viewH = h((int) x4, (int) y4)) == this.f4393t) {
                    t(viewH, pointerId2);
                }
            } else if (actionMasked == 6) {
                e(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f4377d != null && this.f4378e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i5 = 0; i5 < pointerCount; i5++) {
                int pointerId3 = motionEvent.getPointerId(i5);
                if (j(pointerId3)) {
                    float x5 = motionEvent.getX(i5);
                    float y5 = motionEvent.getY(i5);
                    float f4 = x5 - this.f4377d[pointerId3];
                    float f5 = y5 - this.f4378e[pointerId3];
                    View viewH3 = h((int) x5, (int) y5);
                    boolean z3 = viewH3 != null && d(viewH3, f4, f5);
                    if (!z3) {
                        m(f4, f5, pointerId3);
                        if (this.f4374a != 1) {
                            break;
                        }
                    } else {
                        int left = viewH3.getLeft();
                        int iR = jVar.r(viewH3, ((int) f4) + left);
                        int top2 = viewH3.getTop();
                        int iS = jVar.s(viewH3, ((int) f5) + top2);
                        int iS2 = jVar.S(viewH3);
                        int iT = jVar.T();
                        if ((iS2 == 0 || (iS2 > 0 && iR == left)) && (iT == 0 || (iT > 0 && iS == top2))) {
                            break;
                        }
                        m(f4, f5, pointerId3);
                        if (this.f4374a != 1 || (z3 && t(viewH3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            o(motionEvent);
        }
        return this.f4374a == 1;
    }

    public final boolean s(View view, int i4, int i5) {
        this.f4393t = view;
        this.f4376c = -1;
        boolean zI = i(i4, i5, 0, 0);
        if (!zI && this.f4374a == 0 && this.f4393t != null) {
            this.f4393t = null;
        }
        return zI;
    }

    public final boolean t(View view, int i4) {
        if (view == this.f4393t && this.f4376c == i4) {
            return true;
        }
        if (view == null || !this.f4392s.L0(view, i4)) {
            return false;
        }
        this.f4376c = i4;
        b(view, i4);
        return true;
    }
}
