package j;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import f.r0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k.a2;
import k.p2;
import k.q2;
import k.t2;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class i extends x implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f2393g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f2396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f2397k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f2401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f2402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2403q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2404r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2405s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2406t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2407u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2409w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b0 f2410x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewTreeObserver f2411y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2412z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2394h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2395i = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r0 f2398l = new r0(2, this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2399m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2400n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2408v = false;

    public i(Context context, View view, int i4, int i5, boolean z3) {
        int i6 = 0;
        this.f2396j = new e(i6, this);
        this.f2397k = new f(i6, this);
        this.f2388b = context;
        this.f2401o = view;
        this.f2390d = i4;
        this.f2391e = i5;
        this.f2392f = z3;
        WeakHashMap weakHashMap = w0.f3122a;
        this.f2403q = k0.g0.d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f2389c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2393g = new Handler();
    }

    @Override // j.c0
    public final void a(o oVar, boolean z3) {
        ArrayList arrayList = this.f2395i;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (oVar == ((h) arrayList.get(i4)).f2366b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 < 0) {
            return;
        }
        int i5 = i4 + 1;
        if (i5 < arrayList.size()) {
            ((h) arrayList.get(i5)).f2366b.c(false);
        }
        h hVar = (h) arrayList.remove(i4);
        hVar.f2366b.r(this);
        boolean z4 = this.A;
        t2 t2Var = hVar.f2365a;
        if (z4) {
            p2.b(t2Var.f2841z, null);
            t2Var.f2841z.setAnimationStyle(0);
        }
        t2Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f2403q = ((h) arrayList.get(size2 - 1)).f2367c;
        } else {
            View view = this.f2401o;
            WeakHashMap weakHashMap = w0.f3122a;
            this.f2403q = k0.g0.d(view) == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z3) {
                ((h) arrayList.get(0)).f2366b.c(false);
                return;
            }
            return;
        }
        dismiss();
        b0 b0Var = this.f2410x;
        if (b0Var != null) {
            b0Var.a(oVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f2411y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f2411y.removeGlobalOnLayoutListener(this.f2396j);
            }
            this.f2411y = null;
        }
        this.f2402p.removeOnAttachStateChangeListener(this.f2397k);
        this.f2412z.onDismiss();
    }

    @Override // j.g0
    public final boolean b() {
        ArrayList arrayList = this.f2395i;
        return arrayList.size() > 0 && ((h) arrayList.get(0)).f2365a.f2841z.isShowing();
    }

    @Override // j.g0
    public final void c() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.f2394h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((o) it.next());
        }
        arrayList.clear();
        View view = this.f2401o;
        this.f2402p = view;
        if (view != null) {
            boolean z3 = this.f2411y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f2411y = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2396j);
            }
            this.f2402p.addOnAttachStateChangeListener(this.f2397k);
        }
    }

    @Override // j.g0
    public final void dismiss() {
        ArrayList arrayList = this.f2395i;
        int size = arrayList.size();
        if (size > 0) {
            h[] hVarArr = (h[]) arrayList.toArray(new h[size]);
            for (int i4 = size - 1; i4 >= 0; i4--) {
                h hVar = hVarArr[i4];
                if (hVar.f2365a.f2841z.isShowing()) {
                    hVar.f2365a.dismiss();
                }
            }
        }
    }

    @Override // j.c0
    public final void e() {
        Iterator it = this.f2395i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((h) it.next()).f2365a.f2818c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((l) adapter).notifyDataSetChanged();
        }
    }

    @Override // j.g0
    public final a2 f() {
        ArrayList arrayList = this.f2395i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((h) arrayList.get(arrayList.size() - 1)).f2365a.f2818c;
    }

    @Override // j.c0
    public final boolean h() {
        return false;
    }

    @Override // j.c0
    public final void j(b0 b0Var) {
        this.f2410x = b0Var;
    }

    @Override // j.c0
    public final boolean k(i0 i0Var) {
        for (h hVar : this.f2395i) {
            if (i0Var == hVar.f2366b) {
                hVar.f2365a.f2818c.requestFocus();
                return true;
            }
        }
        if (!i0Var.hasVisibleItems()) {
            return false;
        }
        l(i0Var);
        b0 b0Var = this.f2410x;
        if (b0Var != null) {
            b0Var.f(i0Var);
        }
        return true;
    }

    @Override // j.x
    public final void l(o oVar) {
        oVar.b(this, this.f2388b);
        if (b()) {
            v(oVar);
        } else {
            this.f2394h.add(oVar);
        }
    }

    @Override // j.x
    public final void n(View view) {
        if (this.f2401o != view) {
            this.f2401o = view;
            int i4 = this.f2399m;
            WeakHashMap weakHashMap = w0.f3122a;
            this.f2400n = Gravity.getAbsoluteGravity(i4, k0.g0.d(view));
        }
    }

    @Override // j.x
    public final void o(boolean z3) {
        this.f2408v = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        h hVar;
        ArrayList arrayList = this.f2395i;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                hVar = null;
                break;
            }
            hVar = (h) arrayList.get(i4);
            if (!hVar.f2365a.f2841z.isShowing()) {
                break;
            } else {
                i4++;
            }
        }
        if (hVar != null) {
            hVar.f2366b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.x
    public final void p(int i4) {
        if (this.f2399m != i4) {
            this.f2399m = i4;
            View view = this.f2401o;
            WeakHashMap weakHashMap = w0.f3122a;
            this.f2400n = Gravity.getAbsoluteGravity(i4, k0.g0.d(view));
        }
    }

    @Override // j.x
    public final void q(int i4) {
        this.f2404r = true;
        this.f2406t = i4;
    }

    @Override // j.x
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f2412z = onDismissListener;
    }

    @Override // j.x
    public final void s(boolean z3) {
        this.f2409w = z3;
    }

    @Override // j.x
    public final void t(int i4) {
        this.f2405s = true;
        this.f2407u = i4;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:58:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x0150  */
    /* JADX WARN: Code duplicated, block: B:65:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:69:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0164  */
    /* JADX WARN: Code duplicated, block: B:72:0x0177  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6 A[PHI: r5
  0x01a6: PHI (r5v14 int) = (r5v5 int), (r5v15 int) binds: [B:81:0x01a8, B:79:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d4  */
    public final void v(o oVar) {
        h hVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i4;
        k.g0 g0Var;
        a2 a2Var;
        int[] iArr;
        Rect rect3;
        int i5;
        boolean z3;
        int[] iArr2;
        int[] iArr3;
        char c4;
        int i6;
        int i7;
        int width;
        Method method;
        MenuItem item;
        l lVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f2388b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        l lVar2 = new l(oVar, layoutInflaterFrom, this.f2392f, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.f2408v) {
            lVar2.f2424c = true;
        } else if (b()) {
            lVar2.f2424c = x.u(oVar);
        }
        int iM = x.m(lVar2, context, this.f2389c);
        t2 t2Var = new t2(context, null, this.f2390d, this.f2391e);
        t2Var.D = this.f2398l;
        t2Var.f2831p = this;
        t2Var.f2841z.setOnDismissListener(this);
        t2Var.f2830o = this.f2401o;
        t2Var.f2827l = this.f2400n;
        t2Var.f2840y = true;
        t2Var.f2841z.setFocusable(true);
        t2Var.f2841z.setInputMethodMode(2);
        t2Var.p(lVar2);
        t2Var.r(iM);
        t2Var.f2827l = this.f2400n;
        ArrayList arrayList = this.f2395i;
        if (arrayList.size() > 0) {
            hVar = (h) arrayList.get(arrayList.size() - 1);
            o oVar2 = hVar.f2366b;
            int size = oVar2.f2434f.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    item = null;
                    break;
                }
                item = oVar2.getItem(i8);
                if (item.hasSubMenu() && oVar == item.getSubMenu()) {
                    break;
                } else {
                    i8++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                a2 a2Var2 = hVar.f2365a.f2818c;
                ListAdapter adapter = a2Var2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    lVar = (l) headerViewListAdapter.getWrappedAdapter();
                } else {
                    lVar = (l) adapter;
                    headersCount = 0;
                }
                int count = lVar.getCount();
                int i9 = 0;
                while (true) {
                    if (i9 >= count) {
                        i9 = -1;
                        break;
                    } else if (item == lVar.getItem(i9)) {
                        break;
                    } else {
                        i9++;
                    }
                }
                if (i9 != -1 && (firstVisiblePosition = (i9 + headersCount) - a2Var2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a2Var2.getChildCount()) {
                    childAt = a2Var2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i4 = Build.VERSION.SDK_INT;
                g0Var = t2Var.f2841z;
                if (i4 <= 28) {
                    method = t2.E;
                    if (method != null) {
                        try {
                            method.invoke(g0Var, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    q2.a(g0Var, false);
                }
                p2.a(t2Var.f2841z, null);
                a2Var = ((h) arrayList.get(arrayList.size() - 1)).f2365a.f2818c;
                iArr = new int[2];
                a2Var.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f2402p.getWindowVisibleDisplayFrame(rect3);
                if (this.f2403q == 1) {
                    if (a2Var.getWidth() + iArr[0] + iM > rect3.right) {
                        i5 = 0;
                    } else {
                        i5 = 1;
                    }
                } else if (iArr[0] - iM < 0) {
                    i5 = 1;
                } else {
                    i5 = 0;
                }
                if (i5 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f2403q = i5;
                if (Build.VERSION.SDK_INT >= 26) {
                    t2Var.f2830o = childAt;
                    i7 = 0;
                    i6 = 0;
                } else {
                    iArr2 = new int[2];
                    this.f2401o.getLocationOnScreen(iArr2);
                    iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.f2400n & 7) == 5) {
                        c4 = 0;
                        iArr2[0] = this.f2401o.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    } else {
                        c4 = 0;
                    }
                    i6 = iArr3[c4] - iArr2[c4];
                    i7 = iArr3[1] - iArr2[1];
                }
                if ((this.f2400n & 5) == 5) {
                    if (z3) {
                        width = i6 + iM;
                    } else {
                        iM = childAt.getWidth();
                        width = i6 - iM;
                    }
                } else if (z3) {
                    width = i6 + childAt.getWidth();
                } else {
                    width = i6 - iM;
                }
                t2Var.f2821f = width;
                t2Var.f2826k = true;
                t2Var.f2825j = true;
                t2Var.i(i7);
            } else {
                if (this.f2404r) {
                    t2Var.f2821f = this.f2406t;
                }
                if (this.f2405s) {
                    t2Var.i(this.f2407u);
                }
                rect = this.f2492a;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                t2Var.f2839x = rect2;
            }
            arrayList.add(new h(t2Var, oVar, this.f2403q));
            t2Var.c();
            a2 a2Var3 = t2Var.f2818c;
            a2Var3.setOnKeyListener(this);
            if (hVar == null || !this.f2409w || oVar.f2441m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) a2Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(oVar.f2441m);
            a2Var3.addHeaderView(frameLayout, null, false);
            t2Var.c();
            return;
        }
        hVar = null;
        childAt = null;
        if (childAt != null) {
            i4 = Build.VERSION.SDK_INT;
            g0Var = t2Var.f2841z;
            if (i4 <= 28) {
                method = t2.E;
                if (method != null) {
                    method.invoke(g0Var, Boolean.FALSE);
                }
            } else {
                q2.a(g0Var, false);
            }
            p2.a(t2Var.f2841z, null);
            a2Var = ((h) arrayList.get(arrayList.size() - 1)).f2365a.f2818c;
            iArr = new int[2];
            a2Var.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f2402p.getWindowVisibleDisplayFrame(rect3);
            if (this.f2403q == 1) {
                if (a2Var.getWidth() + iArr[0] + iM > rect3.right) {
                    i5 = 0;
                } else {
                    i5 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (i5 == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f2403q = i5;
            if (Build.VERSION.SDK_INT >= 26) {
                t2Var.f2830o = childAt;
                i7 = 0;
                i6 = 0;
            } else {
                iArr2 = new int[2];
                this.f2401o.getLocationOnScreen(iArr2);
                iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.f2400n & 7) == 5) {
                    c4 = 0;
                    iArr2[0] = this.f2401o.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                } else {
                    c4 = 0;
                }
                i6 = iArr3[c4] - iArr2[c4];
                i7 = iArr3[1] - iArr2[1];
            }
            if ((this.f2400n & 5) == 5) {
                if (z3) {
                    width = i6 + iM;
                } else {
                    iM = childAt.getWidth();
                    width = i6 - iM;
                }
            } else if (z3) {
                width = i6 + childAt.getWidth();
            } else {
                width = i6 - iM;
            }
            t2Var.f2821f = width;
            t2Var.f2826k = true;
            t2Var.f2825j = true;
            t2Var.i(i7);
        } else {
            if (this.f2404r) {
                t2Var.f2821f = this.f2406t;
            }
            if (this.f2405s) {
                t2Var.i(this.f2407u);
            }
            rect = this.f2492a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            t2Var.f2839x = rect2;
        }
        arrayList.add(new h(t2Var, oVar, this.f2403q));
        t2Var.c();
        a2 a2Var4 = t2Var.f2818c;
        a2Var4.setOnKeyListener(this);
        if (hVar == null) {
        }
    }
}
