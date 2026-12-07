package p2;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.TextView;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4129a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f4130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f4131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f4133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f4134f;

    public /* synthetic */ r(SharedPreferences sharedPreferences, u uVar, AmProjectActivity amProjectActivity, TextView textView, TextView textView2) {
        this.f4130b = sharedPreferences;
        this.f4131c = uVar;
        this.f4132d = amProjectActivity;
        this.f4133e = textView;
        this.f4134f = textView2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        int i4 = this.f4129a;
        TextView textView = this.f4134f;
        TextView textView2 = this.f4133e;
        AmProjectActivity amProjectActivity = this.f4132d;
        u uVar = this.f4131c;
        SharedPreferences sharedPreferences = this.f4130b;
        switch (i4) {
            case 0:
                int i5 = AmProjectActivity.f1201c0;
                g2.j.q(amProjectActivity, "this$0");
                g2.j.q(uVar, "$item");
                g2.j.q(sharedPreferences, "$prefs");
                g2.j.q(textView2, "$txtStatus");
                g2.j.q(textView, "$btnReset");
                amProjectActivity.X = new y(amProjectActivity, uVar, sharedPreferences, textView2, textView);
                amProjectActivity.x(false);
                break;
            default:
                int i6 = AmProjectActivity.f1201c0;
                g2.j.q(sharedPreferences, "$prefs");
                g2.j.q(uVar, "$item");
                g2.j.q(amProjectActivity, "this$0");
                g2.j.q(textView2, "$txtStatus");
                g2.j.q(textView, "$btnReset");
                sharedPreferences.edit().remove(uVar.f4139a).apply();
                AmProjectActivity.t(sharedPreferences, uVar, amProjectActivity, textView2, textView);
                break;
        }
    }

    public /* synthetic */ r(AmProjectActivity amProjectActivity, u uVar, SharedPreferences sharedPreferences, TextView textView, TextView textView2) {
        this.f4132d = amProjectActivity;
        this.f4131c = uVar;
        this.f4130b = sharedPreferences;
        this.f4133e = textView;
        this.f4134f = textView2;
    }
}
