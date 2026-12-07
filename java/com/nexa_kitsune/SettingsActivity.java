package com.nexa_kitsune;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.n0;
import com.nexa_kitsune.SettingsActivity;
import d3.g;
import f.m;
import f.r;
import f.r0;
import g2.e;
import g2.j;
import k0.j2;
import k0.m2;
import o2.k2;
import s2.d;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class SettingsActivity extends m {
    public static final /* synthetic */ int B = 0;
    public final d A = j.d0(new n0(this, 2));

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LinearLayout f1185w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f1186x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public LinearLayout f1187y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f1188z;

    static {
        System.loadLibrary("myapplication");
    }

    public static void p(SettingsActivity settingsActivity) {
        boolean andValidateAccessModeNative;
        j.q(settingsActivity, "this$0");
        try {
            andValidateAccessModeNative = settingsActivity.setAndValidateAccessModeNative(true);
        } catch (Throwable unused) {
            andValidateAccessModeNative = false;
        }
        settingsActivity.runOnUiThread(new a2.m(2, settingsActivity, andValidateAccessModeNative));
    }

    public static void q(SettingsActivity settingsActivity) {
        j.q(settingsActivity, "this$0");
        try {
            settingsActivity.setAndValidateAccessModeNative(false);
        } catch (Throwable unused) {
        }
        settingsActivity.runOnUiThread(new k2(settingsActivity, 2));
    }

    private final native boolean setAndValidateAccessModeNative(boolean z3);

    @Override // z0.v, a.o, a0.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        e k2Var;
        final int i4 = 0;
        int i5 = getSharedPreferences("settings", 0).getInt("theme", 0);
        final int i6 = 1;
        if (i5 == 0) {
            r.m(-1);
        } else if (i5 == 1) {
            r.m(1);
        } else if (i5 == 2) {
            r.m(2);
        }
        super.onCreate(bundle);
        boolean z3 = (getResources().getConfiguration().uiMode & 48) == 32;
        Window window = getWindow();
        r0 r0Var = new r0(getWindow().getDecorView(), 14);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            m2 m2Var = new m2(window.getInsetsController(), r0Var);
            m2Var.f3078e = window;
            k2Var = m2Var;
        } else {
            k2Var = i7 >= 26 ? new k0.k2(window, r0Var) : new j2(window, r0Var);
        }
        k2Var.m(!z3);
        g.u(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        setContentView(R.layout.activity_settings);
        View viewFindViewById = findViewById(R.id.menuTheme);
        j.p(viewFindViewById, "findViewById(...)");
        this.f1185w = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvTheme);
        j.p(viewFindViewById2, "findViewById(...)");
        this.f1186x = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.menuAccess);
        j.p(viewFindViewById3, "findViewById(...)");
        this.f1187y = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvAccess);
        j.p(viewFindViewById4, "findViewById(...)");
        this.f1188z = (TextView) viewFindViewById4;
        s();
        r();
        LinearLayout linearLayout = this.f1185w;
        if (linearLayout == null) {
            j.K0("menuTheme");
            throw null;
        }
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o2.i2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SettingsActivity f3735b;

            {
                this.f3735b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = i4;
                final int i9 = 0;
                final SettingsActivity settingsActivity = this.f3735b;
                switch (i8) {
                    case 0:
                        int i10 = SettingsActivity.B;
                        g2.j.q(settingsActivity, "this$0");
                        f.i iVar = new f.i(settingsActivity);
                        iVar.b("Pilih Tema");
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: o2.j2
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i11) {
                                int i12 = i9;
                                SettingsActivity settingsActivity2 = settingsActivity;
                                switch (i12) {
                                    case 0:
                                        int i13 = SettingsActivity.B;
                                        g2.j.q(settingsActivity2, "this$0");
                                        settingsActivity2.getSharedPreferences("settings", 0).edit().putInt("theme", i11).apply();
                                        settingsActivity2.s();
                                        settingsActivity2.recreate();
                                        break;
                                    default:
                                        int i14 = SettingsActivity.B;
                                        g2.j.q(settingsActivity2, "this$0");
                                        dialogInterface.dismiss();
                                        if (i11 != 0) {
                                            new Thread(new k2(settingsActivity2, 1)).start();
                                        } else {
                                            Toast.makeText(settingsActivity2, "Memvalidasi akses Root...", 0).show();
                                            new Thread(new k2(settingsActivity2, 0)).start();
                                        }
                                        break;
                                }
                            }
                        };
                        f.e eVar = (f.e) iVar.f1469b;
                        eVar.f1388j = new String[]{"Ikuti Sistem", "Mode Terang", "Mode Gelap"};
                        eVar.f1390l = onClickListener;
                        iVar.a().show();
                        break;
                    default:
                        int i11 = SettingsActivity.B;
                        g2.j.q(settingsActivity, "this$0");
                        final int i12 = 1;
                        int i13 = !((SharedPreferences) settingsActivity.A.a()).getBoolean("IS_ROOT_MODE", false) ? 1 : 0;
                        f.i iVar2 = new f.i(settingsActivity);
                        iVar2.b("Hak Akses");
                        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: o2.j2
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i14) {
                                int i15 = i12;
                                SettingsActivity settingsActivity2 = settingsActivity;
                                switch (i15) {
                                    case 0:
                                        int i16 = SettingsActivity.B;
                                        g2.j.q(settingsActivity2, "this$0");
                                        settingsActivity2.getSharedPreferences("settings", 0).edit().putInt("theme", i14).apply();
                                        settingsActivity2.s();
                                        settingsActivity2.recreate();
                                        break;
                                    default:
                                        int i17 = SettingsActivity.B;
                                        g2.j.q(settingsActivity2, "this$0");
                                        dialogInterface.dismiss();
                                        if (i14 != 0) {
                                            new Thread(new k2(settingsActivity2, 1)).start();
                                        } else {
                                            Toast.makeText(settingsActivity2, "Memvalidasi akses Root...", 0).show();
                                            new Thread(new k2(settingsActivity2, 0)).start();
                                        }
                                        break;
                                }
                            }
                        };
                        f.e eVar2 = (f.e) iVar2.f1469b;
                        eVar2.f1388j = new String[]{"Root", "Non-Root"};
                        eVar2.f1390l = onClickListener2;
                        eVar2.f1393o = i13;
                        eVar2.f1392n = true;
                        eVar2.f1384f = "Batal";
                        eVar2.f1385g = null;
                        iVar2.a().show();
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = this.f1187y;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: o2.i2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ SettingsActivity f3735b;

                {
                    this.f3735b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i8 = i6;
                    final int i9 = 0;
                    final SettingsActivity settingsActivity = this.f3735b;
                    switch (i8) {
                        case 0:
                            int i10 = SettingsActivity.B;
                            g2.j.q(settingsActivity, "this$0");
                            f.i iVar = new f.i(settingsActivity);
                            iVar.b("Pilih Tema");
                            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: o2.j2
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i14) {
                                    int i15 = i9;
                                    SettingsActivity settingsActivity2 = settingsActivity;
                                    switch (i15) {
                                        case 0:
                                            int i16 = SettingsActivity.B;
                                            g2.j.q(settingsActivity2, "this$0");
                                            settingsActivity2.getSharedPreferences("settings", 0).edit().putInt("theme", i14).apply();
                                            settingsActivity2.s();
                                            settingsActivity2.recreate();
                                            break;
                                        default:
                                            int i17 = SettingsActivity.B;
                                            g2.j.q(settingsActivity2, "this$0");
                                            dialogInterface.dismiss();
                                            if (i14 != 0) {
                                                new Thread(new k2(settingsActivity2, 1)).start();
                                            } else {
                                                Toast.makeText(settingsActivity2, "Memvalidasi akses Root...", 0).show();
                                                new Thread(new k2(settingsActivity2, 0)).start();
                                            }
                                            break;
                                    }
                                }
                            };
                            f.e eVar = (f.e) iVar.f1469b;
                            eVar.f1388j = new String[]{"Ikuti Sistem", "Mode Terang", "Mode Gelap"};
                            eVar.f1390l = onClickListener;
                            iVar.a().show();
                            break;
                        default:
                            int i11 = SettingsActivity.B;
                            g2.j.q(settingsActivity, "this$0");
                            final int i12 = 1;
                            int i13 = !((SharedPreferences) settingsActivity.A.a()).getBoolean("IS_ROOT_MODE", false) ? 1 : 0;
                            f.i iVar2 = new f.i(settingsActivity);
                            iVar2.b("Hak Akses");
                            DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: o2.j2
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i14) {
                                    int i15 = i12;
                                    SettingsActivity settingsActivity2 = settingsActivity;
                                    switch (i15) {
                                        case 0:
                                            int i16 = SettingsActivity.B;
                                            g2.j.q(settingsActivity2, "this$0");
                                            settingsActivity2.getSharedPreferences("settings", 0).edit().putInt("theme", i14).apply();
                                            settingsActivity2.s();
                                            settingsActivity2.recreate();
                                            break;
                                        default:
                                            int i17 = SettingsActivity.B;
                                            g2.j.q(settingsActivity2, "this$0");
                                            dialogInterface.dismiss();
                                            if (i14 != 0) {
                                                new Thread(new k2(settingsActivity2, 1)).start();
                                            } else {
                                                Toast.makeText(settingsActivity2, "Memvalidasi akses Root...", 0).show();
                                                new Thread(new k2(settingsActivity2, 0)).start();
                                            }
                                            break;
                                    }
                                }
                            };
                            f.e eVar2 = (f.e) iVar2.f1469b;
                            eVar2.f1388j = new String[]{"Root", "Non-Root"};
                            eVar2.f1390l = onClickListener2;
                            eVar2.f1393o = i13;
                            eVar2.f1392n = true;
                            eVar2.f1384f = "Batal";
                            eVar2.f1385g = null;
                            iVar2.a().show();
                            break;
                    }
                }
            });
        } else {
            j.K0("menuAccess");
            throw null;
        }
    }

    public final void r() {
        boolean z3 = ((SharedPreferences) this.A.a()).getBoolean("IS_ROOT_MODE", false);
        TextView textView = this.f1188z;
        if (textView != null) {
            textView.setText(z3 ? "Root" : "Non-Root");
        } else {
            j.K0("tvAccess");
            throw null;
        }
    }

    public final void s() {
        TextView textView = this.f1186x;
        if (textView == null) {
            j.K0("tvTheme");
            throw null;
        }
        int i4 = getSharedPreferences("settings", 0).getInt("theme", 0);
        String str = "Ikuti Sistem";
        if (i4 != 0) {
            if (i4 == 1) {
                str = "Mode Terang";
            } else if (i4 == 2) {
                str = "Mode Gelap";
            }
        }
        textView.setText(str);
    }
}
