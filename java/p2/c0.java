package p2;

import com.nexa_kitsune.DraftCleaner;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import k3.t0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f4040i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(AmProjectActivity amProjectActivity, String str, v2.e eVar) {
        super(eVar);
        this.f4039h = amProjectActivity;
        this.f4040i = str;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new c0(this.f4039h, this.f4040i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((c0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        String message;
        AmProjectActivity amProjectActivity = this.f4039h;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f4038g;
        if (i4 == 0) {
            e2.a.m0(obj);
            boolean zBersihkanDraftNative = DraftCleaner.f1118a.bersihkanDraftNative();
            try {
                String str = this.f4040i;
                m mVar = q0.f4124a;
                String str2 = amProjectActivity.f1204w;
                if (str2 == null) {
                    g2.j.K0("projectId");
                    throw null;
                }
                message = e2.a.j0(amProjectActivity, str, q0.b(amProjectActivity, str2), amProjectActivity.F);
                p3.d dVar = k3.v.f3437a;
                t0 t0Var = o3.m.f3951a;
                b0 b0Var = new b0(amProjectActivity, message, null, zBersihkanDraftNative);
                this.f4038g = 1;
                if (e2.a.o0(t0Var, b0Var, this) == aVar) {
                    return aVar;
                }
            } catch (Throwable th) {
                message = th.getMessage();
                if (message == null) {
                    message = "Gagal menyuntik sound";
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        return s2.g.f4412a;
    }
}
