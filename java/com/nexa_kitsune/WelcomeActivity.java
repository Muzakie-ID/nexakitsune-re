package com.nexa_kitsune;

import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.n0;
import com.nexa_kitsune.WelcomeActivity;
import d3.g;
import e2.a;
import f.e;
import f.i;
import f.m;
import f.r;
import g2.j;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.regex.Pattern;
import o2.u2;
import s2.d;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class WelcomeActivity extends m {
    public static final /* synthetic */ int C = 0;
    public ProgressBar A;
    public TextView B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f1193w = j.d0(new n0(this, 3));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public f.j f1194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public EditText f1195y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Button f1196z;

    static {
        System.loadLibrary("myapplication");
    }

    private final native String alfamartDiGangPerempatan();

    /* JADX INFO: Access modifiers changed from: private */
    public final native String makanSeblakMangKosong5k(String str, String str2, long j4);

    public static final void p(WelcomeActivity welcomeActivity, String str, String str2, String str3) {
        welcomeActivity.getClass();
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str + "keys/" + str2 + "/hwid.json").openConnection();
            j.o(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod("PUT");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
            try {
                outputStreamWriter.write("\"" + str3 + "\"");
                a.k(outputStreamWriter, null);
                httpURLConnection.getResponseCode();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.k(outputStreamWriter, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i4 = getSharedPreferences("settings", 0).getInt("theme", 0);
        if (i4 == 0) {
            r.m(-1);
        } else if (i4 == 1) {
            r.m(1);
        } else if (i4 == 2) {
            r.m(2);
        }
        super.onCreate(bundle);
        g.u(getWindow(), false);
        setContentView(R.layout.activity_welcome);
        View[] viewArr = {findViewById(R.id.logo), findViewById(R.id.tvTitle), findViewById(R.id.tvSubtitle)};
        for (int i5 = 0; i5 < 3; i5++) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewArr[i5], "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(800L);
            objectAnimatorOfFloat.start();
        }
        Object systemService = getSystemService("connectivity");
        j.o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            Toast.makeText(this, "Koneksi internet diperlukan!", 1).show();
            finishAffinity();
            return;
        }
        String string = ((SharedPreferences) this.f1193w.a()).getString("USER_KEY", "");
        String str = string != null ? string : "";
        if (str.length() > 0) {
            r(str);
        } else {
            u(null);
        }
    }

    @Override // f.m, z0.v, android.app.Activity
    public final void onDestroy() {
        f.j jVar = this.f1194x;
        if (jVar != null) {
            jVar.dismiss();
        }
        this.f1194x = null;
        super.onDestroy();
    }

    public final void r(String str) {
        String string = j3.m.c1(str).toString();
        Pattern patternCompile = Pattern.compile("[^A-Za-z0-9_-]");
        j.p(patternCompile, "compile(...)");
        j.q(string, "input");
        String strReplaceAll = patternCompile.matcher(string).replaceAll("");
        j.p(strReplaceAll, "replaceAll(...)");
        if (strReplaceAll.length() == 0) {
            u("Format Key tidak valid!");
            return;
        }
        s(true);
        String strAlfamartDiGangPerempatan = alfamartDiGangPerempatan();
        String string2 = Settings.Secure.getString(getContentResolver(), "android_id");
        if (string2 == null) {
            string2 = "UNKNOWN_DEVICE";
        }
        new u2.a(new u2(this, strAlfamartDiGangPerempatan, strReplaceAll, string2)).start();
    }

    public final void s(boolean z3) {
        Button button = this.f1196z;
        if (button != null) {
            button.setEnabled(!z3);
        }
        Button button2 = this.f1196z;
        if (button2 != null) {
            button2.setText(z3 ? "" : "Aktifkan");
        }
        ProgressBar progressBar = this.A;
        if (progressBar != null) {
            progressBar.setVisibility(z3 ? 0 : 8);
        }
        EditText editText = this.f1195y;
        if (editText == null) {
            return;
        }
        editText.setEnabled(!z3);
    }

    public final void t() {
        Editable text;
        String string;
        EditText editText = this.f1195y;
        String string2 = (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) ? null : j3.m.c1(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() == 0) {
            v("Key tidak boleh kosong!");
            return;
        }
        TextView textView = this.B;
        if (textView != null) {
            textView.setVisibility(8);
        }
        r(string2);
    }

    public final void u(String str) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        f.j jVar = this.f1194x;
        final int i4 = 1;
        final int i5 = 0;
        if (jVar != null && jVar.isShowing()) {
            s(false);
            v(str);
            return;
        }
        findViewById(R.id.splashProgress).setVisibility(8);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_license, (ViewGroup) null);
        this.f1195y = (EditText) viewInflate.findViewById(R.id.etKey);
        this.f1196z = (Button) viewInflate.findViewById(R.id.btnLogin);
        this.A = (ProgressBar) viewInflate.findViewById(R.id.progress);
        this.B = (TextView) viewInflate.findViewById(R.id.tvError);
        Button button = this.f1196z;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener(this) { // from class: o2.r2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ WelcomeActivity f3846b;

                {
                    this.f3846b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i5;
                    WelcomeActivity welcomeActivity = this.f3846b;
                    switch (i6) {
                        case 0:
                            int i7 = WelcomeActivity.C;
                            g2.j.q(welcomeActivity, "this$0");
                            welcomeActivity.t();
                            break;
                        default:
                            int i8 = WelcomeActivity.C;
                            g2.j.q(welcomeActivity, "this$0");
                            welcomeActivity.finishAffinity();
                            break;
                    }
                }
            });
        }
        EditText editText = this.f1195y;
        if (editText != null) {
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: o2.s2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                    int i7 = WelcomeActivity.C;
                    WelcomeActivity welcomeActivity = this.f3857a;
                    g2.j.q(welcomeActivity, "this$0");
                    if (i6 != 6) {
                        return false;
                    }
                    welcomeActivity.t();
                    return true;
                }
            });
        }
        viewInflate.findViewById(R.id.btnExit).setOnClickListener(new View.OnClickListener(this) { // from class: o2.r2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WelcomeActivity f3846b;

            {
                this.f3846b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i4;
                WelcomeActivity welcomeActivity = this.f3846b;
                switch (i6) {
                    case 0:
                        int i7 = WelcomeActivity.C;
                        g2.j.q(welcomeActivity, "this$0");
                        welcomeActivity.t();
                        break;
                    default:
                        int i8 = WelcomeActivity.C;
                        g2.j.q(welcomeActivity, "this$0");
                        welcomeActivity.finishAffinity();
                        break;
                }
            }
        });
        v(str);
        i iVar = new i(this);
        e eVar = (e) iVar.f1469b;
        eVar.f1391m = viewInflate;
        eVar.f1386h = false;
        f.j jVarA = iVar.a();
        Window window = jVarA.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -2);
            window.setSoftInputMode(20);
        }
        jVarA.show();
        EditText editText2 = this.f1195y;
        if (editText2 != null) {
            editText2.requestFocus();
        }
        this.f1194x = jVarA;
    }

    public final void v(String str) {
        if (str == null || str.length() == 0) {
            TextView textView = this.B;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = this.B;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.B;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(0);
    }
}
