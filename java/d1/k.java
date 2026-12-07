package d1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q.h f1274a = new q.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f1275b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a2.f f1276c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? i.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static a2.f b() {
        a2.f fVar = new a2.f();
        f1276c = fVar;
        q.h hVar = f1274a;
        hVar.getClass();
        if (q.g.f4217f.l(hVar, null, fVar)) {
            q.g.b(hVar);
        }
        return f1276c;
    }

    public static void c(Context context, boolean z3) {
        j jVarA;
        int i4;
        if (z3 || f1276c == null) {
            synchronized (f1275b) {
                if (!z3) {
                    try {
                        if (f1276c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 28 && i5 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i6 = 0;
                    boolean z4 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z5 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                jVarA = j.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            jVarA = null;
                        }
                        if (jVarA != null && jVarA.f1272c == jA && (i4 = jVarA.f1271b) != 2) {
                            i6 = i4;
                        } else if (z4) {
                            i6 = 1;
                        } else if (z5) {
                            i6 = 2;
                        }
                        if (z3 && z5 && i6 != 1) {
                            i6 = 2;
                        }
                        j jVar = new j(1, (jVarA == null || jVarA.f1271b != 2 || i6 != 1 || length >= jVarA.f1273d) ? i6 : 3, jA, length2);
                        if (jVarA == null || !jVarA.equals(jVar)) {
                            try {
                                jVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
