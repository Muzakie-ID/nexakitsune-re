package f;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f1498a = new p0(new q0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f1499b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g0.g f1500c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static g0.g f1501d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f1502e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f1503f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p.c f1504g = new p.c(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f1505h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f1506i = new Object();

    public static boolean c(Context context) {
        if (f1502e == null) {
            try {
                int i4 = n0.f1488a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) n0.class), Build.VERSION.SDK_INT >= 24 ? m0.a() | 128 : 640).metaData;
                if (bundle != null) {
                    f1502e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f1502e = Boolean.FALSE;
            }
        }
        return f1502e.booleanValue();
    }

    public static void f(r rVar) {
        synchronized (f1505h) {
            try {
                Iterator it = f1504g.iterator();
                while (it.hasNext()) {
                    r rVar2 = (r) ((WeakReference) it.next()).get();
                    if (rVar2 == rVar || rVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(int i4) {
        if (i4 != -1 && i4 != 0 && i4 != 1 && i4 != 2 && i4 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (f1499b != i4) {
            f1499b = i4;
            synchronized (f1505h) {
                try {
                    Iterator it = f1504g.iterator();
                    while (it.hasNext()) {
                        r rVar = (r) ((WeakReference) it.next()).get();
                        if (rVar != null) {
                            ((g0) rVar).o(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean i(int i4);

    public abstract void j(int i4);

    public abstract void k(View view);

    public abstract void l(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void n(CharSequence charSequence);
}
