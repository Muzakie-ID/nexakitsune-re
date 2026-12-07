package p2;

import android.app.Dialog;
import android.widget.TextView;
import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmActivity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Dialog f4065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AmActivity f4066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f4067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ TextView f4068k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Dialog dialog, AmActivity amActivity, String str, TextView textView, v2.e eVar) {
        super(eVar);
        this.f4065h = dialog;
        this.f4066i = amActivity;
        this.f4067j = str;
        this.f4068k = textView;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new h(this.f4065h, this.f4066i, this.f4067j, this.f4068k, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((h) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        String str;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f4064g;
        AmActivity amActivity = this.f4066i;
        Dialog dialog = this.f4065h;
        try {
            if (i4 == 0) {
                e2.a.m0(obj);
                p3.c cVar = k3.v.f3438b;
                g gVar = new g(amActivity, this.f4067j, this.f4068k, null);
                this.f4064g = 1;
                obj = e2.a.o0(cVar, gVar, this);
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
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception unused) {
            }
            if (!(obj2 instanceof s2.b)) {
                List list = (List) obj2;
                if (list.size() > 1) {
                    str = list.size() + " proyek ditambahkan";
                } else {
                    str = "Proyek ditambahkan";
                }
                Toast.makeText(amActivity, str, 0).show();
                int i5 = AmActivity.H;
                amActivity.B();
            }
            Throwable thA = s2.c.a(obj2);
            if (thA != null) {
                String message = thA.getMessage();
                if (message == null) {
                    message = "Gagal import link";
                }
                Toast.makeText(amActivity, message, 1).show();
            }
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception unused2) {
            }
            return s2.g.f4412a;
        } catch (Throwable th) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception unused3) {
            }
            throw th;
        }
    }
}
