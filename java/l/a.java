package l;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3445c;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i4 = this.f3445c;
        runnable.run();
    }
}
