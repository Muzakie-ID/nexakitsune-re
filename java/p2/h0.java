package p2;

import android.net.Uri;
import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Uri f4071i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AmProjectActivity amProjectActivity, Uri uri, v2.e eVar) {
        super(eVar);
        this.f4070h = amProjectActivity;
        this.f4071i = uri;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new h0(this.f4070h, this.f4071i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((h0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) throws Throwable {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f4069g;
        AmProjectActivity amProjectActivity = this.f4070h;
        if (i4 == 0) {
            e2.a.m0(obj);
            p3.c cVar = k3.v.f3438b;
            g0 g0Var = new g0(amProjectActivity, this.f4071i, null);
            this.f4069g = 1;
            obj = e2.a.o0(cVar, g0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        Object obj2 = ((s2.c) obj).f4407c;
        if (!(obj2 instanceof s2.b)) {
            String str = "Sound: " + ((l0) obj2).f4090a;
            int i5 = AmProjectActivity.f1201c0;
            amProjectActivity.N(amProjectActivity.E(), "SND_OK", str);
            Toast.makeText(amProjectActivity, "Sound ditambahkan", 0).show();
            amProjectActivity.M();
        }
        Throwable thA = s2.c.a(obj2);
        if (thA != null) {
            String message = thA.getMessage();
            if (message == null) {
                message = "Failed to read sound";
            }
            int i6 = AmProjectActivity.f1201c0;
            amProjectActivity.N(amProjectActivity.C(), "ERR_1007", message);
            String message2 = thA.getMessage();
            if (message2 == null) {
                message2 = "Gagal membaca sound";
            }
            Toast.makeText(amProjectActivity, message2, 1).show();
        }
        return s2.g.f4412a;
    }
}
