package k2;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import k.i1;
import k0.f0;
import k0.g0;
import k0.i0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class n extends LinearLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f3270w = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f3271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f3272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f3273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f3274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f3275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f3276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f3277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c.k f3278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f3280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f3281k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f3282l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3283m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView.ScaleType f3284n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f3285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f3286p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i1 f3287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public EditText f3289s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f3290t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public l0.d f3291u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l f3292v;

    public n(TextInputLayout textInputLayout, f.c cVar) {
        CharSequence charSequenceT;
        super(textInputLayout.getContext());
        this.f3279i = 0;
        this.f3280j = new LinkedHashSet();
        this.f3292v = new l(this);
        m mVar = new m(this);
        this.f3290t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f3271a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f3272b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f3273c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f3277g = checkableImageButtonA2;
        c.k kVar = new c.k();
        kVar.f699c = new SparseArray();
        kVar.f700d = this;
        kVar.f697a = cVar.r(28, 0);
        kVar.f698b = cVar.r(52, 0);
        this.f3278h = kVar;
        i1 i1Var = new i1(getContext(), null);
        this.f3287q = i1Var;
        if (cVar.u(38)) {
            this.f3274d = g2.j.K(getContext(), cVar, 38);
        }
        if (cVar.u(39)) {
            this.f3275e = e2.a.U(cVar.p(39, -1), null);
        }
        if (cVar.u(37)) {
            i(cVar.m(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = w0.f3122a;
        f0.s(checkableImageButtonA, 2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!cVar.u(53)) {
            if (cVar.u(32)) {
                this.f3281k = g2.j.K(getContext(), cVar, 32);
            }
            if (cVar.u(33)) {
                this.f3282l = e2.a.U(cVar.p(33, -1), null);
            }
        }
        if (cVar.u(30)) {
            g(cVar.p(30, 0));
            if (cVar.u(27) && checkableImageButtonA2.getContentDescription() != (charSequenceT = cVar.t(27))) {
                checkableImageButtonA2.setContentDescription(charSequenceT);
            }
            checkableImageButtonA2.setCheckable(cVar.i(26, true));
        } else if (cVar.u(53)) {
            if (cVar.u(54)) {
                this.f3281k = g2.j.K(getContext(), cVar, 54);
            }
            if (cVar.u(55)) {
                this.f3282l = e2.a.U(cVar.p(55, -1), null);
            }
            g(cVar.i(53, false) ? 1 : 0);
            CharSequence charSequenceT2 = cVar.t(51);
            if (checkableImageButtonA2.getContentDescription() != charSequenceT2) {
                checkableImageButtonA2.setContentDescription(charSequenceT2);
            }
        }
        int iL = cVar.l(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (iL < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (iL != this.f3283m) {
            this.f3283m = iL;
            checkableImageButtonA2.setMinimumWidth(iL);
            checkableImageButtonA2.setMinimumHeight(iL);
            checkableImageButtonA.setMinimumWidth(iL);
            checkableImageButtonA.setMinimumHeight(iL);
        }
        if (cVar.u(31)) {
            ImageView.ScaleType scaleTypeP = e2.a.p(cVar.p(31, -1));
            this.f3284n = scaleTypeP;
            checkableImageButtonA2.setScaleType(scaleTypeP);
            checkableImageButtonA.setScaleType(scaleTypeP);
        }
        i1Var.setVisibility(8);
        i1Var.setId(R.id.textinput_suffix_text);
        i1Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        i0.f(i1Var, 1);
        i1Var.setTextAppearance(cVar.r(72, 0));
        if (cVar.u(73)) {
            i1Var.setTextColor(cVar.j(73));
        }
        CharSequence charSequenceT3 = cVar.t(71);
        this.f3286p = TextUtils.isEmpty(charSequenceT3) ? null : charSequenceT3;
        i1Var.setText(charSequenceT3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(i1Var);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f998e0.add(mVar);
        if (textInputLayout.f995d != null) {
            mVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new j.f(2, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i4) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i4);
        if (g2.j.a0(getContext())) {
            k0.n.h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final o b() {
        int i4 = this.f3279i;
        c.k kVar = this.f3278h;
        SparseArray sparseArray = (SparseArray) kVar.f699c;
        o eVar = (o) sparseArray.get(i4);
        if (eVar == null) {
            if (i4 != -1) {
                int i5 = 1;
                if (i4 == 0) {
                    eVar = new e((n) kVar.f700d, i5);
                } else if (i4 == 1) {
                    eVar = new u((n) kVar.f700d, kVar.f698b);
                } else if (i4 == 2) {
                    eVar = new d((n) kVar.f700d);
                } else {
                    if (i4 != 3) {
                        throw new IllegalArgumentException(androidx.lifecycle.x.f("Invalid end icon mode: ", i4));
                    }
                    eVar = new k((n) kVar.f700d);
                }
            } else {
                eVar = new e((n) kVar.f700d, 0);
            }
            sparseArray.append(i4, eVar);
        }
        return eVar;
    }

    public final int c() {
        int iC;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f3277g;
            iC = k0.n.c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth();
        } else {
            iC = 0;
        }
        WeakHashMap weakHashMap = w0.f3122a;
        return g0.e(this.f3287q) + g0.e(this) + iC;
    }

    public final boolean d() {
        return this.f3272b.getVisibility() == 0 && this.f3277g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f3273c.getVisibility() == 0;
    }

    public final void f(boolean z3) {
        boolean z4;
        boolean zIsActivated;
        boolean zIsChecked;
        o oVarB = b();
        boolean zK = oVarB.k();
        CheckableImageButton checkableImageButton = this.f3277g;
        boolean z5 = true;
        if (!zK || (zIsChecked = checkableImageButton.isChecked()) == oVarB.l()) {
            z4 = false;
        } else {
            checkableImageButton.setChecked(!zIsChecked);
            z4 = true;
        }
        if (!(oVarB instanceof k) || (zIsActivated = checkableImageButton.isActivated()) == oVarB.j()) {
            z5 = z4;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z3 || z5) {
            e2.a.b0(this.f3271a, checkableImageButton, this.f3281k);
        }
    }

    public final void g(int i4) {
        if (this.f3279i == i4) {
            return;
        }
        o oVarB = b();
        l0.d dVar = this.f3291u;
        AccessibilityManager accessibilityManager = this.f3290t;
        if (dVar != null && accessibilityManager != null) {
            l0.c.b(accessibilityManager, dVar);
        }
        this.f3291u = null;
        oVarB.s();
        this.f3279i = i4;
        Iterator it = this.f3280j.iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            throw null;
        }
        h(i4 != 0);
        o oVarB2 = b();
        int iD = this.f3278h.f697a;
        if (iD == 0) {
            iD = oVarB2.d();
        }
        Drawable drawableJ = iD != 0 ? d3.g.j(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f3277g;
        checkableImageButton.setImageDrawable(drawableJ);
        TextInputLayout textInputLayout = this.f3271a;
        if (drawableJ != null) {
            e2.a.e(textInputLayout, checkableImageButton, this.f3281k, this.f3282l);
            e2.a.b0(textInputLayout, checkableImageButton, this.f3281k);
        }
        int iC = oVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(oVarB2.k());
        if (!oVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i4);
        }
        oVarB2.r();
        l0.d dVarH = oVarB2.h();
        this.f3291u = dVarH;
        if (dVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = w0.f3122a;
            if (i0.b(this)) {
                l0.c.a(accessibilityManager, this.f3291u);
            }
        }
        View.OnClickListener onClickListenerF = oVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f3285o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        e2.a.f0(checkableImageButton, onLongClickListener);
        EditText editText = this.f3289s;
        if (editText != null) {
            oVarB2.m(editText);
            j(oVarB2);
        }
        e2.a.e(textInputLayout, checkableImageButton, this.f3281k, this.f3282l);
        f(true);
    }

    public final void h(boolean z3) {
        if (d() != z3) {
            this.f3277g.setVisibility(z3 ? 0 : 8);
            k();
            m();
            this.f3271a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f3273c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        e2.a.e(this.f3271a, checkableImageButton, this.f3274d, this.f3275e);
    }

    public final void j(o oVar) {
        if (this.f3289s == null) {
            return;
        }
        if (oVar.e() != null) {
            this.f3289s.setOnFocusChangeListener(oVar.e());
        }
        if (oVar.g() != null) {
            this.f3277g.setOnFocusChangeListener(oVar.g());
        }
    }

    public final void k() {
        this.f3272b.setVisibility((this.f3277g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f3286p == null || this.f3288r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f3273c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f3271a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f1007j.f3319q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.f3279i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int iE;
        TextInputLayout textInputLayout = this.f3271a;
        if (textInputLayout.f995d == null) {
            return;
        }
        if (d() || e()) {
            iE = 0;
        } else {
            EditText editText = textInputLayout.f995d;
            WeakHashMap weakHashMap = w0.f3122a;
            iE = g0.e(editText);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f995d.getPaddingTop();
        int paddingBottom = textInputLayout.f995d.getPaddingBottom();
        WeakHashMap weakHashMap2 = w0.f3122a;
        g0.k(this.f3287q, dimensionPixelSize, paddingTop, iE, paddingBottom);
    }

    public final void n() {
        i1 i1Var = this.f3287q;
        int visibility = i1Var.getVisibility();
        int i4 = (this.f3286p == null || this.f3288r) ? 8 : 0;
        if (visibility != i4) {
            b().p(i4 == 0);
        }
        k();
        i1Var.setVisibility(i4);
        this.f3271a.q();
    }
}
