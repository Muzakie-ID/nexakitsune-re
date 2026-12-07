package k;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.utils.StoragePermissionHelper;

/* JADX INFO: loaded from: classes.dex */
public class n2 implements j.g0 {
    public static final Method A;
    public static final Method B;
    public static final Method C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f2817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f2818c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2822g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2826k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k2 f2829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f2830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f2831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f2832q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f2837v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Rect f2839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final g0 f2841z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2819d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2820e = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2823h = StoragePermissionHelper.REQUEST_CODE_MANAGE_STORAGE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2827l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2828m = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g2 f2833r = new g2(this, 2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m2 f2834s = new m2(0, this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l2 f2835t = new l2(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g2 f2836u = new g2(this, 1);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f2838w = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                C = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                B = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public n2(Context context, AttributeSet attributeSet, int i4, int i5) {
        int resourceId;
        this.f2816a = context;
        this.f2837v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f1336o, i4, i5);
        this.f2821f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f2822g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2824i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        g0 g0Var = new g0(context, attributeSet, i4, i5);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, e.a.f1340s, i4, i5);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            o0.n.c(g0Var, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        g0Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : d3.g.j(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f2841z = g0Var;
        g0Var.setInputMethodMode(1);
    }

    public final int a() {
        return this.f2821f;
    }

    @Override // j.g0
    public final boolean b() {
        return this.f2841z.isShowing();
    }

    @Override // j.g0
    public final void c() {
        int i4;
        int iA;
        int iMakeMeasureSpec;
        int paddingBottom;
        a2 a2Var;
        a2 a2Var2 = this.f2818c;
        g0 g0Var = this.f2841z;
        Context context = this.f2816a;
        if (a2Var2 == null) {
            a2 a2VarQ = q(context, !this.f2840y);
            this.f2818c = a2VarQ;
            a2VarQ.setAdapter(this.f2817b);
            this.f2818c.setOnItemClickListener(this.f2831p);
            this.f2818c.setFocusable(true);
            this.f2818c.setFocusableInTouchMode(true);
            this.f2818c.setOnItemSelectedListener(new h2(0, this));
            this.f2818c.setOnScrollListener(this.f2835t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2832q;
            if (onItemSelectedListener != null) {
                this.f2818c.setOnItemSelectedListener(onItemSelectedListener);
            }
            g0Var.setContentView(this.f2818c);
        }
        Drawable background = g0Var.getBackground();
        Rect rect = this.f2838w;
        if (background != null) {
            background.getPadding(rect);
            int i5 = rect.top;
            i4 = rect.bottom + i5;
            if (!this.f2824i) {
                this.f2822g = -i5;
            }
        } else {
            rect.setEmpty();
            i4 = 0;
        }
        boolean z3 = g0Var.getInputMethodMode() == 2;
        View view = this.f2830o;
        int i6 = this.f2822g;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = B;
            if (method != null) {
                try {
                    iA = ((Integer) method.invoke(g0Var, view, Integer.valueOf(i6), Boolean.valueOf(z3))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                    iA = g0Var.getMaxAvailableHeight(view, i6);
                }
            } else {
                iA = g0Var.getMaxAvailableHeight(view, i6);
            }
        } else {
            iA = i2.a(g0Var, view, i6, z3);
        }
        int i7 = this.f2819d;
        if (i7 == -1) {
            paddingBottom = iA + i4;
        } else {
            int i8 = this.f2820e;
            if (i8 != -2) {
                iMakeMeasureSpec = i8 != -1 ? View.MeasureSpec.makeMeasureSpec(i8, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.f2818c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f2818c.getPaddingBottom() + this.f2818c.getPaddingTop() + i4 : 0);
        }
        boolean z4 = this.f2841z.getInputMethodMode() == 2;
        o0.n.d(g0Var, this.f2823h);
        if (g0Var.isShowing()) {
            View view2 = this.f2830o;
            WeakHashMap weakHashMap = k0.w0.f3122a;
            if (k0.i0.b(view2)) {
                int width = this.f2820e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f2830o.getWidth();
                }
                if (i7 == -1) {
                    i7 = z4 ? paddingBottom : -1;
                    if (z4) {
                        g0Var.setWidth(this.f2820e == -1 ? -1 : 0);
                        g0Var.setHeight(0);
                    } else {
                        g0Var.setWidth(this.f2820e == -1 ? -1 : 0);
                        g0Var.setHeight(-1);
                    }
                } else if (i7 == -2) {
                    i7 = paddingBottom;
                }
                g0Var.setOutsideTouchable(true);
                View view3 = this.f2830o;
                int i9 = this.f2821f;
                int i10 = this.f2822g;
                if (width < 0) {
                    width = -1;
                }
                g0Var.update(view3, i9, i10, width, i7 < 0 ? -1 : i7);
                return;
            }
            return;
        }
        int width2 = this.f2820e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f2830o.getWidth();
        }
        if (i7 == -1) {
            i7 = -1;
        } else if (i7 == -2) {
            i7 = paddingBottom;
        }
        g0Var.setWidth(width2);
        g0Var.setHeight(i7);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = A;
            if (method2 != null) {
                try {
                    method2.invoke(g0Var, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            j2.b(g0Var, true);
        }
        g0Var.setOutsideTouchable(true);
        g0Var.setTouchInterceptor(this.f2834s);
        if (this.f2826k) {
            o0.n.c(g0Var, this.f2825j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = C;
            if (method3 != null) {
                try {
                    method3.invoke(g0Var, this.f2839x);
                } catch (Exception e4) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e4);
                }
            }
        } else {
            j2.a(g0Var, this.f2839x);
        }
        o0.m.a(g0Var, this.f2830o, this.f2821f, this.f2822g, this.f2827l);
        this.f2818c.setSelection(-1);
        if ((!this.f2840y || this.f2818c.isInTouchMode()) && (a2Var = this.f2818c) != null) {
            a2Var.setListSelectionHidden(true);
            a2Var.requestLayout();
        }
        if (this.f2840y) {
            return;
        }
        this.f2837v.post(this.f2836u);
    }

    @Override // j.g0
    public final void dismiss() {
        g0 g0Var = this.f2841z;
        g0Var.dismiss();
        g0Var.setContentView(null);
        this.f2818c = null;
        this.f2837v.removeCallbacks(this.f2833r);
    }

    public final Drawable e() {
        return this.f2841z.getBackground();
    }

    @Override // j.g0
    public final a2 f() {
        return this.f2818c;
    }

    public final void h(Drawable drawable) {
        this.f2841z.setBackgroundDrawable(drawable);
    }

    public final void i(int i4) {
        this.f2822g = i4;
        this.f2824i = true;
    }

    public final void l(int i4) {
        this.f2821f = i4;
    }

    public final int n() {
        if (this.f2824i) {
            return this.f2822g;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        k2 k2Var = this.f2829n;
        if (k2Var == null) {
            this.f2829n = new k2(0, this);
        } else {
            ListAdapter listAdapter2 = this.f2817b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(k2Var);
            }
        }
        this.f2817b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2829n);
        }
        a2 a2Var = this.f2818c;
        if (a2Var != null) {
            a2Var.setAdapter(this.f2817b);
        }
    }

    public a2 q(Context context, boolean z3) {
        return new a2(context, z3);
    }

    public final void r(int i4) {
        Drawable background = this.f2841z.getBackground();
        if (background == null) {
            this.f2820e = i4;
            return;
        }
        Rect rect = this.f2838w;
        background.getPadding(rect);
        this.f2820e = rect.left + rect.right + i4;
    }
}
