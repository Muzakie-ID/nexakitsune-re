package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import f.r0;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import k0.i0;
import k0.j2;
import k0.k2;
import k0.l0;
import k0.m2;
import k0.w0;
import top.niunaijun.blackbox.R;
import top.niunaijun.blackbox.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
public final class o<S> extends z0.l {
    public static final /* synthetic */ int H0 = 0;
    public CharSequence A0;
    public TextView B0;
    public CheckableImageButton C0;
    public g2.g D0;
    public boolean E0;
    public CharSequence F0;
    public CharSequence G0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final LinkedHashSet f894j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final LinkedHashSet f895k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f896l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public v f897m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public c f898n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public m f899o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f900p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public CharSequence f901q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f902r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f903s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f904t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public CharSequence f905u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f906v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public CharSequence f907w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f908x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public CharSequence f909y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f910z0;

    public o() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f894j0 = new LinkedHashSet();
        this.f895k0 = new LinkedHashSet();
    }

    public static int N(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarC = x.c();
        calendarC.set(5, 1);
        Calendar calendarB = x.b(calendarC);
        calendarB.get(2);
        calendarB.get(1);
        int maximum = calendarB.getMaximum(7);
        calendarB.getActualMaximum(5);
        calendarB.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean O(Context context, int i4) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e2.a.e0(context, m.class.getCanonicalName(), R.attr.materialCalendarStyle).data, new int[]{i4});
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z3;
    }

    @Override // z0.l
    public final Dialog K() {
        Context contextF = F();
        F();
        int i4 = this.f896l0;
        if (i4 == 0) {
            M();
            throw null;
        }
        Dialog dialog = new Dialog(contextF, i4);
        Context context = dialog.getContext();
        this.f902r0 = O(context, android.R.attr.windowFullscreen);
        this.D0 = new g2.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, m1.a.f3518m, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.D0.i(context);
        this.D0.k(ColorStateList.valueOf(color));
        g2.g gVar = this.D0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = w0.f3122a;
        gVar.j(l0.i(decorView));
        return dialog;
    }

    public final void M() {
        androidx.lifecycle.x.k(this.f5231f.getParcelable("DATE_SELECTOR_KEY"));
    }

    @Override // z0.l, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f894j0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // z0.l, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f895k0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.E;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // z0.l, z0.r
    public final void s(Bundle bundle) {
        super.s(bundle);
        if (bundle == null) {
            bundle = this.f5231f;
        }
        this.f896l0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        androidx.lifecycle.x.k(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f898n0 = (c) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        androidx.lifecycle.x.k(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f900p0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f901q0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f903s0 = bundle.getInt("INPUT_MODE_KEY");
        this.f904t0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f905u0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f906v0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f907w0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f908x0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f909y0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f910z0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.A0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f901q0;
        if (text == null) {
            text = F().getResources().getText(this.f900p0);
        }
        this.F0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), ShellUtils.COMMAND_LINE_END);
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.G0 = text;
    }

    @Override // z0.r
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(this.f902r0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f902r0) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(N(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(N(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = w0.f3122a;
        i0.f(textView, 1);
        this.C0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.B0 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.C0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.C0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, d3.g.j(context, R.drawable.material_ic_calendar_black_24dp));
        int i4 = 0;
        stateListDrawable.addState(new int[0], d3.g.j(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.C0.setChecked(this.f903s0 != 0);
        w0.l(this.C0, null);
        CheckableImageButton checkableImageButton2 = this.C0;
        this.C0.setContentDescription(this.f903s0 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.C0.setOnClickListener(new n(i4, this));
        M();
        throw null;
    }

    @Override // z0.l, z0.r
    public final void x(Bundle bundle) {
        super.x(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f896l0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        c cVar = this.f898n0;
        a aVar = new a();
        int i4 = a.f859b;
        int i5 = a.f859b;
        long j4 = cVar.f861c.f916h;
        long j5 = cVar.f862d.f916h;
        aVar.f860a = Long.valueOf(cVar.f864f.f916h);
        int i6 = cVar.f865g;
        m mVar = this.f899o0;
        q qVar = mVar == null ? null : mVar.W;
        if (qVar != null) {
            aVar.f860a = Long.valueOf(qVar.f916h);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", cVar.f863e);
        q qVarB = q.b(j4);
        q qVarB2 = q.b(j5);
        b bVar = (b) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l4 = aVar.f860a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new c(qVarB, qVarB2, bVar, l4 == null ? null : q.b(l4.longValue()), i6));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f900p0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f901q0);
        bundle.putInt("INPUT_MODE_KEY", this.f903s0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f904t0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f905u0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f906v0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f907w0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f908x0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f909y0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f910z0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.A0);
    }

    @Override // z0.l, z0.r
    public final void y() {
        g2.e k2Var;
        g2.e k2Var2;
        super.y();
        Dialog dialog = this.f5162e0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.f902r0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.D0);
            if (!this.E0) {
                View viewFindViewById = G().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListY = e2.a.y(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListY != null ? Integer.valueOf(colorStateListY.getDefaultColor()) : null;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = false;
                boolean z4 = numValueOf == null || numValueOf.intValue() == 0;
                int iW = e2.a.w(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z4) {
                    numValueOf = Integer.valueOf(iW);
                }
                Integer numValueOf2 = Integer.valueOf(iW);
                d3.g.u(window, false);
                window.getContext();
                int iD = i4 < 27 ? d0.a.d(e2.a.w(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(iD);
                boolean z5 = e2.a.E(0) || e2.a.E(numValueOf.intValue());
                r0 r0Var = new r0(window.getDecorView(), 14);
                if (i4 >= 30) {
                    m2 m2Var = new m2(window.getInsetsController(), r0Var);
                    m2Var.f3078e = window;
                    k2Var = m2Var;
                } else {
                    k2Var = i4 >= 26 ? new k2(window, r0Var) : new j2(window, r0Var);
                }
                k2Var.m(z5);
                boolean zE = e2.a.E(numValueOf2.intValue());
                if (e2.a.E(iD) || (iD == 0 && zE)) {
                    z3 = true;
                }
                r0 r0Var2 = new r0(window.getDecorView(), 14);
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 30) {
                    m2 m2Var2 = new m2(window.getInsetsController(), r0Var2);
                    m2Var2.f3078e = window;
                    k2Var2 = m2Var2;
                } else {
                    k2Var2 = i5 >= 26 ? new k2(window, r0Var2) : new j2(window, r0Var2);
                }
                k2Var2.l(z3);
                int paddingTop = viewFindViewById.getPaddingTop();
                int i6 = viewFindViewById.getLayoutParams().height;
                c.k kVar = new c.k();
                kVar.f700d = this;
                kVar.f697a = i6;
                kVar.f699c = viewFindViewById;
                kVar.f698b = paddingTop;
                WeakHashMap weakHashMap = w0.f3122a;
                l0.u(viewFindViewById, kVar);
                this.E0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.D0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.f5162e0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new v1.a(dialog2, rect));
        }
        F();
        int i7 = this.f896l0;
        if (i7 == 0) {
            M();
            throw null;
        }
        M();
        c cVar = this.f898n0;
        m mVar = new m();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i7);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", cVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", cVar.f864f);
        mVar.I(bundle);
        this.f899o0 = mVar;
        v vVar = mVar;
        if (this.f903s0 == 1) {
            M();
            c cVar2 = this.f898n0;
            p pVar = new p();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i7);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", cVar2);
            pVar.I(bundle2);
            vVar = pVar;
        }
        this.f897m0 = vVar;
        this.B0.setText((this.f903s0 == 1 && m().getConfiguration().orientation == 2) ? this.G0 : this.F0);
        M();
        i();
        throw null;
    }

    @Override // z0.l, z0.r
    public final void z() {
        this.f897m0.T.clear();
        super.z();
    }
}
