package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import e.a;
import j.b;
import j.c;
import j.d0;
import j.o;
import j.q;
import k.i1;
import k.n;
import k3.p;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends i1 implements d0, View.OnClickListener, n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j.n f190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f192m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f197r;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f193n = m();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1324c, 0, 0);
        this.f195p = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f197r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f196q = -1;
        setSaveEnabled(false);
    }

    @Override // k.n
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // k.n
    public final boolean b() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.f187h.getIcon() == null;
    }

    @Override // j.d0
    public final void c(q qVar) {
        this.f187h = qVar;
        setIcon(qVar.getIcon());
        setTitle(qVar.getTitleCondensed());
        setId(qVar.f2456a);
        setVisibility(qVar.isVisible() ? 0 : 8);
        setEnabled(qVar.isEnabled());
        if (qVar.hasSubMenu() && this.f191l == null) {
            this.f191l = new b(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // j.d0
    public q getItemData() {
        return this.f187h;
    }

    public final boolean m() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i4 = configuration.screenWidthDp;
        return i4 >= 480 || (i4 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void n() {
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f188i);
        if (this.f189j != null && ((this.f187h.f2480y & 4) != 4 || (!this.f193n && !this.f194o))) {
            z3 = false;
        }
        boolean z5 = z4 & z3;
        setText(z5 ? this.f188i : null);
        CharSequence charSequence = this.f187h.f2472q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z5 ? null : this.f187h.f2460e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f187h.f2473r;
        if (TextUtils.isEmpty(charSequence2)) {
            p.r(this, z5 ? null : this.f187h.f2460e);
        } else {
            p.r(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j.n nVar = this.f190k;
        if (nVar != null) {
            nVar.d(this.f187h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f193n = m();
        n();
    }

    @Override // k.i1, android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        boolean z3 = !TextUtils.isEmpty(getText());
        if (z3 && (i6 = this.f196q) >= 0) {
            super.setPadding(i6, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i4, i5);
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int measuredWidth = getMeasuredWidth();
        int i7 = this.f195p;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i7) : i7;
        if (mode != 1073741824 && i7 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i5);
        }
        if (z3 || this.f189j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f189j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (this.f187h.hasSubMenu() && (bVar = this.f191l) != null && bVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f194o != z3) {
            this.f194o = z3;
            q qVar = this.f187h;
            if (qVar != null) {
                o oVar = qVar.f2469n;
                oVar.f2439k = true;
                oVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f189j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i4 = this.f197r;
            if (intrinsicWidth > i4) {
                intrinsicHeight = (int) (intrinsicHeight * (i4 / intrinsicWidth));
                intrinsicWidth = i4;
            }
            if (intrinsicHeight > i4) {
                intrinsicWidth = (int) (intrinsicWidth * (i4 / intrinsicHeight));
            } else {
                i4 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i4);
        }
        setCompoundDrawables(drawable, null, null, null);
        n();
    }

    public void setItemInvoker(j.n nVar) {
        this.f190k = nVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i4, int i5, int i6, int i7) {
        this.f196q = i4;
        super.setPadding(i4, i5, i6, i7);
    }

    public void setPopupCallback(c cVar) {
        this.f192m = cVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f188i = charSequence;
        n();
    }
}
