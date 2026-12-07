package k2;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class k extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f3256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f3257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.material.datepicker.n f3258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f3259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n0.d f3260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f3265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f3266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f3267r;

    public k(n nVar) {
        super(nVar);
        this.f3258i = new com.google.android.material.datepicker.n(2, this);
        int i4 = 1;
        this.f3259j = new b(this, i4);
        this.f3260k = new n0.d(i4, this);
        this.f3264o = Long.MAX_VALUE;
        this.f3255f = g2.j.A0(nVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f3254e = g2.j.A0(nVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f3256g = g2.j.B0(nVar.getContext(), R.attr.motionEasingLinearInterpolator, n1.a.f3543a);
    }

    @Override // k2.o
    public final void a() {
        if (this.f3265p.isTouchExplorationEnabled() && this.f3257h.getInputType() != 0 && !this.f3296d.hasFocus()) {
            this.f3257h.dismissDropDown();
        }
        this.f3257h.post(new a.d(11, this));
    }

    @Override // k2.o
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // k2.o
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // k2.o
    public final View.OnFocusChangeListener e() {
        return this.f3259j;
    }

    @Override // k2.o
    public final View.OnClickListener f() {
        return this.f3258i;
    }

    @Override // k2.o
    public final l0.d h() {
        return this.f3260k;
    }

    @Override // k2.o
    public final boolean i(int i4) {
        return i4 != 0;
    }

    @Override // k2.o
    public final boolean j() {
        return this.f3261l;
    }

    @Override // k2.o
    public final boolean l() {
        return this.f3263n;
    }

    @Override // k2.o
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f3257h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new i(0, this));
        this.f3257h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: k2.j
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                k kVar = this.f3253a;
                kVar.f3262m = true;
                kVar.f3264o = System.currentTimeMillis();
                kVar.t(false);
            }
        });
        this.f3257h.setThreshold(0);
        TextInputLayout textInputLayout = this.f3293a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f3265p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = w0.f3122a;
            f0.s(this.f3296d, 2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // k2.o
    public final void n(l0.q qVar) {
        if (this.f3257h.getInputType() == 0) {
            qVar.i(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26 ? qVar.f3470a.isShowingHintText() : qVar.e(4)) {
            qVar.j(null);
        }
    }

    @Override // k2.o
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (this.f3265p.isEnabled() && this.f3257h.getInputType() == 0) {
            boolean z3 = accessibilityEvent.getEventType() == 32768 && this.f3263n && !this.f3257h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z3) {
                u();
                this.f3262m = true;
                this.f3264o = System.currentTimeMillis();
            }
        }
    }

    @Override // k2.o
    public final void r() {
        int i4 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f3256g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f3255f);
        valueAnimatorOfFloat.addUpdateListener(new a(this, i4));
        this.f3267r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f3254e);
        valueAnimatorOfFloat2.addUpdateListener(new a(this, i4));
        this.f3266q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new k.d(10, this));
        this.f3265p = (AccessibilityManager) this.f3295c.getSystemService("accessibility");
    }

    @Override // k2.o
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.f3257h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f3257h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z3) {
        if (this.f3263n != z3) {
            this.f3263n = z3;
            this.f3267r.cancel();
            this.f3266q.start();
        }
    }

    public final void u() {
        if (this.f3257h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f3264o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f3262m = false;
        }
        if (this.f3262m) {
            this.f3262m = false;
            return;
        }
        t(!this.f3263n);
        if (!this.f3263n) {
            this.f3257h.dismissDropDown();
        } else {
            this.f3257h.requestFocus();
            this.f3257h.showDropDown();
        }
    }
}
