package d0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import f.r0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k.a0;
import k.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r0 f1220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p.f f1221b;

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            f1220a = new l();
        } else if (i4 >= 28) {
            f1220a = new k();
        } else if (i4 >= 26) {
            f1220a = new j();
        } else if (i4 < 24) {
            f1220a = new h();
        } else {
            Method method = i.f1229e;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f1220a = new i();
            } else {
                f1220a = new h();
            }
        }
        f1221b = new p.f(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    public static Typeface a(Context context, c0.f fVar, Resources resources, int i4, String str, int i5, int i6, g2.j jVar, boolean z3) {
        Typeface typefaceQ;
        Typeface typefaceCreate;
        Typeface typeface;
        int i7 = -3;
        if (fVar instanceof c0.i) {
            c0.i iVar = (c0.i) fVar;
            String str2 = iVar.f729d;
            typefaceQ = null;
            int i8 = 0;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (jVar != null) {
                    jVar.i(typefaceCreate);
                }
                return typefaceCreate;
            }
            int i9 = 1;
            boolean z4 = !z3 ? jVar != null : iVar.f728c != 0;
            int i10 = z3 ? iVar.f727b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            r0 r0Var = new r0(jVar);
            r rVar = iVar.f726a;
            a0 a0Var = new a0(r0Var, 4, handler);
            if (z4) {
                p.f fVar2 = h0.h.f2156a;
                String str3 = ((String) rVar.f2913g) + "-" + i6;
                typeface = (Typeface) h0.h.f2156a.a(str3);
                if (typeface != null) {
                    ((Handler) a0Var.f2620c).post(new h0.a(a0Var, (r0) a0Var.f2619b, typeface, i8));
                    typefaceQ = typeface;
                } else if (i10 == -1) {
                    h0.g gVarA = h0.h.a(str3, context, rVar, i6);
                    a0Var.u(gVarA);
                    typefaceQ = gVarA.f2154a;
                } else {
                    try {
                        try {
                            try {
                                h0.g gVar = (h0.g) h0.h.f2157b.submit(new h0.e(str3, context, rVar, i6, 0)).get(i10, TimeUnit.MILLISECONDS);
                                a0Var.u(gVar);
                                typefaceQ = gVar.f2154a;
                            } catch (InterruptedException e4) {
                                throw e4;
                            }
                        } catch (ExecutionException e5) {
                            throw new RuntimeException(e5);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) a0Var.f2620c).post(new a.h(i7, 3, a0Var, (r0) a0Var.f2619b));
                    }
                }
            } else {
                p.f fVar3 = h0.h.f2156a;
                String str4 = ((String) rVar.f2913g) + "-" + i6;
                typeface = (Typeface) h0.h.f2156a.a(str4);
                if (typeface != null) {
                    ((Handler) a0Var.f2620c).post(new h0.a(a0Var, (r0) a0Var.f2619b, typeface, i8));
                    typefaceQ = typeface;
                } else {
                    h0.f fVar4 = new h0.f(i8, a0Var);
                    synchronized (h0.h.f2158c) {
                        try {
                            p.k kVar = h0.h.f2159d;
                            ArrayList arrayList = (ArrayList) kVar.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(fVar4);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(fVar4);
                                kVar.put(str4, arrayList2);
                                h0.h.f2157b.execute(new h0.a(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new h0.e(str4, context, rVar, i6, 1), new h0.f(i9, str4), 2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceQ = f1220a.q(context, (c0.g) fVar, resources, i6);
            if (jVar != null) {
                if (typefaceQ != null) {
                    jVar.i(typefaceQ);
                } else {
                    jVar.g(-3);
                }
            }
        }
        if (typefaceQ != null) {
            f1221b.b(b(resources, i4, str, i5, i6), typefaceQ);
        }
        return typefaceQ;
    }

    public static String b(Resources resources, int i4, String str, int i5, int i6) {
        return resources.getResourcePackageName(i4) + '-' + str + '-' + i5 + '-' + i4 + '-' + i6;
    }
}
