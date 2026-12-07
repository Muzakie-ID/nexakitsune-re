package f;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import k0.j1;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f1358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f1362e;

    public a0(g0 g0Var, Window.Callback callback) {
        this.f1362e = g0Var;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f1358a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f1359b = true;
            callback.onContentChanged();
        } finally {
            this.f1359b = false;
        }
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f1358a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f1358a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onAttachedToWindow() {
        this.f1358a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f1358a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z3 = this.f1360c;
        Window.Callback callback = this.f1358a;
        if (z3) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f1362e.v(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        w0 w0Var;
        j.o oVar;
        if (this.f1358a.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        g0 g0Var = this.f1362e;
        g0Var.C();
        x0 x0Var = g0Var.f1429o;
        if (x0Var != null && (w0Var = x0Var.f1538n) != null && (oVar = w0Var.f1526d) != null) {
            oVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
            if (oVar.performShortcut(keyCode, keyEvent, 0)) {
                return true;
            }
        }
        f0 f0Var = g0Var.M;
        if (f0Var != null && g0Var.H(f0Var, keyEvent.getKeyCode(), keyEvent)) {
            f0 f0Var2 = g0Var.M;
            if (f0Var2 == null) {
                return true;
            }
            f0Var2.f1408l = true;
            return true;
        }
        if (g0Var.M == null) {
            f0 f0VarB = g0Var.B(0);
            g0Var.I(f0VarB, keyEvent);
            boolean zH = g0Var.H(f0VarB, keyEvent.getKeyCode(), keyEvent);
            f0VarB.f1407k = false;
            if (zH) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f1358a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f1358a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f1358a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void onDetachedFromWindow() {
        this.f1358a.onDetachedFromWindow();
    }

    public final boolean f(int i4, Menu menu) {
        return this.f1358a.onMenuOpened(i4, menu);
    }

    public final void g(int i4, Menu menu) {
        this.f1358a.onPanelClosed(i4, menu);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void onPointerCaptureChanged(boolean z3) {
        i.q.a(this.f1358a, z3);
    }

    public final void i(List list, Menu menu, int i4) {
        i.p.a(this.f1358a, list, menu, i4);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f1358a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void onWindowFocusChanged(boolean z3) {
        this.f1358a.onWindowFocusChanged(z3);
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f1359b) {
            this.f1358a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i4, Menu menu) {
        if (i4 != 0 || (menu instanceof j.o)) {
            return this.f1358a.onCreatePanelMenu(i4, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i4) {
        return this.f1358a.onCreatePanelView(i4);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        return this.f1358a.onMenuItemSelected(i4, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i4, Menu menu) {
        f(i4, menu);
        g0 g0Var = this.f1362e;
        if (i4 == 108) {
            g0Var.C();
            x0 x0Var = g0Var.f1429o;
            if (x0Var != null && true != x0Var.f1541q) {
                x0Var.f1541q = true;
                ArrayList arrayList = x0Var.f1542r;
                if (arrayList.size() > 0) {
                    androidx.lifecycle.x.q(arrayList.get(0));
                    throw null;
                }
            }
        } else {
            g0Var.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i4, Menu menu) {
        if (this.f1361d) {
            this.f1358a.onPanelClosed(i4, menu);
            return;
        }
        g(i4, menu);
        g0 g0Var = this.f1362e;
        if (i4 != 108) {
            if (i4 != 0) {
                g0Var.getClass();
                return;
            }
            f0 f0VarB = g0Var.B(i4);
            if (f0VarB.f1409m) {
                g0Var.t(f0VarB, false);
                return;
            }
            return;
        }
        g0Var.C();
        x0 x0Var = g0Var.f1429o;
        if (x0Var == null || !x0Var.f1541q) {
            return;
        }
        x0Var.f1541q = false;
        ArrayList arrayList = x0Var.f1542r;
        if (arrayList.size() <= 0) {
            return;
        }
        androidx.lifecycle.x.q(arrayList.get(0));
        throw null;
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i4, View view, Menu menu) {
        j.o oVar = menu instanceof j.o ? (j.o) menu : null;
        if (i4 == 0 && oVar == null) {
            return false;
        }
        if (oVar != null) {
            oVar.f2452x = true;
        }
        boolean zOnPreparePanel = this.f1358a.onPreparePanel(i4, view, menu);
        if (oVar != null) {
            oVar.f2452x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i4) {
        j.o oVar = this.f1362e.B(0).f1404h;
        if (oVar != null) {
            i(list, oVar, i4);
        } else {
            i(list, menu, i4);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return i.o.a(this.f1358a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f1358a.onSearchRequested();
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01ae  */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i4) {
        boolean z3;
        ViewGroup viewGroup;
        g0 g0Var = this.f1362e;
        g0Var.getClass();
        if (i4 != 0) {
            return i.o.b(this.f1358a, callback, i4);
        }
        Context context = g0Var.f1425k;
        i.h hVar = new i.h();
        hVar.f2200b = context;
        hVar.f2199a = callback;
        hVar.f2201c = new ArrayList();
        hVar.f2202d = new p.k();
        i.c cVar = g0Var.f1435u;
        if (cVar != null) {
            cVar.a();
        }
        v vVar = new v(g0Var, hVar);
        g0Var.C();
        x0 x0Var = g0Var.f1429o;
        int i5 = 1;
        n nVar = g0Var.f1428n;
        if (x0Var != null) {
            w0 w0Var = x0Var.f1538n;
            if (w0Var != null) {
                w0Var.a();
            }
            x0Var.f1532h.setHideOnContentScrollEnabled(false);
            x0Var.f1535k.e();
            w0 w0Var2 = new w0(x0Var, x0Var.f1535k.getContext(), vVar);
            j.o oVar = w0Var2.f1526d;
            oVar.w();
            try {
                boolean zE = w0Var2.f1527e.e(w0Var2, oVar);
                oVar.v();
                if (zE) {
                    x0Var.f1538n = w0Var2;
                    w0Var2.i();
                    x0Var.f1535k.c(w0Var2);
                    x0Var.P0(true);
                } else {
                    w0Var2 = null;
                }
                g0Var.f1435u = w0Var2;
                if (w0Var2 != null && nVar != null) {
                    nVar.e();
                }
            } catch (Throwable th) {
                oVar.v();
                throw th;
            }
        }
        if (g0Var.f1435u == null) {
            j1 j1Var = g0Var.f1439y;
            if (j1Var != null) {
                j1Var.b();
            }
            i.c cVar2 = g0Var.f1435u;
            if (cVar2 != null) {
                cVar2.a();
            }
            if (nVar != null && !g0Var.Q) {
                try {
                    nVar.g();
                } catch (AbstractMethodError unused) {
                }
            }
            if (g0Var.f1436v == null) {
                boolean z4 = g0Var.I;
                Context context2 = g0Var.f1425k;
                if (z4) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context2.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context2.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        i.f fVar = new i.f(context2, 0);
                        fVar.getTheme().setTo(themeNewTheme);
                        context2 = fVar;
                    }
                    g0Var.f1436v = new ActionBarContextView(context2, null);
                    PopupWindow popupWindow = new PopupWindow(context2, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    g0Var.f1437w = popupWindow;
                    o0.n.d(popupWindow, 2);
                    g0Var.f1437w.setContentView(g0Var.f1436v);
                    g0Var.f1437w.setWidth(-1);
                    context2.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    g0Var.f1436v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context2.getResources().getDisplayMetrics()));
                    g0Var.f1437w.setHeight(-2);
                    g0Var.f1438x = new s(g0Var, i5);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) g0Var.A.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        g0Var.C();
                        x0 x0Var2 = g0Var.f1429o;
                        Context contextQ0 = x0Var2 != null ? x0Var2.Q0() : null;
                        if (contextQ0 != null) {
                            context2 = contextQ0;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context2));
                        g0Var.f1436v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (g0Var.f1436v != null) {
                j1 j1Var2 = g0Var.f1439y;
                if (j1Var2 != null) {
                    j1Var2.b();
                }
                g0Var.f1436v.e();
                Context context3 = g0Var.f1436v.getContext();
                ActionBarContextView actionBarContextView = g0Var.f1436v;
                i.g gVar = new i.g();
                gVar.f2192c = context3;
                gVar.f2193d = actionBarContextView;
                gVar.f2194e = vVar;
                j.o oVar2 = new j.o(actionBarContextView.getContext());
                oVar2.f2440l = 1;
                gVar.f2197h = oVar2;
                oVar2.f2433e = gVar;
                if (vVar.f1521a.e(gVar, oVar2)) {
                    gVar.i();
                    g0Var.f1436v.c(gVar);
                    g0Var.f1435u = gVar;
                    if (!g0Var.f1440z || (viewGroup = g0Var.A) == null) {
                        z3 = false;
                    } else {
                        WeakHashMap weakHashMap = k0.w0.f3122a;
                        if (k0.i0.c(viewGroup)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                    if (z3) {
                        g0Var.f1436v.setAlpha(0.0f);
                        j1 j1VarA = k0.w0.a(g0Var.f1436v);
                        j1VarA.a(1.0f);
                        g0Var.f1439y = j1VarA;
                        j1VarA.d(new u(i5, g0Var));
                    } else {
                        g0Var.f1436v.setAlpha(1.0f);
                        g0Var.f1436v.setVisibility(0);
                        if (g0Var.f1436v.getParent() instanceof View) {
                            View view = (View) g0Var.f1436v.getParent();
                            WeakHashMap weakHashMap2 = k0.w0.f3122a;
                            k0.j0.c(view);
                        }
                    }
                    if (g0Var.f1437w != null) {
                        g0Var.f1426l.getDecorView().post(g0Var.f1438x);
                    }
                } else {
                    g0Var.f1435u = null;
                }
            }
            if (g0Var.f1435u != null && nVar != null) {
                nVar.e();
            }
            g0Var.K();
            g0Var.f1435u = g0Var.f1435u;
        }
        g0Var.K();
        i.c cVar3 = g0Var.f1435u;
        if (cVar3 != null) {
            return hVar.h(cVar3);
        }
        return null;
    }
}
