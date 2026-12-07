package androidx.lifecycle;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class f implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f499c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f501e;

    public f(v0.m mVar, s sVar) {
        g2.j.q(mVar, "defaultLifecycleObserver");
        this.f500d = mVar;
        this.f501e = sVar;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, l lVar) {
        int i4 = this.f499c;
        Object obj = this.f500d;
        Object obj2 = this.f501e;
        switch (i4) {
            case 0:
                switch (e.f498a[lVar.ordinal()]) {
                    case 1:
                        ((v0.m) obj).getClass();
                        break;
                    case 2:
                        ((v0.m) obj).getClass();
                        break;
                    case 3:
                        v0.m mVar = (v0.m) obj;
                        mVar.f4719d.getClass();
                        (Build.VERSION.SDK_INT >= 28 ? v0.b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new v0.p(), 500L);
                        mVar.f4718c.b(mVar);
                        break;
                    case 4:
                        ((v0.m) obj).getClass();
                        break;
                    case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                        ((v0.m) obj).getClass();
                        break;
                    case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                        ((v0.m) obj).getClass();
                        break;
                    case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                s sVar = (s) obj2;
                if (sVar != null) {
                    sVar.a(uVar, lVar);
                    return;
                }
                return;
            default:
                HashMap map = ((a) obj2).f475a;
                a.a((List) map.get(lVar), uVar, lVar, obj);
                a.a((List) map.get(l.ON_ANY), uVar, lVar, obj);
                return;
        }
    }

    public f(Object obj) {
        this.f500d = obj;
        this.f501e = c.f493c.b(obj.getClass());
    }
}
