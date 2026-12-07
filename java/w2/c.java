package w2;

import c3.p;
import v2.e;
import v2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends x2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f4958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4959h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, j jVar, p pVar, Object obj) {
        super(eVar, jVar);
        this.f4958g = pVar;
        this.f4959h = obj;
        g2.j.o(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // x2.a
    public final Object h(Object obj) {
        int i4 = this.f4957f;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f4957f = 2;
            e2.a.m0(obj);
            return obj;
        }
        this.f4957f = 1;
        e2.a.m0(obj);
        p pVar = this.f4958g;
        g2.j.o(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        e2.a.h(pVar);
        return pVar.e(this.f4959h, this);
    }
}
