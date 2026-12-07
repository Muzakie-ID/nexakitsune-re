package com.google.android.material.internal;

import a2.d;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import c0.j;
import e0.b;
import j.d0;
import j.q;
import java.util.WeakHashMap;
import k.e2;
import k0.f0;
import k0.w0;
import k3.p;
import o1.a;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends d implements d0 {
    public static final int[] G = {R.attr.state_checked};
    public FrameLayout A;
    public q B;
    public ColorStateList C;
    public boolean D;
    public Drawable E;
    public final a F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f954v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f955w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f956x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f957y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CheckedTextView f958z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f957y = true;
        a aVar = new a(4, this);
        this.F = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(top.niunaijun.blackbox.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(top.niunaijun.blackbox.R.id.design_menu_item_text);
        this.f958z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        w0.l(checkedTextView, aVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.A == null) {
                this.A = (FrameLayout) ((ViewStub) findViewById(top.niunaijun.blackbox.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.A.removeAllViews();
            this.A.addView(view);
        }
    }

    @Override // j.d0
    public final void c(q qVar) {
        StateListDrawable stateListDrawable;
        this.B = qVar;
        int i4 = qVar.f2456a;
        if (i4 > 0) {
            setId(i4);
        }
        setVisibility(qVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(top.niunaijun.blackbox.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = w0.f3122a;
            f0.q(this, stateListDrawable);
        }
        setCheckable(qVar.isCheckable());
        setChecked(qVar.isChecked());
        setEnabled(qVar.isEnabled());
        setTitle(qVar.f2460e);
        setIcon(qVar.getIcon());
        setActionView(qVar.getActionView());
        setContentDescription(qVar.f2472q);
        p.r(this, qVar.f2473r);
        q qVar2 = this.B;
        CharSequence charSequence = qVar2.f2460e;
        CheckedTextView checkedTextView = this.f958z;
        if (charSequence == null && qVar2.getIcon() == null && this.B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.A;
            if (frameLayout != null) {
                e2 e2Var = (e2) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) e2Var).width = -1;
                this.A.setLayoutParams(e2Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.A;
        if (frameLayout2 != null) {
            e2 e2Var2 = (e2) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) e2Var2).width = -2;
            this.A.setLayoutParams(e2Var2);
        }
    }

    @Override // j.d0
    public q getItemData() {
        return this.B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i4 + 1);
        q qVar = this.B;
        if (qVar != null && qVar.isCheckable() && this.B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z3) {
        refreshDrawableState();
        if (this.f956x != z3) {
            this.f956x = z3;
            this.F.h(this.f958z, FileUtils.FileMode.MODE_ISUID);
        }
    }

    public void setChecked(boolean z3) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f958z;
        checkedTextView.setChecked(z3);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z3 && this.f957y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i4) {
        setPadding(i4, getPaddingTop(), i4, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                b.h(drawable, this.C);
            }
            int i4 = this.f954v;
            drawable.setBounds(0, 0, i4, i4);
        } else if (this.f955w) {
            if (this.E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = c0.q.f741a;
                Drawable drawableA = j.a(resources, top.niunaijun.blackbox.R.drawable.navigation_empty_icon, theme);
                this.E = drawableA;
                if (drawableA != null) {
                    int i5 = this.f954v;
                    drawableA.setBounds(0, 0, i5, i5);
                }
            }
            drawable = this.E;
        }
        o0.p.e(this.f958z, drawable, null, null, null);
    }

    public void setIconPadding(int i4) {
        this.f958z.setCompoundDrawablePadding(i4);
    }

    public void setIconSize(int i4) {
        this.f954v = i4;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.C = colorStateList;
        this.D = colorStateList != null;
        q qVar = this.B;
        if (qVar != null) {
            setIcon(qVar.getIcon());
        }
    }

    public void setMaxLines(int i4) {
        this.f958z.setMaxLines(i4);
    }

    public void setNeedsEmptyIcon(boolean z3) {
        this.f955w = z3;
    }

    public void setTextAppearance(int i4) {
        this.f958z.setTextAppearance(i4);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f958z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f958z.setText(charSequence);
    }
}
