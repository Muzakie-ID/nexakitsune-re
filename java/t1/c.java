package t1;

import a2.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.lifecycle.x;
import c0.j;
import c0.q;
import d3.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k.t;
import k1.d;
import k1.e;
import org.xmlpull.v1.XmlPullParserException;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class c extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f4538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f4539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f4540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f4544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f4545l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f4546m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4547n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f4548o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f4549p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f4550q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4551r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f4552s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4553t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f4554u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f4555v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final e f4556w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f4557x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4536y = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4537z = {R.attr.state_error};
    public static final int[][] A = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    public c(Context context, AttributeSet attributeSet) throws Throwable {
        e eVar;
        int next;
        super(m2.a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f4538e = new LinkedHashSet();
        this.f4539f = new LinkedHashSet();
        Context context2 = getContext();
        if (Build.VERSION.SDK_INT >= 24) {
            eVar = new e(context2);
            Resources resources = context2.getResources();
            Resources.Theme theme = context2.getTheme();
            ThreadLocal threadLocal = q.f741a;
            Drawable drawableA = j.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
            eVar.f3166a = drawableA;
            drawableA.setCallback(eVar.f3164f);
            new d(eVar.f3166a.getConstantState());
        } else {
            int i4 = e.f3159g;
            try {
                XmlResourceParser xml = context2.getResources().getXml(R.drawable.mtrl_checkbox_button_checked_unchecked);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                Resources resources2 = context2.getResources();
                Resources.Theme theme2 = context2.getTheme();
                e eVar2 = new e(context2);
                eVar2.inflate(resources2, xml, attributeSetAsAttributeSet, theme2);
                eVar = eVar2;
            } catch (IOException e4) {
                Log.e("AnimatedVDCompat", "parser error", e4);
                eVar = null;
            } catch (XmlPullParserException e5) {
                Log.e("AnimatedVDCompat", "parser error", e5);
                eVar = null;
            }
        }
        this.f4556w = eVar;
        this.f4557x = new a(this);
        Context context3 = getContext();
        this.f4545l = o0.c.a(this);
        this.f4548o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = m1.a.f3520o;
        l.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        l.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        f.c cVar = new f.c(context3, context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox));
        this.f4546m = cVar.m(2);
        if (this.f4545l != null && e2.a.d0(context3, R.attr.isMaterial3Theme, false)) {
            int iR = cVar.r(0, 0);
            int iR2 = cVar.r(1, 0);
            if (iR == B && iR2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f4545l = g.j(context3, R.drawable.mtrl_checkbox_button);
                this.f4547n = true;
                if (this.f4546m == null) {
                    this.f4546m = g.j(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f4549p = g2.j.K(context3, cVar, 3);
        this.f4550q = e2.a.U(cVar.p(4, -1), PorterDuff.Mode.SRC_IN);
        this.f4541h = cVar.i(10, false);
        this.f4542i = cVar.i(6, true);
        this.f4543j = cVar.i(9, false);
        this.f4544k = cVar.t(8);
        if (cVar.u(7)) {
            setCheckedState(cVar.p(7, 0));
        }
        cVar.x();
        a();
    }

    private String getButtonStateDescription() {
        int i4 = this.f4551r;
        if (i4 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i4 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f4540g == null) {
            int iX = e2.a.x(this, R.attr.colorControlActivated);
            int iX2 = e2.a.x(this, R.attr.colorError);
            int iX3 = e2.a.x(this, R.attr.colorSurface);
            int iX4 = e2.a.x(this, R.attr.colorOnSurface);
            this.f4540g = new ColorStateList(A, new int[]{e2.a.I(1.0f, iX3, iX2), e2.a.I(1.0f, iX3, iX), e2.a.I(0.54f, iX3, iX4), e2.a.I(0.38f, iX3, iX4), e2.a.I(0.38f, iX3, iX4)});
        }
        return this.f4540g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f4548o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        k.d dVar;
        Drawable drawableMutate = this.f4545l;
        ColorStateList colorStateList3 = this.f4548o;
        PorterDuff.Mode modeB = o0.b.b(this);
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (modeB != null) {
                e0.b.i(drawableMutate, modeB);
            }
        }
        this.f4545l = drawableMutate;
        Drawable drawableMutate2 = this.f4546m;
        ColorStateList colorStateList4 = this.f4549p;
        PorterDuff.Mode mode = this.f4550q;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                e0.b.i(drawableMutate2, mode);
            }
        }
        this.f4546m = drawableMutate2;
        if (this.f4547n) {
            e eVar = this.f4556w;
            if (eVar != null) {
                Drawable drawable = eVar.f3166a;
                a aVar = this.f4557x;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (aVar.f4533a == null) {
                        aVar.f4533a = new k1.b(aVar);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(aVar.f4533a);
                }
                ArrayList arrayList = eVar.f3163e;
                k1.c cVar = eVar.f3160b;
                if (arrayList != null && aVar != null) {
                    arrayList.remove(aVar);
                    if (eVar.f3163e.size() == 0 && (dVar = eVar.f3162d) != null) {
                        cVar.f3154b.removeListener(dVar);
                        eVar.f3162d = null;
                    }
                }
                Drawable drawable2 = eVar.f3166a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (aVar.f4533a == null) {
                        aVar.f4533a = new k1.b(aVar);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(aVar.f4533a);
                } else if (aVar != null) {
                    if (eVar.f3163e == null) {
                        eVar.f3163e = new ArrayList();
                    }
                    if (!eVar.f3163e.contains(aVar)) {
                        eVar.f3163e.add(aVar);
                        if (eVar.f3162d == null) {
                            eVar.f3162d = new k.d(2, eVar);
                        }
                        cVar.f3154b.addListener(eVar.f3162d);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable3 = this.f4545l;
                if ((drawable3 instanceof AnimatedStateListDrawable) && eVar != null) {
                    ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, eVar, false);
                    ((AnimatedStateListDrawable) this.f4545l).addTransition(R.id.indeterminate, R.id.unchecked, eVar, false);
                }
            }
        }
        Drawable drawable4 = this.f4545l;
        if (drawable4 != null && (colorStateList2 = this.f4548o) != null) {
            e0.b.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.f4546m;
        if (drawable5 != null && (colorStateList = this.f4549p) != null) {
            e0.b.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.f4545l;
        Drawable drawable7 = this.f4546m;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f4 = intrinsicWidth / intrinsicHeight;
                if (f4 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f4);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f4 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f4545l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f4546m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f4549p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f4550q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f4548o;
    }

    public int getCheckedState() {
        return this.f4551r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f4544k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f4551r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4541h && this.f4548o == null && this.f4549p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i4 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4536y);
        }
        if (this.f4543j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4537z);
        }
        for (int i5 = 0; i5 < iArrOnCreateDrawableState.length; i5++) {
            int i6 = iArrOnCreateDrawableState[i5];
            if (i6 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i6 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i5] = 16842912;
            }
            this.f4552s = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f4552s = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f4542i || !TextUtils.isEmpty(getText()) || (drawableA = o0.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (e2.a.G(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            e0.b.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f4543j) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f4544k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        setCheckedState(bVar.f4535c);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f4535c = getCheckedState();
        return bVar;
    }

    @Override // k.t, android.widget.CompoundButton
    public void setButtonDrawable(int i4) {
        setButtonDrawable(g.j(getContext(), i4));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f4546m = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i4) {
        setButtonIconDrawable(g.j(getContext(), i4));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f4549p == colorStateList) {
            return;
        }
        this.f4549p = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f4550q == mode) {
            return;
        }
        this.f4550q = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f4548o == colorStateList) {
            return;
        }
        this.f4548o = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z3) {
        this.f4542i = z3;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        setCheckedState(z3 ? 1 : 0);
    }

    public void setCheckedState(int i4) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f4551r != i4) {
            this.f4551r = i4;
            super.setChecked(i4 == 1);
            refreshDrawableState();
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30 && this.f4554u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f4553t) {
                return;
            }
            this.f4553t = true;
            LinkedHashSet linkedHashSet = this.f4539f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    x.q(it.next());
                    throw null;
                }
            }
            if (this.f4551r != 2 && (onCheckedChangeListener = this.f4555v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i5 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f4553t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z3) {
        super.setEnabled(z3);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f4544k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i4) {
        setErrorAccessibilityLabel(i4 != 0 ? getResources().getText(i4) : null);
    }

    public void setErrorShown(boolean z3) {
        if (this.f4543j == z3) {
            return;
        }
        this.f4543j = z3;
        refreshDrawableState();
        Iterator it = this.f4538e.iterator();
        if (it.hasNext()) {
            x.q(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f4555v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f4554u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z3) {
        this.f4541h = z3;
        if (z3) {
            o0.b.c(this, getMaterialThemeColorsTintList());
        } else {
            o0.b.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // k.t, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f4545l = drawable;
        this.f4547n = false;
        a();
    }
}
