package k;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class e4 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static e4 f2689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static e4 f2690l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f2692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d4 f2694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d4 f2695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f4 f2698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2700j;

    /* JADX WARN: Type inference failed for: r0v0, types: [k.d4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [k.d4] */
    public e4(View view, CharSequence charSequence) {
        final int i4 = 0;
        this.f2694d = new Runnable(this) { // from class: k.d4

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ e4 f2681d;

            {
                this.f2681d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                e4 e4Var = this.f2681d;
                switch (i5) {
                    case 0:
                        e4Var.c(false);
                        break;
                    default:
                        e4Var.a();
                        break;
                }
            }
        };
        final int i5 = 1;
        this.f2695e = new Runnable(this) { // from class: k.d4

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ e4 f2681d;

            {
                this.f2681d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i6 = i5;
                e4 e4Var = this.f2681d;
                switch (i6) {
                    case 0:
                        e4Var.c(false);
                        break;
                    default:
                        e4Var.a();
                        break;
                }
            }
        };
        this.f2691a = view;
        this.f2692b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = k0.z0.f3138a;
        this.f2693c = Build.VERSION.SDK_INT >= 28 ? k0.y0.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f2700j = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(e4 e4Var) {
        e4 e4Var2 = f2689k;
        if (e4Var2 != null) {
            e4Var2.f2691a.removeCallbacks(e4Var2.f2694d);
        }
        f2689k = e4Var;
        if (e4Var != null) {
            e4Var.f2691a.postDelayed(e4Var.f2694d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        e4 e4Var = f2690l;
        View view = this.f2691a;
        if (e4Var == this) {
            f2690l = null;
            f4 f4Var = this.f2698h;
            if (f4Var != null) {
                View view2 = f4Var.f2735b;
                if (view2.getParent() != null) {
                    ((WindowManager) f4Var.f2734a.getSystemService("window")).removeView(view2);
                }
                this.f2698h = null;
                this.f2700j = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f2689k == this) {
            b(null);
        }
        view.removeCallbacks(this.f2695e);
    }

    public final void c(boolean z3) {
        int height;
        int i4;
        int i5;
        long longPressTimeout;
        long j4;
        long j5;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        View view = this.f2691a;
        if (k0.i0.b(view)) {
            b(null);
            e4 e4Var = f2690l;
            if (e4Var != null) {
                e4Var.a();
            }
            f2690l = this;
            this.f2699i = z3;
            f4 f4Var = new f4(view.getContext());
            this.f2698h = f4Var;
            int width = this.f2696f;
            int i6 = this.f2697g;
            boolean z4 = this.f2699i;
            View view2 = f4Var.f2735b;
            ViewParent parent = view2.getParent();
            Context context = f4Var.f2734a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            f4Var.f2736c.setText(this.f2692b);
            WindowManager.LayoutParams layoutParams = f4Var.f2737d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i6 + dimensionPixelOffset2;
                i4 = i6 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i4 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z4 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
            } else {
                Rect rect = f4Var.f2738e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i5 = 0;
                } else {
                    Resources resources = context.getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i5 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = f4Var.f2740g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = f4Var.f2739f;
                view.getLocationOnScreen(iArr2);
                int i7 = iArr2[i5] - iArr[i5];
                iArr2[i5] = i7;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i7 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, i5);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i8 = iArr2[1];
                int i9 = ((i4 + i8) - dimensionPixelOffset3) - measuredHeight;
                int i10 = i8 + height + dimensionPixelOffset3;
                if (z4) {
                    if (i9 >= 0) {
                        layoutParams.y = i9;
                    } else {
                        layoutParams.y = i10;
                    }
                } else if (measuredHeight + i10 <= rect.height()) {
                    layoutParams.y = i10;
                } else {
                    layoutParams.y = i9;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f2699i) {
                j5 = 2500;
            } else {
                if ((k0.f0.g(view) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j4 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j4 = 15000;
                }
                j5 = j4 - longPressTimeout;
            }
            d4 d4Var = this.f2695e;
            view.removeCallbacks(d4Var);
            view.postDelayed(d4Var, j5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f2698h != null && this.f2699i) {
            return false;
        }
        View view2 = this.f2691a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f2700j = true;
                a();
            }
        } else if (view2.isEnabled() && this.f2698h == null) {
            int x3 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            if (this.f2700j) {
                this.f2696f = x3;
                this.f2697g = y3;
                this.f2700j = false;
                b(this);
            } else {
                int iAbs = Math.abs(x3 - this.f2696f);
                int i4 = this.f2693c;
                if (iAbs > i4 || Math.abs(y3 - this.f2697g) > i4) {
                    this.f2696f = x3;
                    this.f2697g = y3;
                    this.f2700j = false;
                    b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f2696f = view.getWidth() / 2;
        this.f2697g = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
