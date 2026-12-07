package f;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import k.b4;
import k.g4;
import k.i1;
import k.i4;
import k.q1;
import k.s1;
import k.t1;
import k.x3;
import k0.h2;
import k0.j1;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends r implements j.m, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final p.k f1413h0 = new p.k();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f1414i0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final boolean f1415j0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f1416k0 = true;
    public ViewGroup A;
    public TextView B;
    public View C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public f0[] L;
    public f0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Configuration R;
    public final int S;
    public int T;
    public int U;
    public boolean V;
    public b0 W;
    public b0 X;
    public boolean Y;
    public int Z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1418b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Rect f1419c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Rect f1420d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public l0 f1421e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public OnBackInvokedDispatcher f1422f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public OnBackInvokedCallback f1423g0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f1425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window f1426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a0 f1427m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f1428n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x0 f1429o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i.l f1430p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f1431q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s1 f1432r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public t f1433s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public t f1434t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i.c f1435u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContextView f1436v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PopupWindow f1437w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public s f1438x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1440z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public j1 f1439y = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final s f1417a0 = new s(this, 0);

    public g0(Context context, Window window, n nVar, Object obj) {
        m mVar;
        this.S = -100;
        this.f1425k = context;
        this.f1428n = nVar;
        this.f1424j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof m) {
                        mVar = (m) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                mVar = null;
                break;
            }
            if (mVar != null) {
                this.S = ((g0) mVar.n()).S;
            }
        }
        if (this.S == -100) {
            p.k kVar = f1413h0;
            Integer num = (Integer) kVar.getOrDefault(this.f1424j.getClass().getName(), null);
            if (num != null) {
                this.S = num.intValue();
                kVar.remove(this.f1424j.getClass().getName());
            }
        }
        if (window != null) {
            p(window);
        }
        k.x.d();
    }

    public static g0.g A(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? y.b(configuration) : g0.g.b(x.a(configuration.locale));
    }

    public static g0.g q(Context context) {
        g0.g gVar;
        g0.g gVarB;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33 || (gVar = r.f1500c) == null) {
            return null;
        }
        g0.g gVarA = A(context.getApplicationContext().getResources().getConfiguration());
        int i5 = 0;
        g0.i iVar = gVar.f1997a;
        if (i4 < 24) {
            gVarB = iVar.isEmpty() ? g0.g.f1996b : g0.g.b(iVar.get(0).toString());
        } else if (iVar.isEmpty()) {
            gVarB = g0.g.f1996b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (i5 < gVarA.f1997a.size() + iVar.size()) {
                Locale locale = i5 < iVar.size() ? iVar.get(i5) : gVarA.f1997a.get(i5 - iVar.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i5++;
            }
            gVarB = g0.g.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
        }
        return gVarB.f1997a.isEmpty() ? gVarA : gVarB;
    }

    public static Configuration u(Context context, int i4, g0.g gVar, Configuration configuration, boolean z3) {
        int i5;
        if (i4 == 1) {
            i5 = 16;
        } else if (i4 != 2) {
            i5 = z3 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i5 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i5 | (configuration2.uiMode & (-49));
        if (gVar != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                y.d(configuration2, gVar);
            } else {
                g0.i iVar = gVar.f1997a;
                w.b(configuration2, iVar.get(0));
                w.a(configuration2, iVar.get(0));
            }
        }
        return configuration2;
    }

    public final f0 B(int i4) {
        f0[] f0VarArr = this.L;
        if (f0VarArr == null || f0VarArr.length <= i4) {
            f0[] f0VarArr2 = new f0[i4 + 1];
            if (f0VarArr != null) {
                System.arraycopy(f0VarArr, 0, f0VarArr2, 0, f0VarArr.length);
            }
            this.L = f0VarArr2;
            f0VarArr = f0VarArr2;
        }
        f0 f0Var = f0VarArr[i4];
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0();
        f0Var2.f1397a = i4;
        f0Var2.f1410n = false;
        f0VarArr[i4] = f0Var2;
        return f0Var2;
    }

    public final void C() {
        x();
        if (this.F && this.f1429o == null) {
            Object obj = this.f1424j;
            if (obj instanceof Activity) {
                this.f1429o = new x0((Activity) obj, this.G);
            } else if (obj instanceof Dialog) {
                this.f1429o = new x0((Dialog) obj);
            }
            x0 x0Var = this.f1429o;
            if (x0Var != null) {
                x0Var.S0(this.f1418b0);
            }
        }
    }

    public final void D(int i4) {
        this.Z = (1 << i4) | this.Z;
        if (this.Y) {
            return;
        }
        View decorView = this.f1426l.getDecorView();
        WeakHashMap weakHashMap = k0.w0.f3122a;
        k0.f0.m(decorView, this.f1417a0);
        this.Y = true;
    }

    public final int E(Context context, int i4) {
        if (i4 == -100) {
            return -1;
        }
        if (i4 != -1) {
            if (i4 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return z(context).d();
            }
            if (i4 != 1 && i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.X == null) {
                    this.X = new b0(this, context);
                }
                return this.X.d();
            }
        }
        return i4;
    }

    public final boolean F() {
        t1 t1Var;
        x3 x3Var;
        boolean z3 = this.N;
        this.N = false;
        f0 f0VarB = B(0);
        if (f0VarB.f1409m) {
            if (!z3) {
                t(f0VarB, true);
            }
            return true;
        }
        i.c cVar = this.f1435u;
        if (cVar != null) {
            cVar.a();
            return true;
        }
        C();
        x0 x0Var = this.f1429o;
        if (x0Var == null || (t1Var = x0Var.f1534j) == null || (x3Var = ((b4) t1Var).f2640a.L) == null || x3Var.f2985b == null) {
            return false;
        }
        x3 x3Var2 = ((b4) t1Var).f2640a.L;
        j.q qVar = x3Var2 == null ? null : x3Var2.f2985b;
        if (qVar != null) {
            qVar.collapseActionView();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0172, code lost:
    
        if (r3.f2421f.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(f.f0 r19, android.view.KeyEvent r20) {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.g0.G(f.f0, android.view.KeyEvent):void");
    }

    public final boolean H(f0 f0Var, int i4, KeyEvent keyEvent) {
        j.o oVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((f0Var.f1407k || I(f0Var, keyEvent)) && (oVar = f0Var.f1404h) != null) {
            return oVar.performShortcut(i4, keyEvent, 1);
        }
        return false;
    }

    public final boolean I(f0 f0Var, KeyEvent keyEvent) {
        s1 s1Var;
        s1 s1Var2;
        Resources.Theme themeNewTheme;
        s1 s1Var3;
        s1 s1Var4;
        if (this.Q) {
            return false;
        }
        if (f0Var.f1407k) {
            return true;
        }
        f0 f0Var2 = this.M;
        if (f0Var2 != null && f0Var2 != f0Var) {
            t(f0Var2, false);
        }
        Window.Callback callback = this.f1426l.getCallback();
        int i4 = f0Var.f1397a;
        if (callback != null) {
            f0Var.f1403g = callback.onCreatePanelView(i4);
        }
        boolean z3 = i4 == 0 || i4 == 108;
        if (z3 && (s1Var4 = this.f1432r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) s1Var4;
            actionBarOverlayLayout.k();
            ((b4) actionBarOverlayLayout.f250e).f2651l = true;
        }
        if (f0Var.f1403g == null) {
            j.o oVar = f0Var.f1404h;
            if (oVar == null || f0Var.f1411o) {
                if (oVar == null) {
                    Context context = this.f1425k;
                    if ((i4 == 0 || i4 == 108) && this.f1432r != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(top.niunaijun.blackbox.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(top.niunaijun.blackbox.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(top.niunaijun.blackbox.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            i.f fVar = new i.f(context, 0);
                            fVar.getTheme().setTo(themeNewTheme);
                            context = fVar;
                        }
                    }
                    j.o oVar2 = new j.o(context);
                    oVar2.f2433e = this;
                    j.o oVar3 = f0Var.f1404h;
                    if (oVar2 != oVar3) {
                        if (oVar3 != null) {
                            oVar3.r(f0Var.f1405i);
                        }
                        f0Var.f1404h = oVar2;
                        j.k kVar = f0Var.f1405i;
                        if (kVar != null) {
                            oVar2.b(kVar, oVar2.f2429a);
                        }
                    }
                    if (f0Var.f1404h == null) {
                        return false;
                    }
                }
                if (z3 && (s1Var2 = this.f1432r) != null) {
                    if (this.f1433s == null) {
                        this.f1433s = new t(this, 3);
                    }
                    ((ActionBarOverlayLayout) s1Var2).l(f0Var.f1404h, this.f1433s);
                }
                f0Var.f1404h.w();
                if (!callback.onCreatePanelMenu(i4, f0Var.f1404h)) {
                    j.o oVar4 = f0Var.f1404h;
                    if (oVar4 != null) {
                        if (oVar4 != null) {
                            oVar4.r(f0Var.f1405i);
                        }
                        f0Var.f1404h = null;
                    }
                    if (z3 && (s1Var = this.f1432r) != null) {
                        ((ActionBarOverlayLayout) s1Var).l(null, this.f1433s);
                    }
                    return false;
                }
                f0Var.f1411o = false;
            }
            f0Var.f1404h.w();
            Bundle bundle = f0Var.f1412p;
            if (bundle != null) {
                f0Var.f1404h.s(bundle);
                f0Var.f1412p = null;
            }
            if (!callback.onPreparePanel(0, f0Var.f1403g, f0Var.f1404h)) {
                if (z3 && (s1Var3 = this.f1432r) != null) {
                    ((ActionBarOverlayLayout) s1Var3).l(null, this.f1433s);
                }
                f0Var.f1404h.v();
                return false;
            }
            f0Var.f1404h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            f0Var.f1404h.v();
        }
        f0Var.f1407k = true;
        f0Var.f1408l = false;
        this.M = f0Var;
        return true;
    }

    public final void J() {
        if (this.f1440z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void K() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z3 = false;
            if (this.f1422f0 != null && (B(0).f1409m || this.f1435u != null)) {
                z3 = true;
            }
            if (z3 && this.f1423g0 == null) {
                this.f1423g0 = z.b(this.f1422f0, this);
            } else {
                if (z3 || (onBackInvokedCallback = this.f1423g0) == null) {
                    return;
                }
                z.c(this.f1422f0, onBackInvokedCallback);
            }
        }
    }

    public final int L(h2 h2Var, Rect rect) {
        int iD;
        boolean z3;
        boolean z4;
        int iA;
        if (h2Var != null) {
            iD = h2Var.d();
        } else {
            iD = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f1436v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z3 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1436v.getLayoutParams();
            boolean z5 = true;
            if (this.f1436v.isShown()) {
                if (this.f1419c0 == null) {
                    this.f1419c0 = new Rect();
                    this.f1420d0 = new Rect();
                }
                Rect rect2 = this.f1419c0;
                Rect rect3 = this.f1420d0;
                if (h2Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(h2Var.b(), h2Var.d(), h2Var.c(), h2Var.a());
                }
                ViewGroup viewGroup = this.A;
                Method method = i4.f2766a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect2, rect3);
                    } catch (Exception e4) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e4);
                    }
                }
                int i4 = rect2.top;
                int i5 = rect2.left;
                int i6 = rect2.right;
                ViewGroup viewGroup2 = this.A;
                WeakHashMap weakHashMap = k0.w0.f3122a;
                h2 h2VarA = k0.m0.a(viewGroup2);
                int iB = h2VarA == null ? 0 : h2VarA.b();
                int iC = h2VarA == null ? 0 : h2VarA.c();
                if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                    z4 = false;
                } else {
                    marginLayoutParams.topMargin = i4;
                    marginLayoutParams.leftMargin = i5;
                    marginLayoutParams.rightMargin = i6;
                    z4 = true;
                }
                Context context = this.f1425k;
                if (i4 <= 0 || this.C != null) {
                    View view = this.C;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i7 = marginLayoutParams2.height;
                        int i8 = marginLayoutParams.topMargin;
                        if (i7 != i8 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i8;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(context);
                    this.C = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.A.addView(this.C, -1, layoutParams);
                }
                View view3 = this.C;
                z5 = view3 != null;
                if (z5 && view3.getVisibility() != 0) {
                    View view4 = this.C;
                    if ((k0.f0.g(view4) & JarConfig.DEFAULT_BUFFER_SIZE) != 0) {
                        Object obj = b0.e.f632a;
                        iA = b0.d.a(context, top.niunaijun.blackbox.R.color.abc_decor_view_status_guard_light);
                    } else {
                        Object obj2 = b0.e.f632a;
                        iA = b0.d.a(context, top.niunaijun.blackbox.R.color.abc_decor_view_status_guard);
                    }
                    view4.setBackgroundColor(iA);
                }
                if (!this.H && z5) {
                    iD = 0;
                }
                z3 = z5;
                z5 = z4;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z3 = false;
            } else {
                z3 = false;
                z5 = false;
            }
            if (z5) {
                this.f1436v.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.C;
        if (view5 != null) {
            view5.setVisibility(z3 ? 0 : 8);
        }
        return iD;
    }

    @Override // f.r
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1425k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g0) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // f.r
    public final void b() {
        if (this.f1429o != null) {
            C();
            this.f1429o.getClass();
            D(0);
        }
    }

    @Override // f.r
    public final void d() throws IllegalAccessException {
        String strO;
        this.O = true;
        o(false, true);
        y();
        Object obj = this.f1424j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strO = d3.g.o(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e4) {
                    throw new IllegalArgumentException(e4);
                }
            } catch (IllegalArgumentException unused) {
                strO = null;
            }
            if (strO != null) {
                x0 x0Var = this.f1429o;
                if (x0Var == null) {
                    this.f1418b0 = true;
                } else {
                    x0Var.S0(true);
                }
            }
            synchronized (r.f1505h) {
                r.f(this);
                r.f1504g.add(new WeakReference(this));
            }
        }
        this.R = new Configuration(this.f1425k.getResources().getConfiguration());
        this.P = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // f.r
    public final void e() {
        if (this.f1424j instanceof Activity) {
            synchronized (r.f1505h) {
                r.f(this);
            }
        }
        if (this.Y) {
            this.f1426l.getDecorView().removeCallbacks(this.f1417a0);
        }
        this.Q = true;
        if (this.S != -100) {
            Object obj = this.f1424j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f1413h0.put(this.f1424j.getClass().getName(), Integer.valueOf(this.S));
            } else {
                f1413h0.remove(this.f1424j.getClass().getName());
            }
        } else {
            f1413h0.remove(this.f1424j.getClass().getName());
        }
        b0 b0Var = this.W;
        if (b0Var != null) {
            b0Var.a();
        }
        b0 b0Var2 = this.X;
        if (b0Var2 != null) {
            b0Var2.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.f() != false) goto L20;
     */
    @Override // j.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(j.o r6) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.g0.g(j.o):void");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // j.m
    public final boolean h(j.o oVar, MenuItem menuItem) {
        f0 f0Var;
        Window.Callback callback = this.f1426l.getCallback();
        if (callback != null && !this.Q) {
            j.o oVarK = oVar.k();
            f0[] f0VarArr = this.L;
            int length = f0VarArr != null ? f0VarArr.length : 0;
            for (int i4 = 0; i4 < length; i4++) {
                f0Var = f0VarArr[i4];
                if (f0Var != null && f0Var.f1404h == oVarK) {
                    if (f0Var != null) {
                        return callback.onMenuItemSelected(f0Var.f1397a, menuItem);
                    }
                }
            }
            f0Var = null;
            if (f0Var != null) {
                return callback.onMenuItemSelected(f0Var.f1397a, menuItem);
            }
        }
        return false;
    }

    @Override // f.r
    public final boolean i(int i4) {
        if (i4 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i4 = 108;
        } else if (i4 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i4 = 109;
        }
        if (this.J && i4 == 108) {
            return false;
        }
        if (this.F && i4 == 1) {
            this.F = false;
        }
        if (i4 == 1) {
            J();
            this.J = true;
            return true;
        }
        if (i4 == 2) {
            J();
            this.D = true;
            return true;
        }
        if (i4 == 5) {
            J();
            this.E = true;
            return true;
        }
        if (i4 == 10) {
            J();
            this.H = true;
            return true;
        }
        if (i4 == 108) {
            J();
            this.F = true;
            return true;
        }
        if (i4 != 109) {
            return this.f1426l.requestFeature(i4);
        }
        J();
        this.G = true;
        return true;
    }

    @Override // f.r
    public final void j(int i4) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1425k).inflate(i4, viewGroup);
        this.f1427m.a(this.f1426l.getCallback());
    }

    @Override // f.r
    public final void k(View view) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1427m.a(this.f1426l.getCallback());
    }

    @Override // f.r
    public final void l(View view, ViewGroup.LayoutParams layoutParams) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1427m.a(this.f1426l.getCallback());
    }

    @Override // f.r
    public final void n(CharSequence charSequence) {
        this.f1431q = charSequence;
        s1 s1Var = this.f1432r;
        if (s1Var != null) {
            s1Var.setWindowTitle(charSequence);
            return;
        }
        x0 x0Var = this.f1429o;
        if (x0Var != null) {
            x0Var.U0(charSequence);
            return;
        }
        TextView textView = this.B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00ed  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o(boolean z3, boolean z4) throws IllegalAccessException {
        int i4;
        boolean z5;
        boolean z6;
        Object obj;
        Object obj2;
        Object obj3;
        int i5;
        if (this.Q) {
            return false;
        }
        int i6 = this.S;
        if (i6 == -100) {
            i6 = r.f1499b;
        }
        int i7 = i6;
        Context context = this.f1425k;
        int iE = E(context, i7);
        int i8 = Build.VERSION.SDK_INT;
        g0.g gVarQ = i8 < 33 ? q(context) : null;
        if (!z4 && gVarQ != null) {
            gVarQ = A(context.getResources().getConfiguration());
        }
        Configuration configurationU = u(context, iE, gVarQ, null, false);
        boolean z7 = this.V;
        Object obj4 = this.f1424j;
        if (z7 || !(obj4 instanceof Activity)) {
            this.V = true;
            i4 = this.U;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i4 = 0;
            } else {
                if (i8 >= 29) {
                    i5 = 269221888;
                } else {
                    i5 = i8 >= 24 ? 786432 : 0;
                }
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj4.getClass()), i5);
                    if (activityInfo != null) {
                        this.U = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e4) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e4);
                    this.U = 0;
                }
                this.V = true;
                i4 = this.U;
            }
        }
        Configuration configuration = this.R;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i9 = configuration.uiMode & 48;
        int i10 = configurationU.uiMode & 48;
        g0.g gVarA = A(configuration);
        g0.g gVarA2 = gVarQ == null ? null : A(configurationU);
        int i11 = i9 != i10 ? 512 : 0;
        if (gVarA2 != null && !gVarA.equals(gVarA2)) {
            i11 |= 8196;
        }
        int i12 = 4;
        if (((~i4) & i11) != 0 && z3 && this.O && ((f1415j0 || this.P) && (obj4 instanceof Activity))) {
            Activity activity = (Activity) obj4;
            if (activity.isChild()) {
                z5 = false;
            } else {
                int i13 = a0.g.f80b;
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new a.d(i12, activity));
                }
                z5 = true;
            }
        } else {
            z5 = false;
        }
        if (z5 || i11 == 0) {
            z6 = z5;
        } else {
            boolean z8 = (i4 & i11) == i11;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i10;
            if (gVarA2 != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    y.d(configuration2, gVarA2);
                } else {
                    g0.i iVar = gVarA2.f1997a;
                    w.b(configuration2, iVar.get(0));
                    w.a(configuration2, iVar.get(0));
                }
            }
            resources.updateConfiguration(configuration2, null);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 < 26 && i14 < 28) {
                if (i14 >= 24) {
                    if (!k3.p.f3411h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            k3.p.f3410g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e5);
                        }
                        k3.p.f3411h = true;
                    }
                    Field field = k3.p.f3410g;
                    if (field != null) {
                        try {
                            obj2 = field.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e6);
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!k3.p.f3405b) {
                                try {
                                    Field declaredField2 = obj2.getClass().getDeclaredField("mDrawableCache");
                                    k3.p.f3404a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e7) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e7);
                                }
                                k3.p.f3405b = true;
                            }
                            Field field2 = k3.p.f3404a;
                            if (field2 != null) {
                                try {
                                    obj3 = field2.get(obj2);
                                } catch (IllegalAccessException e8) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e8);
                                    obj3 = null;
                                }
                            } else {
                                obj3 = null;
                            }
                            if (obj3 != null) {
                                k3.p.g(obj3);
                            }
                        }
                    }
                } else {
                    if (!k3.p.f3405b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            k3.p.f3404a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e9) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e9);
                        }
                        k3.p.f3405b = true;
                    }
                    Field field3 = k3.p.f3404a;
                    if (field3 != null) {
                        try {
                            obj = field3.get(resources);
                        } catch (IllegalAccessException e10) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e10);
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        k3.p.g(obj);
                    }
                }
            }
            int i15 = this.T;
            if (i15 != 0) {
                context.setTheme(i15);
                z6 = true;
                context.getTheme().applyStyle(this.T, true);
            } else {
                z6 = true;
            }
            if (z8 && (obj4 instanceof Activity)) {
                Activity activity2 = (Activity) obj4;
                if (activity2 instanceof androidx.lifecycle.u) {
                    if (((androidx.lifecycle.u) activity2).h().f546d.compareTo(androidx.lifecycle.m.f517e) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.P && !this.Q) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z6 && (obj4 instanceof m)) {
            if ((i11 & 512) != 0) {
                ((m) obj4).getClass();
            }
            if ((i11 & 4) != 0) {
                ((m) obj4).getClass();
            }
        }
        if (z6 && gVarA2 != null) {
            g0.g gVarA3 = A(context.getResources().getConfiguration());
            if (Build.VERSION.SDK_INT >= 24) {
                y.c(gVarA3);
            } else {
                Locale.setDefault(gVarA3.f1997a.get(0));
            }
        }
        if (i7 == 0) {
            z(context).g();
        } else {
            b0 b0Var = this.W;
            if (b0Var != null) {
                b0Var.a();
            }
        }
        if (i7 == 3) {
            if (this.X == null) {
                this.X = new b0(this, context);
            }
            this.X.g();
        } else {
            b0 b0Var2 = this.X;
            if (b0Var2 != null) {
                b0Var2.a();
            }
        }
        return z6;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View j0Var;
        if (this.f1421e0 == null) {
            int[] iArr = e.a.f1331j;
            Context context2 = this.f1425k;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                this.f1421e0 = new l0();
            } else {
                try {
                    this.f1421e0 = (l0) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f1421e0 = new l0();
                }
            }
        }
        l0 l0Var = this.f1421e0;
        int i4 = g4.f2745a;
        l0Var.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f1346y, 0, 0);
        byte b4 = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context fVar = (resourceId == 0 || ((context instanceof i.f) && ((i.f) context).f2187a == resourceId)) ? context : new i.f(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b4 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b4 = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b4 = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b4 = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b4 = -1;
                }
                break;
            case -658531749:
                b4 = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b4 = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b4 = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b4 = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b4 = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b4 = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b4 = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b4 = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b4 = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b4 = -1;
                break;
        }
        View view2 = null;
        switch (b4) {
            case 0:
                j0Var = new k.j0(fVar, attributeSet);
                break;
            case 1:
                j0Var = new k.u(fVar, attributeSet);
                break;
            case 2:
                j0Var = new k.f0(fVar, attributeSet);
                break;
            case 3:
                i1 i1VarE = l0Var.e(fVar, attributeSet);
                l0Var.g(i1VarE, str);
                j0Var = i1VarE;
                break;
            case 4:
                j0Var = new k.c0(fVar, attributeSet, top.niunaijun.blackbox.R.attr.imageButtonStyle);
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                j0Var = new k.l0(fVar, attributeSet);
                break;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                j0Var = new k.w0(fVar, attributeSet);
                break;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                k.i0 i0VarD = l0Var.d(fVar, attributeSet);
                l0Var.g(i0VarD, str);
                j0Var = i0VarD;
                break;
            case 8:
                j0Var = new q1(fVar, attributeSet);
                break;
            case 9:
                j0Var = new k.e0(fVar, attributeSet, 0);
                break;
            case JarConfig.MAX_CACHE_SIZE /* 10 */:
                k.q qVarA = l0Var.a(fVar, attributeSet);
                l0Var.g(qVarA, str);
                j0Var = qVarA;
                break;
            case 11:
                k.t tVarC = l0Var.c(fVar, attributeSet);
                l0Var.g(tVarC, str);
                j0Var = tVarC;
                break;
            case 12:
                j0Var = new k.z(fVar, attributeSet);
                break;
            case 13:
                k.s sVarB = l0Var.b(fVar, attributeSet);
                l0Var.g(sVarB, str);
                j0Var = sVarB;
                break;
            default:
                j0Var = null;
                break;
        }
        if (j0Var == null && context != fVar) {
            Object[] objArr = l0Var.f1486a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = fVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i5 = 0;
                    while (true) {
                        String[] strArr = l0.f1484g;
                        if (i5 < 3) {
                            View viewF = l0Var.f(str, strArr[i5], fVar);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i5++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = l0Var.f(str, null, fVar);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            j0Var = view2;
        }
        if (j0Var != null) {
            Context context3 = j0Var.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = k0.w0.f3122a;
                if (k0.e0.a(j0Var)) {
                    TypedArray typedArrayObtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, l0.f1480c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        j0Var.setOnClickListener(new k0(j0Var, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes3 = fVar.obtainStyledAttributes(attributeSet, l0.f1481d);
                if (typedArrayObtainStyledAttributes3.hasValue(0)) {
                    boolean z3 = typedArrayObtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = k0.w0.f3122a;
                    new k0.b0(top.niunaijun.blackbox.R.id.tag_accessibility_heading, 3).b(j0Var, Boolean.valueOf(z3));
                }
                typedArrayObtainStyledAttributes3.recycle();
                TypedArray typedArrayObtainStyledAttributes4 = fVar.obtainStyledAttributes(attributeSet, l0.f1482e);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    k0.w0.m(j0Var, typedArrayObtainStyledAttributes4.getString(0));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = fVar.obtainStyledAttributes(attributeSet, l0.f1483f);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    boolean z4 = typedArrayObtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = k0.w0.f3122a;
                    new k0.b0(top.niunaijun.blackbox.R.id.tag_screen_reader_focusable, 0).b(j0Var, Boolean.valueOf(z4));
                }
                typedArrayObtainStyledAttributes5.recycle();
            }
        }
        return j0Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    public final void p(Window window) {
        Drawable drawableG;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f1426l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof a0) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        a0 a0Var = new a0(this, callback);
        this.f1427m = a0Var;
        window.setCallback(a0Var);
        int[] iArr = f1414i0;
        Context context = this.f1425k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableG = null;
        } else {
            k.x xVarA = k.x.a();
            synchronized (xVarA) {
                drawableG = xVarA.f2973a.g(context, resourceId, true);
            }
        }
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f1426l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f1422f0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f1423g0) != null) {
            z.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1423g0 = null;
        }
        Object obj = this.f1424j;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f1422f0 = z.a(activity);
            } else {
                this.f1422f0 = null;
            }
        } else {
            this.f1422f0 = null;
        }
        K();
    }

    public final void r(int i4, f0 f0Var, j.o oVar) {
        if (oVar == null) {
            if (f0Var == null && i4 >= 0) {
                f0[] f0VarArr = this.L;
                if (i4 < f0VarArr.length) {
                    f0Var = f0VarArr[i4];
                }
            }
            if (f0Var != null) {
                oVar = f0Var.f1404h;
            }
        }
        if ((f0Var == null || f0Var.f1409m) && !this.Q) {
            a0 a0Var = this.f1427m;
            Window.Callback callback = this.f1426l.getCallback();
            a0Var.getClass();
            try {
                a0Var.f1361d = true;
                callback.onPanelClosed(i4, oVar);
            } finally {
                a0Var.f1361d = false;
            }
        }
    }

    public final void s(j.o oVar) {
        k.m mVar;
        if (this.K) {
            return;
        }
        this.K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1432r;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((b4) actionBarOverlayLayout.f250e).f2640a.f319a;
        if (actionMenuView != null && (mVar = actionMenuView.f276t) != null) {
            mVar.c();
            k.h hVar = mVar.f2803t;
            if (hVar != null && hVar.b()) {
                hVar.f2348j.dismiss();
            }
        }
        Window.Callback callback = this.f1426l.getCallback();
        if (callback != null && !this.Q) {
            callback.onPanelClosed(108, oVar);
        }
        this.K = false;
    }

    public final void t(f0 f0Var, boolean z3) {
        e0 e0Var;
        s1 s1Var;
        k.m mVar;
        if (z3 && f0Var.f1397a == 0 && (s1Var = this.f1432r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) s1Var;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((b4) actionBarOverlayLayout.f250e).f2640a.f319a;
            if (actionMenuView != null && (mVar = actionMenuView.f276t) != null && mVar.f()) {
                s(f0Var.f1404h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f1425k.getSystemService("window");
        if (windowManager != null && f0Var.f1409m && (e0Var = f0Var.f1401e) != null) {
            windowManager.removeView(e0Var);
            if (z3) {
                r(f0Var.f1397a, f0Var, null);
            }
        }
        f0Var.f1407k = false;
        f0Var.f1408l = false;
        f0Var.f1409m = false;
        f0Var.f1402f = null;
        f0Var.f1410n = true;
        if (this.M == f0Var) {
            this.M = null;
        }
        if (f0Var.f1397a == 0) {
            K();
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x0121  */
    public final boolean v(KeyEvent keyEvent) {
        View decorView;
        boolean z3;
        ActionMenuView actionMenuView;
        k.m mVar;
        k.m mVar2;
        k.m mVar3;
        Object obj = this.f1424j;
        if (((obj instanceof k0.m) || (obj instanceof i0)) && (decorView = this.f1426l.getDecorView()) != null && g2.j.E(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            a0 a0Var = this.f1427m;
            Window.Callback callback = this.f1426l.getCallback();
            a0Var.getClass();
            try {
                a0Var.f1360c = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                a0Var.f1360c = false;
                if (zDispatchKeyEvent) {
                    return true;
                }
            } catch (Throwable th) {
                a0Var.f1360c = false;
                throw th;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.N = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                f0 f0VarB = B(0);
                if (f0VarB.f1409m) {
                    return true;
                }
                I(f0VarB, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.f1435u != null) {
                    return true;
                }
                f0 f0VarB2 = B(0);
                s1 s1Var = this.f1432r;
                Context context = this.f1425k;
                if (s1Var != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) s1Var;
                    actionBarOverlayLayout.k();
                    Toolbar toolbar = ((b4) actionBarOverlayLayout.f250e).f2640a;
                    if (toolbar.getVisibility() != 0 || (actionMenuView = toolbar.f319a) == null || !actionMenuView.f275s || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                        z3 = f0VarB2.f1409m;
                        if (!z3 || f0VarB2.f1408l) {
                            t(f0VarB2, true);
                            if (!z3) {
                                return true;
                            }
                        } else {
                            if (!f0VarB2.f1407k) {
                                return true;
                            }
                            if (f0VarB2.f1411o) {
                                f0VarB2.f1407k = false;
                                if (!I(f0VarB2, keyEvent)) {
                                    return true;
                                }
                            }
                            G(f0VarB2, keyEvent);
                        }
                    } else {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f1432r;
                        actionBarOverlayLayout2.k();
                        ActionMenuView actionMenuView2 = ((b4) actionBarOverlayLayout2.f250e).f2640a.f319a;
                        if (actionMenuView2 != null && (mVar2 = actionMenuView2.f276t) != null && mVar2.f()) {
                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f1432r;
                            actionBarOverlayLayout3.k();
                            ActionMenuView actionMenuView3 = ((b4) actionBarOverlayLayout3.f250e).f2640a.f319a;
                            if (actionMenuView3 == null || (mVar3 = actionMenuView3.f276t) == null || !mVar3.c()) {
                                return true;
                            }
                        } else {
                            if (this.Q || !I(f0VarB2, keyEvent)) {
                                return true;
                            }
                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f1432r;
                            actionBarOverlayLayout4.k();
                            ActionMenuView actionMenuView4 = ((b4) actionBarOverlayLayout4.f250e).f2640a.f319a;
                            if (actionMenuView4 == null || (mVar = actionMenuView4.f276t) == null || !mVar.l()) {
                                return true;
                            }
                        }
                    }
                } else {
                    z3 = f0VarB2.f1409m;
                    if (z3) {
                        t(f0VarB2, true);
                        if (!z3) {
                            return true;
                        }
                    } else {
                        t(f0VarB2, true);
                        if (!z3) {
                            return true;
                        }
                    }
                }
                AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                if (audioManager != null) {
                    audioManager.playSoundEffect(0);
                    return true;
                }
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                return true;
            }
        } else if (F()) {
            return true;
        }
        return false;
    }

    public final void w(int i4) {
        f0 f0VarB = B(i4);
        if (f0VarB.f1404h != null) {
            Bundle bundle = new Bundle();
            f0VarB.f1404h.t(bundle);
            if (bundle.size() > 0) {
                f0VarB.f1412p = bundle;
            }
            f0VarB.f1404h.w();
            f0VarB.f1404h.clear();
        }
        f0VarB.f1411o = true;
        f0VarB.f1410n = true;
        if ((i4 == 108 || i4 == 0) && this.f1432r != null) {
            f0 f0VarB2 = B(0);
            f0VarB2.f1407k = false;
            I(f0VarB2, null);
        }
    }

    public final void x() {
        ViewGroup viewGroup;
        if (this.f1440z) {
            return;
        }
        int[] iArr = e.a.f1331j;
        Context context = this.f1425k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        int i4 = 0;
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            i(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            i(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            i(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            i(10);
        }
        this.I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        y();
        this.f1426l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i5 = 2;
        if (this.J) {
            viewGroup = this.H ? (ViewGroup) layoutInflaterFrom.inflate(top.niunaijun.blackbox.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(top.niunaijun.blackbox.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(top.niunaijun.blackbox.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.G = false;
            this.F = false;
        } else if (this.F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(top.niunaijun.blackbox.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new i.f(context, typedValue.resourceId) : context).inflate(top.niunaijun.blackbox.R.layout.abc_screen_toolbar, (ViewGroup) null);
            s1 s1Var = (s1) viewGroup.findViewById(top.niunaijun.blackbox.R.id.decor_content_parent);
            this.f1432r = s1Var;
            s1Var.setWindowCallback(this.f1426l.getCallback());
            if (this.G) {
                ((ActionBarOverlayLayout) this.f1432r).j(109);
            }
            if (this.D) {
                ((ActionBarOverlayLayout) this.f1432r).j(2);
            }
            if (this.E) {
                ((ActionBarOverlayLayout) this.f1432r).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.F + ", windowActionBarOverlay: " + this.G + ", android:windowIsFloating: " + this.I + ", windowActionModeOverlay: " + this.H + ", windowNoTitle: " + this.J + " }");
        }
        t tVar = new t(this, i4);
        WeakHashMap weakHashMap = k0.w0.f3122a;
        k0.l0.u(viewGroup, tVar);
        if (this.f1432r == null) {
            this.B = (TextView) viewGroup.findViewById(top.niunaijun.blackbox.R.id.title);
        }
        Method method = i4.f2766a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e4) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e4);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e5) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e5);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(top.niunaijun.blackbox.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f1426l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f1426l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new t(this, i5));
        this.A = viewGroup;
        Object obj = this.f1424j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f1431q;
        if (!TextUtils.isEmpty(title)) {
            s1 s1Var2 = this.f1432r;
            if (s1Var2 != null) {
                s1Var2.setWindowTitle(title);
            } else {
                x0 x0Var = this.f1429o;
                if (x0Var != null) {
                    x0Var.U0(title);
                } else {
                    TextView textView = this.B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.A.findViewById(R.id.content);
        View decorView = this.f1426l.getDecorView();
        contentFrameLayout2.f293g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = k0.w0.f3122a;
        if (k0.i0.c(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f1440z = true;
        f0 f0VarB = B(0);
        if (this.Q || f0VarB.f1404h != null) {
            return;
        }
        D(108);
    }

    public final void y() {
        if (this.f1426l == null) {
            Object obj = this.f1424j;
            if (obj instanceof Activity) {
                p(((Activity) obj).getWindow());
            }
        }
        if (this.f1426l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final d0 z(Context context) {
        if (this.W == null) {
            if (c.f1368e == null) {
                Context applicationContext = context.getApplicationContext();
                c.f1368e = new c(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.W = new b0(this, c.f1368e);
        }
        return this.W;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
