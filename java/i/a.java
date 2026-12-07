package i;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements v0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2183a;

    public a(Context context, int i4) {
        if (i4 != 1) {
            this.f2183a = context;
        } else {
            this.f2183a = context.getApplicationContext();
        }
    }

    @Override // v0.k
    public final void a(final e2.a aVar) {
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new v0.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: v0.n
            @Override // java.lang.Runnable
            public final void run() {
                i.a aVar2 = this.f4720c;
                e2.a aVar3 = aVar;
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                aVar2.getClass();
                try {
                    v vVarZ = g2.j.z(aVar2.f2183a);
                    if (vVarZ == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    u uVar = (u) vVarZ.f4705a;
                    synchronized (uVar.f4743d) {
                        uVar.f4745f = threadPoolExecutor2;
                    }
                    vVarZ.f4705a.a(new o(aVar3, threadPoolExecutor2));
                } catch (Throwable th) {
                    aVar3.R(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }
}
