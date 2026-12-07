package f;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.ArrayList;
import k.b4;
import k.g4;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends z0.v implements n {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g0 f1487v;

    public m() {
        this.f41e.f2010b.b("androidx:appcompat", new k(this));
        j(new l(this));
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o();
        g0 g0Var = (g0) n();
        g0Var.x();
        ((ViewGroup) g0Var.A.findViewById(R.id.content)).addView(view, layoutParams);
        g0Var.f1427m.a(g0Var.f1426l.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0184  */
    /* JADX WARN: Code duplicated, block: B:106:0x0192  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x020f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:69:0x0106  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0122  */
    /* JADX WARN: Code duplicated, block: B:80:0x012a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    /* JADX WARN: Code duplicated, block: B:86:0x013a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142  */
    /* JADX WARN: Code duplicated, block: B:92:0x014e  */
    /* JADX WARN: Code duplicated, block: B:95:0x015d  */
    /* JADX WARN: Code duplicated, block: B:98:0x016c  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int i4;
        Configuration configuration;
        Configuration configuration2;
        i.f fVar;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        g0 g0Var = (g0) n();
        g0Var.O = true;
        int i41 = g0Var.S;
        if (i41 == -100) {
            i41 = r.f1499b;
        }
        int iE = g0Var.E(context, i41);
        int i42 = 0;
        if (r.c(context) && r.c(context)) {
            if (!g0.b.a()) {
                synchronized (r.f1506i) {
                    try {
                        g0.g gVar = r.f1500c;
                        if (gVar == null) {
                            if (r.f1501d == null) {
                                r.f1501d = g0.g.b(k3.p.m(context));
                            }
                            if (!r.f1501d.f1997a.isEmpty()) {
                                r.f1500c = r.f1501d;
                            }
                        } else if (!gVar.equals(r.f1501d)) {
                            g0.g gVar2 = r.f1500c;
                            r.f1501d = gVar2;
                            k3.p.k(context, gVar2.f1997a.a());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!r.f1503f) {
                r.f1498a.execute(new o(context, i42));
            }
        }
        g0.g gVarQ = g0.q(context);
        Configuration configuration3 = null;
        if (g0.f1416k0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(g0.u(context, iE, gVarQ, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof i.f) {
                    ((i.f) context).a(g0.u(context, iE, gVarQ, null, false));
                } else if (g0.f1415j0) {
                    i4 = Build.VERSION.SDK_INT;
                    Configuration configuration4 = new Configuration();
                    configuration4.uiMode = -1;
                    configuration4.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f4 = configuration.fontScale;
                            f5 = configuration2.fontScale;
                            if (f4 != f5) {
                                configuration3.fontScale = f5;
                            }
                            i5 = configuration.mcc;
                            i6 = configuration2.mcc;
                            if (i5 != i6) {
                                configuration3.mcc = i6;
                            }
                            i7 = configuration.mnc;
                            i8 = configuration2.mnc;
                            if (i7 != i8) {
                                configuration3.mnc = i8;
                            }
                            if (i4 >= 24) {
                                y.a(configuration, configuration2, configuration3);
                            } else if (!j0.b.a(configuration.locale, configuration2.locale)) {
                                configuration3.locale = configuration2.locale;
                            }
                            i9 = configuration.touchscreen;
                            i10 = configuration2.touchscreen;
                            if (i9 != i10) {
                                configuration3.touchscreen = i10;
                            }
                            i11 = configuration.keyboard;
                            i12 = configuration2.keyboard;
                            if (i11 != i12) {
                                configuration3.keyboard = i12;
                            }
                            i13 = configuration.keyboardHidden;
                            i14 = configuration2.keyboardHidden;
                            if (i13 != i14) {
                                configuration3.keyboardHidden = i14;
                            }
                            i15 = configuration.navigation;
                            i16 = configuration2.navigation;
                            if (i15 != i16) {
                                configuration3.navigation = i16;
                            }
                            i17 = configuration.navigationHidden;
                            i18 = configuration2.navigationHidden;
                            if (i17 != i18) {
                                configuration3.navigationHidden = i18;
                            }
                            i19 = configuration.orientation;
                            i20 = configuration2.orientation;
                            if (i19 != i20) {
                                configuration3.orientation = i20;
                            }
                            i21 = configuration.screenLayout & 15;
                            i22 = configuration2.screenLayout & 15;
                            if (i21 != i22) {
                                configuration3.screenLayout |= i22;
                            }
                            i23 = configuration.screenLayout & 192;
                            i24 = configuration2.screenLayout & 192;
                            if (i23 != i24) {
                                configuration3.screenLayout |= i24;
                            }
                            i25 = configuration.screenLayout & 48;
                            i26 = configuration2.screenLayout & 48;
                            if (i25 != i26) {
                                configuration3.screenLayout |= i26;
                            }
                            i27 = configuration.screenLayout & 768;
                            i28 = configuration2.screenLayout & 768;
                            if (i27 != i28) {
                                configuration3.screenLayout |= i28;
                            }
                            if (i4 >= 26) {
                                if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                    configuration3.colorMode |= configuration2.colorMode & 3;
                                }
                                if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                    configuration3.colorMode |= configuration2.colorMode & 12;
                                }
                            }
                            i29 = configuration.uiMode & 15;
                            i30 = configuration2.uiMode & 15;
                            if (i29 != i30) {
                                configuration3.uiMode |= i30;
                            }
                            i31 = configuration.uiMode & 48;
                            i32 = configuration2.uiMode & 48;
                            if (i31 != i32) {
                                configuration3.uiMode |= i32;
                            }
                            i33 = configuration.screenWidthDp;
                            i34 = configuration2.screenWidthDp;
                            if (i33 != i34) {
                                configuration3.screenWidthDp = i34;
                            }
                            i35 = configuration.screenHeightDp;
                            i36 = configuration2.screenHeightDp;
                            if (i35 != i36) {
                                configuration3.screenHeightDp = i36;
                            }
                            i37 = configuration.smallestScreenWidthDp;
                            i38 = configuration2.smallestScreenWidthDp;
                            if (i37 != i38) {
                                configuration3.smallestScreenWidthDp = i38;
                            }
                            i39 = configuration.densityDpi;
                            i40 = configuration2.densityDpi;
                            if (i39 != i40) {
                                configuration3.densityDpi = i40;
                            }
                        }
                    }
                    Configuration configurationU = g0.u(context, iE, gVarQ, configuration3, true);
                    fVar = new i.f(context, top.niunaijun.blackbox.R.style.Theme_AppCompat_Empty);
                    fVar.a(configurationU);
                    if (context.getTheme() != null) {
                        k3.p.n(fVar.getTheme());
                    }
                    context = fVar;
                }
            }
        } else if (context instanceof i.f) {
            try {
                ((i.f) context).a(g0.u(context, iE, gVarQ, null, false));
            } catch (IllegalStateException unused2) {
                if (g0.f1415j0) {
                    i4 = Build.VERSION.SDK_INT;
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f4 = configuration.fontScale;
                            f5 = configuration2.fontScale;
                            if (f4 != f5) {
                                configuration3.fontScale = f5;
                            }
                            i5 = configuration.mcc;
                            i6 = configuration2.mcc;
                            if (i5 != i6) {
                                configuration3.mcc = i6;
                            }
                            i7 = configuration.mnc;
                            i8 = configuration2.mnc;
                            if (i7 != i8) {
                                configuration3.mnc = i8;
                            }
                            if (i4 >= 24) {
                                y.a(configuration, configuration2, configuration3);
                            } else if (!j0.b.a(configuration.locale, configuration2.locale)) {
                                configuration3.locale = configuration2.locale;
                            }
                            i9 = configuration.touchscreen;
                            i10 = configuration2.touchscreen;
                            if (i9 != i10) {
                                configuration3.touchscreen = i10;
                            }
                            i11 = configuration.keyboard;
                            i12 = configuration2.keyboard;
                            if (i11 != i12) {
                                configuration3.keyboard = i12;
                            }
                            i13 = configuration.keyboardHidden;
                            i14 = configuration2.keyboardHidden;
                            if (i13 != i14) {
                                configuration3.keyboardHidden = i14;
                            }
                            i15 = configuration.navigation;
                            i16 = configuration2.navigation;
                            if (i15 != i16) {
                                configuration3.navigation = i16;
                            }
                            i17 = configuration.navigationHidden;
                            i18 = configuration2.navigationHidden;
                            if (i17 != i18) {
                                configuration3.navigationHidden = i18;
                            }
                            i19 = configuration.orientation;
                            i20 = configuration2.orientation;
                            if (i19 != i20) {
                                configuration3.orientation = i20;
                            }
                            i21 = configuration.screenLayout & 15;
                            i22 = configuration2.screenLayout & 15;
                            if (i21 != i22) {
                                configuration3.screenLayout |= i22;
                            }
                            i23 = configuration.screenLayout & 192;
                            i24 = configuration2.screenLayout & 192;
                            if (i23 != i24) {
                                configuration3.screenLayout |= i24;
                            }
                            i25 = configuration.screenLayout & 48;
                            i26 = configuration2.screenLayout & 48;
                            if (i25 != i26) {
                                configuration3.screenLayout |= i26;
                            }
                            i27 = configuration.screenLayout & 768;
                            i28 = configuration2.screenLayout & 768;
                            if (i27 != i28) {
                                configuration3.screenLayout |= i28;
                            }
                            if (i4 >= 26) {
                                if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                    configuration3.colorMode |= configuration2.colorMode & 3;
                                }
                                if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                    configuration3.colorMode |= configuration2.colorMode & 12;
                                }
                            }
                            i29 = configuration.uiMode & 15;
                            i30 = configuration2.uiMode & 15;
                            if (i29 != i30) {
                                configuration3.uiMode |= i30;
                            }
                            i31 = configuration.uiMode & 48;
                            i32 = configuration2.uiMode & 48;
                            if (i31 != i32) {
                                configuration3.uiMode |= i32;
                            }
                            i33 = configuration.screenWidthDp;
                            i34 = configuration2.screenWidthDp;
                            if (i33 != i34) {
                                configuration3.screenWidthDp = i34;
                            }
                            i35 = configuration.screenHeightDp;
                            i36 = configuration2.screenHeightDp;
                            if (i35 != i36) {
                                configuration3.screenHeightDp = i36;
                            }
                            i37 = configuration.smallestScreenWidthDp;
                            i38 = configuration2.smallestScreenWidthDp;
                            if (i37 != i38) {
                                configuration3.smallestScreenWidthDp = i38;
                            }
                            i39 = configuration.densityDpi;
                            i40 = configuration2.densityDpi;
                            if (i39 != i40) {
                                configuration3.densityDpi = i40;
                            }
                        }
                    }
                    Configuration configurationU2 = g0.u(context, iE, gVarQ, configuration3, true);
                    fVar = new i.f(context, top.niunaijun.blackbox.R.style.Theme_AppCompat_Empty);
                    fVar.a(configurationU2);
                    try {
                        if (context.getTheme() != null) {
                            k3.p.n(fVar.getTheme());
                        }
                    } catch (NullPointerException unused3) {
                    }
                    context = fVar;
                }
            }
        } else if (g0.f1415j0) {
            i4 = Build.VERSION.SDK_INT;
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (!configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f4 = configuration.fontScale;
                    f5 = configuration2.fontScale;
                    if (f4 != f5) {
                        configuration3.fontScale = f5;
                    }
                    i5 = configuration.mcc;
                    i6 = configuration2.mcc;
                    if (i5 != i6) {
                        configuration3.mcc = i6;
                    }
                    i7 = configuration.mnc;
                    i8 = configuration2.mnc;
                    if (i7 != i8) {
                        configuration3.mnc = i8;
                    }
                    if (i4 >= 24) {
                        y.a(configuration, configuration2, configuration3);
                    } else if (!j0.b.a(configuration.locale, configuration2.locale)) {
                        configuration3.locale = configuration2.locale;
                    }
                    i9 = configuration.touchscreen;
                    i10 = configuration2.touchscreen;
                    if (i9 != i10) {
                        configuration3.touchscreen = i10;
                    }
                    i11 = configuration.keyboard;
                    i12 = configuration2.keyboard;
                    if (i11 != i12) {
                        configuration3.keyboard = i12;
                    }
                    i13 = configuration.keyboardHidden;
                    i14 = configuration2.keyboardHidden;
                    if (i13 != i14) {
                        configuration3.keyboardHidden = i14;
                    }
                    i15 = configuration.navigation;
                    i16 = configuration2.navigation;
                    if (i15 != i16) {
                        configuration3.navigation = i16;
                    }
                    i17 = configuration.navigationHidden;
                    i18 = configuration2.navigationHidden;
                    if (i17 != i18) {
                        configuration3.navigationHidden = i18;
                    }
                    i19 = configuration.orientation;
                    i20 = configuration2.orientation;
                    if (i19 != i20) {
                        configuration3.orientation = i20;
                    }
                    i21 = configuration.screenLayout & 15;
                    i22 = configuration2.screenLayout & 15;
                    if (i21 != i22) {
                        configuration3.screenLayout |= i22;
                    }
                    i23 = configuration.screenLayout & 192;
                    i24 = configuration2.screenLayout & 192;
                    if (i23 != i24) {
                        configuration3.screenLayout |= i24;
                    }
                    i25 = configuration.screenLayout & 48;
                    i26 = configuration2.screenLayout & 48;
                    if (i25 != i26) {
                        configuration3.screenLayout |= i26;
                    }
                    i27 = configuration.screenLayout & 768;
                    i28 = configuration2.screenLayout & 768;
                    if (i27 != i28) {
                        configuration3.screenLayout |= i28;
                    }
                    if (i4 >= 26) {
                        if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                            configuration3.colorMode |= configuration2.colorMode & 3;
                        }
                        if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                            configuration3.colorMode |= configuration2.colorMode & 12;
                        }
                    }
                    i29 = configuration.uiMode & 15;
                    i30 = configuration2.uiMode & 15;
                    if (i29 != i30) {
                        configuration3.uiMode |= i30;
                    }
                    i31 = configuration.uiMode & 48;
                    i32 = configuration2.uiMode & 48;
                    if (i31 != i32) {
                        configuration3.uiMode |= i32;
                    }
                    i33 = configuration.screenWidthDp;
                    i34 = configuration2.screenWidthDp;
                    if (i33 != i34) {
                        configuration3.screenWidthDp = i34;
                    }
                    i35 = configuration.screenHeightDp;
                    i36 = configuration2.screenHeightDp;
                    if (i35 != i36) {
                        configuration3.screenHeightDp = i36;
                    }
                    i37 = configuration.smallestScreenWidthDp;
                    i38 = configuration2.smallestScreenWidthDp;
                    if (i37 != i38) {
                        configuration3.smallestScreenWidthDp = i38;
                    }
                    i39 = configuration.densityDpi;
                    i40 = configuration2.densityDpi;
                    if (i39 != i40) {
                        configuration3.densityDpi = i40;
                    }
                }
            }
            Configuration configurationU3 = g0.u(context, iE, gVarQ, configuration3, true);
            fVar = new i.f(context, top.niunaijun.blackbox.R.style.Theme_AppCompat_Empty);
            fVar.a(configurationU3);
            if (context.getTheme() != null) {
                k3.p.n(fVar.getTheme());
            }
            context = fVar;
        }
        super.attachBaseContext(context);
    }

    @Override // f.n
    public final void c() {
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        ((g0) n()).C();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // a0.l, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((g0) n()).C();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // f.n
    public final void e() {
    }

    @Override // android.app.Activity
    public final View findViewById(int i4) {
        g0 g0Var = (g0) n();
        g0Var.x();
        return g0Var.f1426l.findViewById(i4);
    }

    @Override // f.n
    public final void g() {
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        g0 g0Var = (g0) n();
        if (g0Var.f1430p == null) {
            g0Var.C();
            x0 x0Var = g0Var.f1429o;
            g0Var.f1430p = new i.l(x0Var != null ? x0Var.Q0() : g0Var.f1425k);
        }
        return g0Var.f1430p;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i4 = g4.f2745a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        n().b();
    }

    public final r n() {
        if (this.f1487v == null) {
            p0 p0Var = r.f1498a;
            this.f1487v = new g0(this, null, this, this);
        }
        return this.f1487v;
    }

    public final void o() {
        View decorView = getWindow().getDecorView();
        g2.j.q(decorView, "<this>");
        decorView.setTag(top.niunaijun.blackbox.R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        g2.j.q(decorView2, "<this>");
        decorView2.setTag(top.niunaijun.blackbox.R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        g2.j.q(decorView3, "<this>");
        decorView3.setTag(top.niunaijun.blackbox.R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        g2.j.q(decorView4, "<this>");
        decorView4.setTag(top.niunaijun.blackbox.R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // z0.v, a.o, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws IllegalAccessException {
        super.onConfigurationChanged(configuration);
        g0 g0Var = (g0) n();
        if (g0Var.F && g0Var.f1440z) {
            g0Var.C();
            x0 x0Var = g0Var.f1429o;
            if (x0Var != null) {
                x0Var.T0(x0Var.f1530f.getResources().getBoolean(top.niunaijun.blackbox.R.bool.abc_action_bar_embed_tabs));
            }
        }
        k.x xVarA = k.x.a();
        Context context = g0Var.f1425k;
        synchronized (xVarA) {
            xVarA.f2973a.k(context);
        }
        g0Var.R = new Configuration(g0Var.f1425k.getResources().getConfiguration());
        g0Var.o(false, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // z0.v, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i4, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i4, keyEvent);
        }
        return true;
    }

    @Override // z0.v, a.o, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        Intent intentM;
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        g0 g0Var = (g0) n();
        g0Var.C();
        x0 x0Var = g0Var.f1429o;
        if (menuItem.getItemId() == 16908332 && x0Var != null && (((b4) x0Var.f1534j).f2641b & 4) != 0 && (intentM = d3.g.m(this)) != null) {
            if (!a0.n.c(this, intentM)) {
                a0.n.b(this, intentM);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentM2 = d3.g.m(this);
            if (intentM2 == null) {
                intentM2 = d3.g.m(this);
            }
            if (intentM2 != null) {
                ComponentName component = intentM2.getComponent();
                if (component == null) {
                    component = intentM2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent intentN = d3.g.n(this, component);
                    while (intentN != null) {
                        arrayList.add(size, intentN);
                        intentN = d3.g.n(this, intentN.getComponent());
                    }
                    arrayList.add(intentM2);
                } catch (PackageManager.NameNotFoundException e4) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e4);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            Object obj = b0.e.f632a;
            b0.a.a(this, intentArr, null);
            try {
                int i5 = a0.g.f80b;
                a0.a.a(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuOpened(int i4, Menu menu) {
        return super.onMenuOpened(i4, menu);
    }

    @Override // z0.v, a.o, android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i4, Menu menu) {
        super.onPanelClosed(i4, menu);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((g0) n()).x();
    }

    @Override // z0.v, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        g0 g0Var = (g0) n();
        g0Var.C();
        x0 x0Var = g0Var.f1429o;
        if (x0Var != null) {
            x0Var.f1549y = true;
        }
    }

    @Override // z0.v, android.app.Activity
    public final void onStart() throws IllegalAccessException {
        super.onStart();
        ((g0) n()).o(true, false);
    }

    @Override // z0.v, android.app.Activity
    public final void onStop() {
        super.onStop();
        g0 g0Var = (g0) n();
        g0Var.C();
        x0 x0Var = g0Var.f1429o;
        if (x0Var != null) {
            x0Var.f1549y = false;
            i.n nVar = x0Var.f1548x;
            if (nVar != null) {
                nVar.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i4) {
        super.onTitleChanged(charSequence, i4);
        n().n(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        ((g0) n()).C();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i4) {
        o();
        n().j(i4);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i4) {
        super.setTheme(i4);
        ((g0) n()).T = i4;
    }

    @Override // a.o, android.app.Activity
    public void setContentView(View view) {
        o();
        n().k(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o();
        n().l(view, layoutParams);
    }
}
