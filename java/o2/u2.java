package o2;

import android.app.Dialog;
import android.widget.EditText;
import android.widget.Toast;
import com.nexa_kitsune.WelcomeActivity;
import com.nexa_kitsune.amTcc.AmActivity;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u2 extends d3.h implements c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3878d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3882h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(EditText editText, AmActivity amActivity, p2.o0 o0Var, Dialog dialog) {
        super(0);
        this.f3879e = editText;
        this.f3880f = amActivity;
        this.f3881g = o0Var;
        this.f3882h = dialog;
    }

    @Override // c3.a
    public final /* bridge */ /* synthetic */ Object a() {
        s2.g gVar = s2.g.f4412a;
        switch (this.f3878d) {
            case 0:
                d();
                break;
            default:
                d();
                break;
        }
        return gVar;
    }

    public final void d() {
        Object obj = this.f3882h;
        int i4 = this.f3878d;
        Object obj2 = this.f3881g;
        Object obj3 = this.f3880f;
        Object obj4 = this.f3879e;
        switch (i4) {
            case 0:
                try {
                    URLConnection uRLConnectionOpenConnection = new URL(((String) obj4) + "keys/" + ((String) obj3) + ".json").openConnection();
                    g2.j.o(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(7000);
                    httpURLConnection.setReadTimeout(7000);
                    httpURLConnection.setUseCaches(false);
                    List listT0 = j3.m.T0(((WelcomeActivity) obj).makanSeblakMangKosong5k(httpURLConnection.getResponseCode() == 200 ? g2.j.z0(new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()))) : "null", (String) obj2, httpURLConnection.getDate() / 1000), new String[]{"|"});
                    String str = (String) listT0.get(0);
                    String str2 = listT0.size() > 1 ? (String) listT0.get(1) : "";
                    if (g2.j.d(str, "TAMBAH_KERUPUK")) {
                        WelcomeActivity.p((WelcomeActivity) obj, (String) obj4, (String) obj3, (String) obj2);
                    }
                    ((WelcomeActivity) obj).runOnUiThread(new t2((WelcomeActivity) obj, str, (String) obj3, str2));
                } catch (Exception unused) {
                    WelcomeActivity welcomeActivity = (WelcomeActivity) obj;
                    welcomeActivity.runOnUiThread(new a.d(14, welcomeActivity));
                    return;
                }
                break;
            default:
                String string = j3.m.c1(((EditText) obj4).getText().toString()).toString();
                if (string.length() != 0) {
                    p2.m mVar = p2.q0.f4124a;
                    AmActivity amActivity = (AmActivity) obj3;
                    String str3 = ((p2.o0) obj2).f4111a;
                    g2.j.q(amActivity, "ctx");
                    g2.j.q(str3, "id");
                    p2.o0 o0VarI = p2.q0.i(amActivity, str3);
                    if (o0VarI != null) {
                        String string2 = j3.m.c1(string).toString();
                        if (string2.length() != 0) {
                            try {
                                p2.q0.x(amActivity, p2.o0.a(o0VarI, string2, 0, null, 61));
                                break;
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    ((Dialog) obj).dismiss();
                    int i5 = AmActivity.H;
                    amActivity.B();
                } else {
                    Toast.makeText((AmActivity) obj3, "Nama tidak boleh kosong", 0).show();
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(WelcomeActivity welcomeActivity, String str, String str2, String str3) {
        super(0);
        this.f3879e = str;
        this.f3880f = str2;
        this.f3882h = welcomeActivity;
        this.f3881g = str3;
    }
}
