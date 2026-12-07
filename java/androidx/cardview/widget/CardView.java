package androidx.cardview.widget;

import a2.f;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import k.a0;
import n.a;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f352f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f353g = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f358e;

    public CardView(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, top.niunaijun.blackbox.R.attr.cardViewStyle);
        Rect rect = new Rect();
        this.f356c = rect;
        this.f357d = new Rect();
        a0 a0Var = new a0(this);
        this.f358e = a0Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f3536a, top.niunaijun.blackbox.R.attr.cardViewStyle, top.niunaijun.blackbox.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f352f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(top.niunaijun.blackbox.R.color.cardview_light_background) : getResources().getColor(top.niunaijun.blackbox.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f354a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f355b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        f fVar = f353g;
        o.a aVar = new o.a(dimension, colorStateListValueOf);
        a0Var.f2619b = aVar;
        ((CardView) a0Var.f2620c).setBackgroundDrawable(aVar);
        CardView cardView = (CardView) a0Var.f2620c;
        cardView.setClipToOutline(true);
        cardView.setElevation(dimension2);
        fVar.b(dimension3, a0Var);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((o.a) ((Drawable) this.f358e.f2619b)).f3569h;
    }

    public float getCardElevation() {
        return ((CardView) this.f358e.f2620c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f356c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f356c.left;
    }

    public int getContentPaddingRight() {
        return this.f356c.right;
    }

    public int getContentPaddingTop() {
        return this.f356c.top;
    }

    public float getMaxCardElevation() {
        return ((o.a) ((Drawable) this.f358e.f2619b)).f3566e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f355b;
    }

    public float getRadius() {
        return ((o.a) ((Drawable) this.f358e.f2619b)).f3562a;
    }

    public boolean getUseCompatPadding() {
        return this.f354a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        super.onMeasure(i4, i5);
    }

    public void setCardBackgroundColor(int i4) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i4);
        o.a aVar = (o.a) ((Drawable) this.f358e.f2619b);
        if (colorStateListValueOf == null) {
            aVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        aVar.f3569h = colorStateListValueOf;
        aVar.f3563b.setColor(colorStateListValueOf.getColorForState(aVar.getState(), aVar.f3569h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f4) {
        ((CardView) this.f358e.f2620c).setElevation(f4);
    }

    public void setMaxCardElevation(float f4) {
        f353g.b(f4, this.f358e);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i4) {
        super.setMinimumHeight(i4);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i4) {
        super.setMinimumWidth(i4);
    }

    @Override // android.view.View
    public final void setPadding(int i4, int i5, int i6, int i7) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i4, int i5, int i6, int i7) {
    }

    public void setPreventCornerOverlap(boolean z3) {
        if (z3 != this.f355b) {
            this.f355b = z3;
            f fVar = f353g;
            a0 a0Var = this.f358e;
            fVar.b(((o.a) ((Drawable) a0Var.f2619b)).f3566e, a0Var);
        }
    }

    public void setRadius(float f4) {
        o.a aVar = (o.a) ((Drawable) this.f358e.f2619b);
        if (f4 == aVar.f3562a) {
            return;
        }
        aVar.f3562a = f4;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z3) {
        if (this.f354a != z3) {
            this.f354a = z3;
            f fVar = f353g;
            a0 a0Var = this.f358e;
            fVar.b(((o.a) ((Drawable) a0Var.f2619b)).f3566e, a0Var);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        o.a aVar = (o.a) ((Drawable) this.f358e.f2619b);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f3569h = colorStateList;
        aVar.f3563b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f3569h.getDefaultColor()));
        aVar.invalidateSelf();
    }
}
