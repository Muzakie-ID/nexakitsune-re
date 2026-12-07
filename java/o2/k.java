package o2;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;
import com.nexa_kitsune.amTcc.AmProjectActivity;
import java.util.List;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3747a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3751e;

    public /* synthetic */ k(BoxActivity boxActivity, String str, String str2, BlackBoxCore blackBoxCore) {
        this.f3749c = boxActivity;
        this.f3748b = str;
        this.f3750d = str2;
        this.f3751e = blackBoxCore;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        int i5 = this.f3747a;
        String str = this.f3748b;
        Object obj = this.f3751e;
        Object obj2 = this.f3750d;
        Object obj3 = this.f3749c;
        switch (i5) {
            case 0:
                BoxActivity boxActivity = (BoxActivity) obj3;
                String str2 = (String) obj2;
                BlackBoxCore blackBoxCore = (BlackBoxCore) obj;
                int i6 = BoxActivity.f1094x;
                g2.j.q(boxActivity, "this$0");
                g2.j.q(str, "$pkgName");
                g2.j.q(str2, "$appTitle");
                if (i4 == 0) {
                    boxActivity.p(str, str2);
                    break;
                } else if (i4 == 1) {
                    blackBoxCore.stopPackage(str, 0);
                    Toast.makeText(boxActivity, str2.concat(" dihentikan"), 0).show();
                    break;
                } else if (i4 == 2) {
                    e2.a.H(g2.j.P(boxActivity), k3.v.f3438b, new b0(blackBoxCore, str, boxActivity, str2, null), 2);
                    break;
                }
                break;
            default:
                List list = (List) obj3;
                AmProjectActivity amProjectActivity = (AmProjectActivity) obj2;
                Intent intent = (Intent) obj;
                int i7 = AmProjectActivity.f1201c0;
                g2.j.q(list, "$daftar");
                g2.j.q(amProjectActivity, "this$0");
                g2.j.q(str, "$kunci");
                g2.j.q(intent, "$intent");
                ActivityInfo activityInfo = ((ResolveInfo) list.get(i4)).activityInfo;
                ((SharedPreferences) amProjectActivity.f1202a0.a()).edit().putString(str, activityInfo.packageName + "/" + activityInfo.name).apply();
                String str3 = activityInfo.packageName;
                g2.j.p(str3, "packageName");
                String str4 = activityInfo.name;
                g2.j.p(str4, "name");
                amProjectActivity.J(intent, str3, str4);
                break;
        }
    }

    public /* synthetic */ k(List list, AmProjectActivity amProjectActivity, String str, Intent intent) {
        this.f3749c = list;
        this.f3750d = amProjectActivity;
        this.f3748b = str;
        this.f3751e = intent;
    }
}
