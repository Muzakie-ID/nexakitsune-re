package h0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k.r;
import top.niunaijun.blackbox.core.system.user.BUserHandle;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p.f f2156a = new p.f(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f2157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p.k f2159d;

    static {
        k kVar = new k();
        kVar.f2166a = "fonts-androidx";
        kVar.f2167b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, BUserHandle.AID_APP_START, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), kVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f2157b = threadPoolExecutor;
        f2158c = new Object();
        f2159d = new p.k();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[EDGE_INSN: B:10:0x001e->B:26:0x003f BREAK  A[LOOP:0: B:18:0x002e->B:24:0x003b]] */
    public static g a(String str, Context context, r rVar, int i4) throws Throwable {
        p.f fVar = f2156a;
        Typeface typeface = (Typeface) fVar.a(str);
        if (typeface != null) {
            return new g(typeface);
        }
        try {
            f.i iVarA = d.a(context, rVar);
            int i5 = 1;
            Object obj = iVarA.f1469b;
            int i6 = iVarA.f1468a;
            if (i6 == 0) {
                i[] iVarArr = (i[]) obj;
                if (iVarArr != null && iVarArr.length != 0) {
                    int length = iVarArr.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length) {
                            i5 = 0;
                            break;
                        }
                        int i8 = iVarArr[i7].f2164e;
                        if (i8 != 0) {
                            if (i8 >= 0) {
                                i5 = i8;
                                break;
                            }
                            i5 = -3;
                            break;
                        }
                        i7++;
                    }
                }
            } else {
                if (i6 != 1) {
                    i5 = -3;
                    break;
                }
                i5 = -2;
            }
            if (i5 != 0) {
                return new g(i5);
            }
            Typeface typefaceR = d0.g.f1220a.r(context, (i[]) obj, i4);
            if (typefaceR == null) {
                return new g(-3);
            }
            fVar.b(str, typefaceR);
            return new g(typefaceR);
        } catch (PackageManager.NameNotFoundException unused) {
            return new g(-1);
        }
    }
}
