package p2;

import android.view.View;
import com.nexa_kitsune.amTcc.AmActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3.a f4032b;

    public /* synthetic */ b(c3.a aVar, int i4) {
        this.f4031a = i4;
        this.f4032b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f4031a;
        c3.a aVar = this.f4032b;
        switch (i4) {
            case 0:
                int i5 = AmActivity.H;
                g2.j.q(aVar, "$aksi");
                aVar.a();
                break;
            default:
                int i6 = AmActivity.H;
                g2.j.q(aVar, "$aksi");
                aVar.a();
                break;
        }
    }
}
