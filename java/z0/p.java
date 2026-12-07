package z0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f5195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f5196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e2.a f5197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c.c f5198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f5199e;

    public p(r rVar, o oVar, AtomicReference atomicReference, d.b bVar, n0.d dVar) {
        this.f5199e = rVar;
        this.f5195a = oVar;
        this.f5196b = atomicReference;
        this.f5197c = bVar;
        this.f5198d = dVar;
    }

    public final void a() {
        StringBuilder sb = new StringBuilder("fragment_");
        r rVar = this.f5199e;
        sb.append(rVar.f5230e);
        sb.append("_rq#");
        sb.append(rVar.Q.getAndIncrement());
        String string = sb.toString();
        o oVar = this.f5195a;
        oVar.getClass();
        r rVar2 = oVar.f5189a;
        u uVar = rVar2.f5244s;
        this.f5196b.set((uVar instanceof c.j ? uVar.f5266j.f47k : rVar2.E().f47k).c(string, rVar, this.f5197c, this.f5198d));
    }
}
