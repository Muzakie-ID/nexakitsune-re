package o1;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VelocityTracker f3620g;

    @Override // y.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f3619f < 0) {
            this.f3619f = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f3616c) {
            int i4 = this.f3617d;
            if (i4 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i4)) == -1) {
                return false;
            }
            int y3 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y3 - this.f3618e) > this.f3619f) {
                this.f3618e = y3;
                return true;
            }
        }
        if (motionEvent.getActionMasked() != 0) {
            VelocityTracker velocityTracker = this.f3620g;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return false;
        }
        this.f3617d = -1;
        motionEvent.getX();
        motionEvent.getY();
        x.m(view);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    @Override // y.b
    public final boolean v(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f3617d);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                this.f3618e = (int) motionEvent.getY(iFindPointerIndex);
                x.q(view);
                throw null;
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i4 = motionEvent.getActionIndex() != 0 ? 0 : 1;
                    this.f3617d = motionEvent.getPointerId(i4);
                    this.f3618e = (int) (motionEvent.getY(i4) + 0.5f);
                }
            }
            velocityTracker = this.f3620g;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return this.f3616c;
        }
        VelocityTracker velocityTracker2 = this.f3620g;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
            this.f3620g.computeCurrentVelocity(1000);
            this.f3620g.getYVelocity(this.f3617d);
            x.q(view);
            throw null;
        }
        this.f3616c = false;
        this.f3617d = -1;
        VelocityTracker velocityTracker3 = this.f3620g;
        if (velocityTracker3 != null) {
            velocityTracker3.recycle();
            this.f3620g = null;
        }
        velocityTracker = this.f3620g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return this.f3616c;
    }
}
