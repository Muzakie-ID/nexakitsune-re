package k;

import android.app.Application;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2770e;

    public /* synthetic */ j(Object obj, int i4, Object obj2) {
        this.f2768c = i4;
        this.f2770e = obj;
        this.f2769d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        j.m mVar;
        int i4 = this.f2768c;
        int i5 = 0;
        Object obj = this.f2770e;
        switch (i4) {
            case 0:
                m mVar2 = (m) obj;
                j.o oVar = mVar2.f2786c;
                if (oVar != null && (mVar = oVar.f2433e) != null) {
                    mVar.g(oVar);
                }
                View view = (View) mVar2.f2791h;
                if (view != null && view.getWindowToken() != null) {
                    h hVar = (h) this.f2769d;
                    if (hVar.b()) {
                        mVar2.f2802s = (h) this.f2769d;
                    } else if (hVar.f2344f != null) {
                        hVar.d(0, 0, false, false);
                        mVar2.f2802s = (h) this.f2769d;
                    }
                }
                mVar2.f2804u = null;
                return;
            case 1:
                ((a0.h) this.f2769d).f81a = obj;
                return;
            case 2:
                ((Application) this.f2769d).unregisterActivityLifecycleCallbacks((a0.h) obj);
                return;
            case 3:
                try {
                    Method method = a0.i.f90d;
                    if (method != null) {
                        method.invoke(this.f2769d, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        a0.i.f91e.invoke(this.f2769d, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e4) {
                    if (e4.getClass() == RuntimeException.class && e4.getMessage() != null && e4.getMessage().startsWith("Unable to stop")) {
                        throw e4;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 4:
                z0.s0.b((ArrayList) this.f2769d, 4);
                return;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                ((z0.g) this.f2769d).b();
                return;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                ((z0.e1) this.f2769d).c();
                return;
        }
        while (true) {
            try {
                ((Runnable) this.f2769d).run();
            } catch (Throwable th2) {
                e2.a.C(v2.k.f4773c, th2);
            }
            o3.f fVar = (o3.f) obj;
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = o3.f.f3933j;
            Runnable runnableF = fVar.f();
            if (runnableF == null) {
                return;
            }
            this.f2769d = runnableF;
            i5++;
            if (i5 >= 16) {
                k3.k kVar = fVar.f3934e;
                if (kVar.e()) {
                    kVar.d(fVar, this);
                    return;
                }
            }
        }
    }

    public /* synthetic */ j(Object obj, Object obj2, int i4) {
        this.f2768c = i4;
        this.f2769d = obj;
        this.f2770e = obj2;
    }
}
