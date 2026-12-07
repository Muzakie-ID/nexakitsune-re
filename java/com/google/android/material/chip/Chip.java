package com.google.android.material.chip;

import a2.l;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import d3.g;
import g2.j;
import g2.w;
import i0.n;
import i0.o;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import k.t;
import k0.f0;
import k0.g0;
import k0.l0;
import k0.w0;
import m2.a;
import n1.c;
import top.niunaijun.blackbox.utils.StoragePermissionHelper;
import u1.b;
import u1.d;
import u1.e;
import u1.f;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends t implements e, w, Checkable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Rect f837w = new Rect();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f838x = {R.attr.state_selected};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f839y = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f847l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f848m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f849n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f850o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f851p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f852q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d f853r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f854s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f855t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f856u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f857v;

    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(a.a(context, attributeSet, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, top.niunaijun.blackbox.R.attr.chipStyle);
        this.f855t = new Rect();
        this.f856u = new RectF();
        this.f857v = new b(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        f fVar = new f(context2, attributeSet);
        Context context3 = fVar.f4670e0;
        int[] iArr = m1.a.f3508c;
        TypedArray typedArrayE = l.e(context3, attributeSet, iArr, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        fVar.F0 = typedArrayE.hasValue(37);
        Context context4 = fVar.f4670e0;
        ColorStateList colorStateListJ = j.J(context4, typedArrayE, 24);
        if (fVar.f4689x != colorStateListJ) {
            fVar.f4689x = colorStateListJ;
            fVar.onStateChange(fVar.getState());
        }
        ColorStateList colorStateListJ2 = j.J(context4, typedArrayE, 11);
        if (fVar.f4691y != colorStateListJ2) {
            fVar.f4691y = colorStateListJ2;
            fVar.onStateChange(fVar.getState());
        }
        float dimension = typedArrayE.getDimension(19, 0.0f);
        if (fVar.f4693z != dimension) {
            fVar.f4693z = dimension;
            fVar.invalidateSelf();
            fVar.v();
        }
        if (typedArrayE.hasValue(12)) {
            fVar.B(typedArrayE.getDimension(12, 0.0f));
        }
        fVar.G(j.J(context4, typedArrayE, 22));
        fVar.H(typedArrayE.getDimension(23, 0.0f));
        fVar.Q(j.J(context4, typedArrayE, 36));
        String text = typedArrayE.getText(5);
        text = text == null ? "" : text;
        if (!TextUtils.equals(fVar.E, text)) {
            fVar.E = text;
            fVar.f4676k0.f174d = true;
            fVar.invalidateSelf();
            fVar.v();
        }
        d2.d dVar = (!typedArrayE.hasValue(0) || (resourceId = typedArrayE.getResourceId(0, 0)) == 0) ? null : new d2.d(context4, resourceId);
        dVar.f1299k = typedArrayE.getDimension(1, dVar.f1299k);
        fVar.R(dVar);
        int i4 = typedArrayE.getInt(3, 0);
        if (i4 == 1) {
            fVar.C0 = TextUtils.TruncateAt.START;
        } else if (i4 == 2) {
            fVar.C0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i4 == 3) {
            fVar.C0 = TextUtils.TruncateAt.END;
        }
        fVar.F(typedArrayE.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            fVar.F(typedArrayE.getBoolean(15, false));
        }
        fVar.C(j.N(context4, typedArrayE, 14));
        if (typedArrayE.hasValue(17)) {
            fVar.E(j.J(context4, typedArrayE, 17));
        }
        fVar.D(typedArrayE.getDimension(16, -1.0f));
        fVar.N(typedArrayE.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            fVar.N(typedArrayE.getBoolean(26, false));
        }
        fVar.I(j.N(context4, typedArrayE, 25));
        fVar.M(j.J(context4, typedArrayE, 30));
        fVar.K(typedArrayE.getDimension(28, 0.0f));
        fVar.x(typedArrayE.getBoolean(6, false));
        fVar.A(typedArrayE.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            fVar.A(typedArrayE.getBoolean(8, false));
        }
        fVar.y(j.N(context4, typedArrayE, 7));
        if (typedArrayE.hasValue(9)) {
            fVar.z(j.J(context4, typedArrayE, 9));
        }
        fVar.U = c.a(context4, typedArrayE, 39);
        fVar.V = c.a(context4, typedArrayE, 33);
        float dimension2 = typedArrayE.getDimension(21, 0.0f);
        if (fVar.W != dimension2) {
            fVar.W = dimension2;
            fVar.invalidateSelf();
            fVar.v();
        }
        fVar.P(typedArrayE.getDimension(35, 0.0f));
        fVar.O(typedArrayE.getDimension(34, 0.0f));
        float dimension3 = typedArrayE.getDimension(41, 0.0f);
        if (fVar.Z != dimension3) {
            fVar.Z = dimension3;
            fVar.invalidateSelf();
            fVar.v();
        }
        float dimension4 = typedArrayE.getDimension(40, 0.0f);
        if (fVar.f4666a0 != dimension4) {
            fVar.f4666a0 = dimension4;
            fVar.invalidateSelf();
            fVar.v();
        }
        fVar.L(typedArrayE.getDimension(29, 0.0f));
        fVar.J(typedArrayE.getDimension(27, 0.0f));
        float dimension5 = typedArrayE.getDimension(13, 0.0f);
        if (fVar.f4669d0 != dimension5) {
            fVar.f4669d0 = dimension5;
            fVar.invalidateSelf();
            fVar.v();
        }
        fVar.E0 = typedArrayE.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayE.recycle();
        l.a(context2, attributeSet, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action);
        l.b(context2, attributeSet, iArr, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action);
        this.f849n = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f851p = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(fVar);
        fVar.j(l0.i(this));
        l.a(context2, attributeSet, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action);
        l.b(context2, attributeSet, iArr, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, top.niunaijun.blackbox.R.attr.chipStyle, top.niunaijun.blackbox.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f853r = new d(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new u1.c(this));
        }
        setChecked(this.f845j);
        setText(fVar.E);
        setEllipsize(fVar.C0);
        h();
        if (!this.f840e.D0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f849n) {
            setMinHeight(this.f851p);
        }
        this.f850o = g0.d(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: u1.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f4661a.f844i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z3);
                }
            }
        });
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f856u;
        rectF.setEmpty();
        if (c() && this.f843h != null) {
            f fVar = this.f840e;
            Rect bounds = fVar.getBounds();
            rectF.setEmpty();
            if (fVar.U()) {
                float f4 = fVar.f4669d0 + fVar.f4668c0 + fVar.O + fVar.f4667b0 + fVar.f4666a0;
                if (e0.c.a(fVar) == 0) {
                    float f5 = bounds.right;
                    rectF.right = f5;
                    rectF.left = f5 - f4;
                } else {
                    float f6 = bounds.left;
                    rectF.left = f6;
                    rectF.right = f6 + f4;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i4 = (int) closeIconTouchBounds.left;
        int i5 = (int) closeIconTouchBounds.top;
        int i6 = (int) closeIconTouchBounds.right;
        int i7 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f855t;
        rect.set(i4, i5, i6, i7);
        return rect;
    }

    private d2.d getTextAppearance() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.f4676k0.f176f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z3) {
        if (this.f847l != z3) {
            this.f847l = z3;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z3) {
        if (this.f846k != z3) {
            this.f846k = z3;
            refreshDrawableState();
        }
    }

    public final void b(int i4) {
        this.f851p = i4;
        if (!this.f849n) {
            InsetDrawable insetDrawable = this.f841f;
            if (insetDrawable == null) {
                int[] iArr = e2.b.f1352a;
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f841f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = e2.b.f1352a;
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i4 - ((int) this.f840e.f4693z));
        int iMax2 = Math.max(0, i4 - this.f840e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f841f;
            if (insetDrawable2 == null) {
                int[] iArr3 = e2.b.f1352a;
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f841f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = e2.b.f1352a;
                    f();
                    return;
                }
                return;
            }
        }
        int i5 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i6 = iMax > 0 ? iMax / 2 : 0;
        if (this.f841f != null) {
            Rect rect = new Rect();
            this.f841f.getPadding(rect);
            if (rect.top == i6 && rect.bottom == i6 && rect.left == i5 && rect.right == i5) {
                int[] iArr5 = e2.b.f1352a;
                f();
                return;
            }
        }
        if (getMinHeight() != i4) {
            setMinHeight(i4);
        }
        if (getMinWidth() != i4) {
            setMinWidth(i4);
        }
        this.f841f = new InsetDrawable((Drawable) this.f840e, i5, i6, i5, i6);
        int[] iArr6 = e2.b.f1352a;
        f();
    }

    public final boolean c() {
        f fVar = this.f840e;
        if (fVar != null) {
            Object obj = fVar.L;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof e0.e) {
                ((e0.f) ((e0.e) obj)).getClass();
                obj = null;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        f fVar = this.f840e;
        return fVar != null && fVar.Q;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i4;
        if (!this.f854s) {
            return super.dispatchHoverEvent(motionEvent);
        }
        d dVar = this.f853r;
        AccessibilityManager accessibilityManager = dVar.f4362h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                Chip chip = dVar.f4665q;
                int i5 = (chip.c() && chip.getCloseIconTouchBounds().contains(x3, y3)) ? 1 : 0;
                int i6 = dVar.f4367m;
                if (i6 != i5) {
                    dVar.f4367m = i5;
                    dVar.q(i5, 128);
                    dVar.q(i6, 256);
                }
                if (i5 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i4 = dVar.f4367m) != Integer.MIN_VALUE) {
                if (i4 == Integer.MIN_VALUE) {
                    return true;
                }
                dVar.f4367m = Integer.MIN_VALUE;
                dVar.q(Integer.MIN_VALUE, 128);
                dVar.q(i4, 256);
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3 A[RETURN] */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM;
        int i4;
        Chip chip;
        View.OnClickListener onClickListener;
        if (!this.f854s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        d dVar = this.f853r;
        dVar.getClass();
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i5 = 0;
                int i6 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i6 = 33;
                                } else if (keyCode == 21) {
                                    i6 = 17;
                                } else if (keyCode != 22) {
                                    i6 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                zM = false;
                                while (i5 < repeatCount && dVar.m(i6, null)) {
                                    i5++;
                                    zM = true;
                                }
                                if (zM) {
                                    if (dVar.f4366l != Integer.MIN_VALUE) {
                                        return true;
                                    }
                                }
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i4 = dVar.f4366l;
                                if (i4 != Integer.MIN_VALUE) {
                                    chip = dVar.f4665q;
                                    if (i4 == 0) {
                                        chip.performClick();
                                    } else if (i4 == 1) {
                                        chip.playSoundEffect(0);
                                        onClickListener = chip.f843h;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                            i5 = 1;
                                        }
                                        if (chip.f854s) {
                                            chip.f853r.q(1, 1);
                                        }
                                    }
                                }
                                if (dVar.f4366l != Integer.MIN_VALUE) {
                                    return true;
                                }
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i4 = dVar.f4366l;
                    if (i4 != Integer.MIN_VALUE) {
                        chip = dVar.f4665q;
                        if (i4 == 0) {
                            chip.performClick();
                        } else if (i4 == 1) {
                            chip.playSoundEffect(0);
                            onClickListener = chip.f843h;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                                i5 = 1;
                            }
                            if (chip.f854s) {
                                chip.f853r.q(1, 1);
                            }
                        }
                    }
                    if (dVar.f4366l != Integer.MIN_VALUE) {
                        return true;
                    }
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    zM = dVar.m(2, null);
                } else if (keyEvent.hasModifiers(1)) {
                    zM = dVar.m(1, null);
                }
                if (zM) {
                    if (dVar.f4366l != Integer.MIN_VALUE) {
                        return true;
                    }
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // k.t, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        f fVar = this.f840e;
        if (fVar == null || !f.u(fVar.L)) {
            return;
        }
        f fVar2 = this.f840e;
        ?? IsEnabled = isEnabled();
        int i4 = IsEnabled;
        if (this.f848m) {
            i4 = IsEnabled + 1;
        }
        int i5 = i4;
        if (this.f847l) {
            i5 = i4 + 1;
        }
        int i6 = i5;
        if (this.f846k) {
            i6 = i5 + 1;
        }
        int i7 = i6;
        if (isChecked()) {
            i7 = i6 + 1;
        }
        int[] iArr = new int[i7];
        int i8 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i8 = 1;
        }
        if (this.f848m) {
            iArr[i8] = 16842908;
            i8++;
        }
        if (this.f847l) {
            iArr[i8] = 16843623;
            i8++;
        }
        if (this.f846k) {
            iArr[i8] = 16842919;
            i8++;
        }
        if (isChecked()) {
            iArr[i8] = 16842913;
        }
        if (Arrays.equals(fVar2.f4692y0, iArr)) {
            return;
        }
        fVar2.f4692y0 = iArr;
        if (fVar2.U() && fVar2.w(fVar2.getState(), iArr)) {
            invalidate();
        }
    }

    public final void e() {
        f fVar;
        if (!c() || (fVar = this.f840e) == null || !fVar.K || this.f843h == null) {
            w0.l(this, null);
            this.f854s = false;
        } else {
            w0.l(this, this.f853r);
            this.f854s = true;
        }
    }

    public final void f() {
        this.f842g = new RippleDrawable(e2.b.a(this.f840e.D), getBackgroundDrawable(), null);
        f fVar = this.f840e;
        if (fVar.f4694z0) {
            fVar.f4694z0 = false;
            fVar.A0 = null;
            fVar.onStateChange(fVar.getState());
        }
        RippleDrawable rippleDrawable = this.f842g;
        WeakHashMap weakHashMap = w0.f3122a;
        f0.q(this, rippleDrawable);
        g();
    }

    public final void g() {
        f fVar;
        if (TextUtils.isEmpty(getText()) || (fVar = this.f840e) == null) {
            return;
        }
        int iR = (int) (fVar.r() + fVar.f4669d0 + fVar.f4666a0);
        f fVar2 = this.f840e;
        int iQ = (int) (fVar2.q() + fVar2.W + fVar2.Z);
        if (this.f841f != null) {
            Rect rect = new Rect();
            this.f841f.getPadding(rect);
            iQ += rect.left;
            iR += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = w0.f3122a;
        g0.k(this, iQ, paddingTop, iR, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f852q)) {
            return this.f852q;
        }
        if (!d()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f841f;
        return insetDrawable == null ? this.f840e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.S;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.T;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.f4691y;
        }
        return null;
    }

    public float getChipCornerRadius() {
        f fVar = this.f840e;
        if (fVar != null) {
            return Math.max(0.0f, fVar.s());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f840e;
    }

    public float getChipEndPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.f4669d0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        f fVar = this.f840e;
        if (fVar == null || (drawable = fVar.G) == 0) {
            return null;
        }
        if (!(drawable instanceof e0.e)) {
            return drawable;
        }
        ((e0.f) ((e0.e) drawable)).getClass();
        return null;
    }

    public float getChipIconSize() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.I;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.H;
        }
        return null;
    }

    public float getChipMinHeight() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.f4693z;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.W;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.B;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.C;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        f fVar = this.f840e;
        if (fVar == null || (drawable = fVar.L) == 0) {
            return null;
        }
        if (!(drawable instanceof e0.e)) {
            return drawable;
        }
        ((e0.f) ((e0.e) drawable)).getClass();
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.P;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.f4668c0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.O;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.f4667b0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.N;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.C0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f854s) {
            d dVar = this.f853r;
            if (dVar.f4366l == 1 || dVar.f4365k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public c getHideMotionSpec() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.V;
        }
        return null;
    }

    public float getIconEndPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.Y;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.X;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.D;
        }
        return null;
    }

    public g2.l getShapeAppearanceModel() {
        return this.f840e.f2039a.f2017a;
    }

    public c getShowMotionSpec() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.U;
        }
        return null;
    }

    public float getTextEndPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.f4666a0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        f fVar = this.f840e;
        if (fVar != null) {
            return fVar.Z;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        f fVar = this.f840e;
        if (fVar != null) {
            paint.drawableState = fVar.getState();
        }
        d2.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f857v);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e2.a.i0(this, this.f840e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i4 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f838x);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f839y);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z3, int i4, Rect rect) {
        super.onFocusChanged(z3, i4, rect);
        if (this.f854s) {
            d dVar = this.f853r;
            int i5 = dVar.f4366l;
            if (i5 != Integer.MIN_VALUE) {
                dVar.j(i5);
            }
            if (z3) {
                dVar.m(i4, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(d());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i4) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), StoragePermissionHelper.REQUEST_CODE_MANAGE_STORAGE) : super.onResolvePointerIcon(motionEvent, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        if (this.f850o != i4) {
            this.f850o = i4;
            g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f846k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                }
                if (!super.onTouchEvent(motionEvent)) {
                    return false;
                }
            } else {
                if (this.f846k) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f843h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f854s) {
                        this.f853r.q(1, 1);
                    }
                    z3 = true;
                }
                setCloseIconPressed(false);
                if (!z3) {
                    if (!super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
            z3 = false;
            setCloseIconPressed(false);
            if (!z3) {
                if (!super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        } else if (zContains) {
            setCloseIconPressed(true);
        } else if (!super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f852q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f842g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i4) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // k.t, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f842g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // k.t, android.view.View
    public void setBackgroundResource(int i4) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z3) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.x(z3);
        }
    }

    public void setCheckableResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.x(fVar.f4670e0.getResources().getBoolean(i4));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        f fVar = this.f840e;
        if (fVar == null) {
            this.f845j = z3;
        } else if (fVar.Q) {
            super.setChecked(z3);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.y(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z3) {
        setCheckedIconVisible(z3);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i4) {
        setCheckedIconVisible(i4);
    }

    public void setCheckedIconResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.y(g.j(fVar.f4670e0, i4));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.z(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.z(b0.e.b(fVar.f4670e0, i4));
        }
    }

    public void setCheckedIconVisible(boolean z3) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.A(z3);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        f fVar = this.f840e;
        if (fVar == null || fVar.f4691y == colorStateList) {
            return;
        }
        fVar.f4691y = colorStateList;
        fVar.onStateChange(fVar.getState());
    }

    public void setChipBackgroundColorResource(int i4) {
        ColorStateList colorStateListB;
        f fVar = this.f840e;
        if (fVar == null || fVar.f4691y == (colorStateListB = b0.e.b(fVar.f4670e0, i4))) {
            return;
        }
        fVar.f4691y = colorStateListB;
        fVar.onStateChange(fVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.B(f4);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.B(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    public void setChipDrawable(f fVar) {
        f fVar2 = this.f840e;
        if (fVar2 != fVar) {
            if (fVar2 != null) {
                fVar2.B0 = new WeakReference(null);
            }
            this.f840e = fVar;
            fVar.D0 = false;
            fVar.B0 = new WeakReference(this);
            b(this.f851p);
        }
    }

    public void setChipEndPadding(float f4) {
        f fVar = this.f840e;
        if (fVar == null || fVar.f4669d0 == f4) {
            return;
        }
        fVar.f4669d0 = f4;
        fVar.invalidateSelf();
        fVar.v();
    }

    public void setChipEndPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            float dimension = fVar.f4670e0.getResources().getDimension(i4);
            if (fVar.f4669d0 != dimension) {
                fVar.f4669d0 = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.C(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z3) {
        setChipIconVisible(z3);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i4) {
        setChipIconVisible(i4);
    }

    public void setChipIconResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.C(g.j(fVar.f4670e0, i4));
        }
    }

    public void setChipIconSize(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.D(f4);
        }
    }

    public void setChipIconSizeResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.D(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.E(colorStateList);
        }
    }

    public void setChipIconTintResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.E(b0.e.b(fVar.f4670e0, i4));
        }
    }

    public void setChipIconVisible(boolean z3) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.F(z3);
        }
    }

    public void setChipMinHeight(float f4) {
        f fVar = this.f840e;
        if (fVar == null || fVar.f4693z == f4) {
            return;
        }
        fVar.f4693z = f4;
        fVar.invalidateSelf();
        fVar.v();
    }

    public void setChipMinHeightResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            float dimension = fVar.f4670e0.getResources().getDimension(i4);
            if (fVar.f4693z != dimension) {
                fVar.f4693z = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setChipStartPadding(float f4) {
        f fVar = this.f840e;
        if (fVar == null || fVar.W == f4) {
            return;
        }
        fVar.W = f4;
        fVar.invalidateSelf();
        fVar.v();
    }

    public void setChipStartPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            float dimension = fVar.f4670e0.getResources().getDimension(i4);
            if (fVar.W != dimension) {
                fVar.W = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.G(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.G(b0.e.b(fVar.f4670e0, i4));
        }
    }

    public void setChipStrokeWidth(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.H(f4);
        }
    }

    public void setChipStrokeWidthResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.H(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i4) {
        setText(getResources().getString(i4));
    }

    public void setCloseIcon(Drawable drawable) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.I(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        f fVar = this.f840e;
        if (fVar == null || fVar.P == charSequence) {
            return;
        }
        String str = i0.c.f2258d;
        Locale locale = Locale.getDefault();
        int i4 = o.f2277a;
        i0.c cVar = n.a(locale) == 1 ? i0.c.f2261g : i0.c.f2260f;
        fVar.P = cVar.c(charSequence, cVar.f2264c);
        fVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z3) {
        setCloseIconVisible(z3);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i4) {
        setCloseIconVisible(i4);
    }

    public void setCloseIconEndPadding(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.J(f4);
        }
    }

    public void setCloseIconEndPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.J(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    public void setCloseIconResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.I(g.j(fVar.f4670e0, i4));
        }
        e();
    }

    public void setCloseIconSize(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.K(f4);
        }
    }

    public void setCloseIconSizeResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.K(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    public void setCloseIconStartPadding(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.L(f4);
        }
    }

    public void setCloseIconStartPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.L(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.M(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.M(b0.e.b(fVar.f4670e0, i4));
        }
    }

    public void setCloseIconVisible(int i4) {
        setCloseIconVisible(getResources().getBoolean(i4));
    }

    @Override // k.t, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // k.t, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        if (i4 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i4, i5, i6, i7);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i4, int i5, int i6, int i7) {
        if (i4 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i4, i5, i6, i7);
    }

    @Override // android.view.View
    public void setElevation(float f4) {
        super.setElevation(f4);
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.j(f4);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f840e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.C0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z3) {
        this.f849n = z3;
        b(this.f851p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i4) {
        if (i4 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i4);
        }
    }

    public void setHideMotionSpec(c cVar) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.V = cVar;
        }
    }

    public void setHideMotionSpecResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.V = c.b(fVar.f4670e0, i4);
        }
    }

    public void setIconEndPadding(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.O(f4);
        }
    }

    public void setIconEndPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.O(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    public void setIconStartPadding(float f4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.P(f4);
        }
    }

    public void setIconStartPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.P(fVar.f4670e0.getResources().getDimension(i4));
        }
    }

    public void setInternalOnCheckedChangeListener(a2.e eVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i4) {
        if (this.f840e == null) {
            return;
        }
        super.setLayoutDirection(i4);
    }

    @Override // android.widget.TextView
    public void setLines(int i4) {
        if (i4 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i4);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i4) {
        if (i4 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i4);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i4) {
        super.setMaxWidth(i4);
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.E0 = i4;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i4) {
        if (i4 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i4);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f844i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f843h = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.Q(colorStateList);
        }
        if (this.f840e.f4694z0) {
            return;
        }
        f();
    }

    public void setRippleColorResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.Q(b0.e.b(fVar.f4670e0, i4));
            if (this.f840e.f4694z0) {
                return;
            }
            f();
        }
    }

    @Override // g2.w
    public void setShapeAppearanceModel(g2.l lVar) {
        this.f840e.setShapeAppearanceModel(lVar);
    }

    public void setShowMotionSpec(c cVar) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.U = cVar;
        }
    }

    public void setShowMotionSpecResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.U = c.b(fVar.f4670e0, i4);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z3) {
        if (!z3) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z3);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        f fVar = this.f840e;
        if (fVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(fVar.D0 ? null : charSequence, bufferType);
        f fVar2 = this.f840e;
        if (fVar2 == null || TextUtils.equals(fVar2.E, charSequence)) {
            return;
        }
        fVar2.E = charSequence;
        fVar2.f4676k0.f174d = true;
        fVar2.invalidateSelf();
        fVar2.v();
    }

    public void setTextAppearance(d2.d dVar) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.R(dVar);
        }
        h();
    }

    public void setTextAppearanceResource(int i4) {
        setTextAppearance(getContext(), i4);
    }

    public void setTextEndPadding(float f4) {
        f fVar = this.f840e;
        if (fVar == null || fVar.f4666a0 == f4) {
            return;
        }
        fVar.f4666a0 = f4;
        fVar.invalidateSelf();
        fVar.v();
    }

    public void setTextEndPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            float dimension = fVar.f4670e0.getResources().getDimension(i4);
            if (fVar.f4666a0 != dimension) {
                fVar.f4666a0 = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i4, float f4) {
        super.setTextSize(i4, f4);
        f fVar = this.f840e;
        if (fVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i4, f4, getResources().getDisplayMetrics());
            a2.j jVar = fVar.f4676k0;
            d2.d dVar = jVar.f176f;
            if (dVar != null) {
                dVar.f1299k = fApplyDimension;
                jVar.f171a.setTextSize(fApplyDimension);
                fVar.v();
                fVar.invalidateSelf();
            }
        }
        h();
    }

    public void setTextStartPadding(float f4) {
        f fVar = this.f840e;
        if (fVar == null || fVar.Z == f4) {
            return;
        }
        fVar.Z = f4;
        fVar.invalidateSelf();
        fVar.v();
    }

    public void setTextStartPaddingResource(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            float dimension = fVar.f4670e0.getResources().getDimension(i4);
            if (fVar.Z != dimension) {
                fVar.Z = dimension;
                fVar.invalidateSelf();
                fVar.v();
            }
        }
    }

    public void setCheckedIconVisible(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.A(fVar.f4670e0.getResources().getBoolean(i4));
        }
    }

    public void setChipIconVisible(int i4) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.F(fVar.f4670e0.getResources().getBoolean(i4));
        }
    }

    public void setCloseIconVisible(boolean z3) {
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.N(z3);
        }
        e();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.R(new d2.d(fVar.f4670e0, i4));
        }
        h();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i4) {
        super.setTextAppearance(i4);
        f fVar = this.f840e;
        if (fVar != null) {
            fVar.R(new d2.d(fVar.f4670e0, i4));
        }
        h();
    }
}
