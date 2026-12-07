package v0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.MappedByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class u implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k.r f4741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g2.e f4742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f4744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f4745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f4746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e2.a f4747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p0.a f4748i;

    public u(Context context, k.r rVar) {
        g2.e eVar = v.f4749d;
        this.f4743d = new Object();
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        this.f4740a = context.getApplicationContext();
        this.f4741b = rVar;
        this.f4742c = eVar;
    }

    @Override // v0.k
    public final void a(e2.a aVar) {
        synchronized (this.f4743d) {
            this.f4747h = aVar;
        }
        c();
    }

    public final void b() {
        synchronized (this.f4743d) {
            try {
                this.f4747h = null;
                p0.a aVar = this.f4748i;
                if (aVar != null) {
                    g2.e eVar = this.f4742c;
                    Context context = this.f4740a;
                    eVar.getClass();
                    context.getContentResolver().unregisterContentObserver(aVar);
                    this.f4748i = null;
                }
                Handler handler = this.f4744e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f4744e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f4746g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f4745f = null;
                this.f4746g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f4743d) {
            try {
                if (this.f4747h == null) {
                    return;
                }
                if (this.f4745f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f4746g = threadPoolExecutor;
                    this.f4745f = threadPoolExecutor;
                }
                final int i4 = 0;
                this.f4745f.execute(new Runnable(this) { // from class: v0.t

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ u f4739d;

                    {
                        this.f4739d = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                u uVar = this.f4739d;
                                synchronized (uVar.f4743d) {
                                    try {
                                        if (uVar.f4747h == null) {
                                            return;
                                        }
                                        try {
                                            h0.i iVarD = uVar.d();
                                            int i5 = iVarD.f2164e;
                                            if (i5 == 2) {
                                                synchronized (uVar.f4743d) {
                                                }
                                            }
                                            if (i5 != 0) {
                                                throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                                            }
                                            try {
                                                int i6 = g0.l.f2002a;
                                                g0.k.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                                g2.e eVar = uVar.f4742c;
                                                Context context = uVar.f4740a;
                                                eVar.getClass();
                                                Typeface typefaceR = d0.g.f1220a.r(context, new h0.i[]{iVarD}, 0);
                                                MappedByteBuffer mappedByteBufferR = d3.g.r(uVar.f4740a, iVarD.f2160a);
                                                if (mappedByteBufferR == null || typefaceR == null) {
                                                    throw new RuntimeException("Unable to open file.");
                                                }
                                                try {
                                                    g0.k.a("EmojiCompat.MetadataRepo.create");
                                                    i.h hVar = new i.h(typefaceR, g2.j.x0(mappedByteBufferR));
                                                    g0.k.b();
                                                    g0.k.b();
                                                    synchronized (uVar.f4743d) {
                                                        try {
                                                            e2.a aVar = uVar.f4747h;
                                                            if (aVar != null) {
                                                                aVar.S(hVar);
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                        break;
                                                    }
                                                    uVar.b();
                                                    return;
                                                } catch (Throwable th2) {
                                                    int i7 = g0.l.f2002a;
                                                    g0.k.b();
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                int i8 = g0.l.f2002a;
                                                g0.k.b();
                                                throw th3;
                                            }
                                            break;
                                        } catch (Throwable th4) {
                                            synchronized (uVar.f4743d) {
                                                try {
                                                    e2.a aVar2 = uVar.f4747h;
                                                    if (aVar2 != null) {
                                                        aVar2.R(th4);
                                                    }
                                                    uVar.b();
                                                    return;
                                                } catch (Throwable th5) {
                                                    throw th5;
                                                }
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                            default:
                                this.f4739d.c();
                                return;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final h0.i d() throws Throwable {
        try {
            g2.e eVar = this.f4742c;
            Context context = this.f4740a;
            k.r rVar = this.f4741b;
            eVar.getClass();
            f.i iVarA = h0.d.a(context, rVar);
            int i4 = iVarA.f1468a;
            if (i4 != 0) {
                throw new RuntimeException("fetchFonts failed (" + i4 + ")");
            }
            h0.i[] iVarArr = (h0.i[]) iVarA.f1469b;
            if (iVarArr == null || iVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return iVarArr[0];
        } catch (PackageManager.NameNotFoundException e4) {
            throw new RuntimeException("provider not found", e4);
        }
    }
}
