package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f.r0;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;
import l0.i;
import p1.a;
import s0.e;
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f772d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f773e = 0.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f774f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f775g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f776h = new a(this);

    @Override // y.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zO = this.f770b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zO = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f770b = zO;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f770b = false;
        }
        if (!zO) {
            return false;
        }
        if (this.f769a == null) {
            this.f769a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f776h);
        }
        return !this.f771c && this.f769a.r(motionEvent);
    }

    @Override // y.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i4) {
        WeakHashMap weakHashMap = w0.f3122a;
        if (f0.c(view) == 0) {
            f0.s(view, 1);
            w0.i(view, 1048576);
            w0.g(view, 0);
            if (w(view)) {
                w0.j(view, i.f3461l, new r0(26, this));
            }
        }
        return false;
    }

    @Override // y.b
    public final boolean v(View view, MotionEvent motionEvent) {
        if (this.f769a == null) {
            return false;
        }
        if (this.f771c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f769a.k(motionEvent);
        return true;
    }

    public boolean w(View view) {
        return true;
    }
}
