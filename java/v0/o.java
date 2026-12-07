package v0;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2.a f4723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f4724e;

    public o(e2.a aVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f4723d = aVar;
        this.f4724e = threadPoolExecutor;
    }

    @Override // e2.a
    public final void R(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f4724e;
        try {
            this.f4723d.R(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // e2.a
    public final void S(i.h hVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f4724e;
        try {
            this.f4723d.S(hVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
