package o2;

import android.widget.Toast;
import com.nexa_kitsune.NexSyncActivity;

/* JADX INFO: loaded from: classes.dex */
public final class x1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f3904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3905i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(boolean z3, NexSyncActivity nexSyncActivity, v2.e eVar) {
        super(eVar);
        this.f3904h = z3;
        this.f3905i = nexSyncActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new x1(this.f3904h, this.f3905i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((x1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) throws Throwable {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3903g;
        s2.g gVar = s2.g.f4412a;
        if (i4 == 0) {
            e2.a.m0(obj);
            boolean z3 = this.f3904h;
            NexSyncActivity nexSyncActivity = this.f3905i;
            if (z3) {
                this.f3903g = 1;
                int i5 = NexSyncActivity.H;
                nexSyncActivity.getClass();
                Object objO0 = e2.a.o0(k3.v.f3438b, new w1(nexSyncActivity, null), this);
                if (objO0 != aVar) {
                    objO0 = gVar;
                }
                if (objO0 == aVar) {
                    return aVar;
                }
            } else {
                Toast.makeText(nexSyncActivity, "Root ditolak", 1).show();
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        return gVar;
    }
}
