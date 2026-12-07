package p2;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.Toast;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4123b;

    public /* synthetic */ q(AmProjectActivity amProjectActivity, int i4) {
        this.f4122a = i4;
        this.f4123b = amProjectActivity;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i4 = this.f4122a;
        AmProjectActivity amProjectActivity = this.f4123b;
        switch (i4) {
            case 0:
                int i5 = AmProjectActivity.f1201c0;
                g2.j.q(amProjectActivity, "this$0");
                ((SharedPreferences) amProjectActivity.f1202a0.a()).edit().clear().apply();
                Toast.makeText(amProjectActivity, "Pilihan galeri direset", 0).show();
                break;
            default:
                int i6 = AmProjectActivity.f1201c0;
                g2.j.q(amProjectActivity, "this$0");
                ((SharedPreferences) amProjectActivity.f1202a0.a()).edit().clear().apply();
                Toast.makeText(amProjectActivity, "Pilihan galeri direset", 0).show();
                break;
        }
        return true;
    }
}
