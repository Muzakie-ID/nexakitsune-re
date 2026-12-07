package p2;

import android.net.Uri;
import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmActivity;

/* JADX INFO: loaded from: classes.dex */
public final class e extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AmActivity f4046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Uri f4047i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AmActivity amActivity, Uri uri, v2.e eVar) {
        super(eVar);
        this.f4046h = amActivity;
        this.f4047i = uri;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new e(this.f4046h, this.f4047i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((e) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) throws Throwable {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f4045g;
        AmActivity amActivity = this.f4046h;
        if (i4 == 0) {
            e2.a.m0(obj);
            p3.c cVar = k3.v.f3438b;
            d dVar = new d(amActivity, this.f4047i, null);
            this.f4045g = 1;
            obj = e2.a.o0(cVar, dVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        if (((o0) obj) == null) {
            Toast.makeText(amActivity, "Gagal membaca file XML", 0).show();
        } else {
            Toast.makeText(amActivity, "Proyek ditambahkan", 0).show();
            int i5 = AmActivity.H;
            amActivity.B();
        }
        return s2.g.f4412a;
    }
}
