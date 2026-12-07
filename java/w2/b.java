package w2;

import c3.p;
import g2.j;
import v2.e;
import x2.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f4955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4956f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj, e eVar, p pVar) {
        super(eVar);
        this.f4955e = pVar;
        this.f4956f = obj;
        j.o(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // x2.a
    public final Object h(Object obj) {
        int i4 = this.f4954d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f4954d = 2;
            e2.a.m0(obj);
            return obj;
        }
        this.f4954d = 1;
        e2.a.m0(obj);
        p pVar = this.f4955e;
        j.o(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        e2.a.h(pVar);
        return pVar.e(this.f4956f, this);
    }
}
