package f;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f1490d;

    public /* synthetic */ o(Context context, int i4) {
        this.f1489c = i4;
        this.f1490d = context;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    @Override // java.lang.Runnable
    public final void run() {
        g0.g gVar;
        Object systemService;
        Context context;
        int i4 = this.f1489c;
        Context context2 = this.f1490d;
        switch (i4) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (g0.b.a()) {
                            Iterator it = r.f1504g.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    r rVar = (r) ((WeakReference) it.next()).get();
                                    if (rVar != null && (context = ((g0) rVar).f1425k) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                gVar = new g0.g(new g0.j(q.a(systemService)));
                            } else {
                                gVar = g0.g.f1996b;
                            }
                        } else {
                            gVar = r.f1500c;
                            if (gVar == null) {
                                gVar = g0.g.f1996b;
                            }
                        }
                        if (gVar.f1997a.isEmpty()) {
                            String strM = k3.p.m(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                q.b(systemService2, p.a(strM));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                r.f1503f = true;
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new o(context2, 2));
                break;
            default:
                d1.e.p(context2, new l.a(5), d1.e.f1259a, false);
                break;
        }
    }
}
