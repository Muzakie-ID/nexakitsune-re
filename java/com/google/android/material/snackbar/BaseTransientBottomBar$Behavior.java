package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.x;
import com.google.android.material.behavior.SwipeDismissBehavior;
import i.h;
import z1.c;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f983i = new c(this);

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, y.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        c cVar = this.f983i;
        cVar.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (h.f2198e == null) {
                    h.f2198e = new h(7);
                }
                h hVar = h.f2198e;
                x.q(cVar.f5321b);
                synchronized (hVar.f2199a) {
                    x.q(hVar.f2201c);
                }
            }
        } else if (coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (h.f2198e == null) {
                h.f2198e = new h(7);
            }
            h hVar2 = h.f2198e;
            x.q(cVar.f5321b);
            hVar2.j();
        }
        return super.k(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean w(View view) {
        this.f983i.getClass();
        return view instanceof i2.c;
    }
}
