package o2;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.Toast;
import com.nexa_kitsune.AboutActivity;
import com.nexa_kitsune.HomeActivity;
import com.nexa_kitsune.MediaHelper;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3629c;

    public /* synthetic */ a(Context context, String str) {
        this.f3627a = 4;
        this.f3629c = str;
        this.f3628b = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i4 = this.f3627a;
        Object obj = this.f3629c;
        Object obj2 = this.f3628b;
        switch (i4) {
            case 0:
                AboutActivity aboutActivity = (AboutActivity) obj2;
                int i5 = AboutActivity.f1089w;
                g2.j.q(aboutActivity, "this$0");
                aboutActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) obj)));
                return;
            case 1:
                HomeActivity homeActivity = (HomeActivity) obj2;
                ImageButton imageButton = (ImageButton) obj;
                int i6 = HomeActivity.A;
                g2.j.q(homeActivity, "this$0");
                boolean z3 = !homeActivity.f1136w;
                homeActivity.f1136w = z3;
                imageButton.setImageResource(z3 ? R.drawable.ic_save : R.drawable.ic_edit);
                Toast.makeText(homeActivity, homeActivity.f1136w ? "Geser posisi menu" : "Posisi disimpan!", 0).show();
                c1 c1Var = homeActivity.f1137x;
                if (c1Var == null) {
                    g2.j.K0("homeAdapter");
                    throw null;
                }
                c1Var.f3667g = homeActivity.f1136w;
                c1Var.c();
                return;
            case 2:
                c1 c1Var2 = (c1) obj2;
                q2 q2Var = (q2) obj;
                int i7 = b1.f3648x;
                g2.j.q(c1Var2, "this$0");
                g2.j.q(q2Var, "$item");
                c1Var2.f3665e.c(q2Var);
                return;
            case 3:
                Dialog dialog = (Dialog) obj2;
                Context context = (Context) obj;
                MediaHelper mediaHelper = MediaHelper.f1140a;
                g2.j.q(dialog, "$dialog");
                g2.j.q(context, "$context");
                if (MediaHelper.f1144e.isEmpty()) {
                    dialog.dismiss();
                    return;
                } else {
                    Toast.makeText(context, "Menyimpan Media...", 0).show();
                    e2.a.H(k3.f0.f3378c, k3.v.f3438b, new m1(context, dialog, null), 2);
                    return;
                }
            case 4:
                String str = (String) obj;
                Context context2 = (Context) obj2;
                int i8 = j0.f3738c;
                g2.j.q(str, "$pathMediaAktif");
                g2.j.q(context2, "$context");
                MediaHelper.f1147h = str;
                Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                intent.setType("image/*");
                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                ((Activity) context2).startActivityForResult(intent, 999);
                return;
            default:
                SeekBar seekBar = (SeekBar) obj2;
                p2.v vVar = (p2.v) obj;
                int i9 = AmProjectActivity.f1201c0;
                g2.j.q(seekBar, "$seek");
                g2.j.q(vVar, "$item");
                seekBar.setProgress(vVar.f4146d);
                return;
        }
    }

    public /* synthetic */ a(Object obj, int i4, Object obj2) {
        this.f3627a = i4;
        this.f3628b = obj;
        this.f3629c = obj2;
    }
}
