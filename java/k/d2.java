package k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class d2 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f2673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c2 f2674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c2 f2675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f2678i = new int[2];

    public d2(View view) {
        this.f2673d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f2670a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f2671b = tapTimeout;
        this.f2672c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        c2 c2Var = this.f2675f;
        View view = this.f2673d;
        if (c2Var != null) {
            view.removeCallbacks(c2Var);
        }
        c2 c2Var2 = this.f2674e;
        if (c2Var2 != null) {
            view.removeCallbacks(c2Var2);
        }
    }

    public abstract j.g0 b();

    public abstract boolean c();

    public boolean d() {
        j.g0 g0VarB = b();
        if (g0VarB == null || !g0VarB.b()) {
            return true;
        }
        g0VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z3;
        a2 a2VarF;
        boolean z4 = this.f2676g;
        View view2 = this.f2673d;
        if (z4) {
            j.g0 g0VarB = b();
            if (g0VarB != null && g0VarB.b() && (a2VarF = g0VarB.f()) != null && a2VarF.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f2678i;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                a2VarF.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = a2VarF.b(motionEventObtainNoHistory, this.f2677h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z5 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z5) {
                    z3 = true;
                } else if (d()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else if (d()) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f2677h = motionEvent.getPointerId(0);
                    if (this.f2674e == null) {
                        this.f2674e = new c2(this, 0);
                    }
                    view2.postDelayed(this.f2674e, this.f2671b);
                    if (this.f2675f == null) {
                        this.f2675f = new c2(this, 1);
                    }
                    view2.postDelayed(this.f2675f, this.f2672c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f2677h);
                    if (iFindPointerIndex >= 0) {
                        float x3 = motionEvent.getX(iFindPointerIndex);
                        float y3 = motionEvent.getY(iFindPointerIndex);
                        float f4 = this.f2670a;
                        float f5 = -f4;
                        if (x3 < f5 || y3 < f5 || x3 >= (view2.getRight() - view2.getLeft()) + f4 || y3 >= (view2.getBottom() - view2.getTop()) + f4) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z3 = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z3 = false;
            } else {
                z3 = false;
            }
            if (z3) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f2676g = z3;
        return z3 || z4;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f2676g = false;
        this.f2677h = -1;
        c2 c2Var = this.f2674e;
        if (c2Var != null) {
            this.f2673d.removeCallbacks(c2Var);
        }
    }
}
