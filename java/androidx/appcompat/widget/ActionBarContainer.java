package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import k.a3;
import k0.f0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f225i;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.b bVar = new k.b(this);
        WeakHashMap weakHashMap = w0.f3122a;
        f0.q(this, bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f1322a);
        boolean z3 = false;
        this.f220d = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f221e = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f225i = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f223g = true;
            this.f222f = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f223g ? !(this.f220d != null || this.f221e != null) : this.f222f == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f220d;
        if (drawable != null && drawable.isStateful()) {
            this.f220d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f221e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f221e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f222f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f222f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f220d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f221e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f222f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f218b = findViewById(R.id.action_bar);
        this.f219c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f217a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        boolean z4;
        super.onLayout(z3, i4, i5, i6, i7);
        if (this.f223g) {
            Drawable drawable = this.f222f;
            if (drawable == null) {
                return;
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        } else {
            if (this.f220d != null) {
                if (this.f218b.getVisibility() == 0) {
                    this.f220d.setBounds(this.f218b.getLeft(), this.f218b.getTop(), this.f218b.getRight(), this.f218b.getBottom());
                } else {
                    View view = this.f219c;
                    if (view == null || view.getVisibility() != 0) {
                        this.f220d.setBounds(0, 0, 0, 0);
                    } else {
                        this.f220d.setBounds(this.f219c.getLeft(), this.f219c.getTop(), this.f219c.getRight(), this.f219c.getBottom());
                    }
                }
                z4 = true;
            } else {
                z4 = false;
            }
            this.f224h = false;
            if (!z4) {
                return;
            }
        }
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        if (this.f218b == null && View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE && (i6 = this.f225i) >= 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i6, View.MeasureSpec.getSize(i5)), Integer.MIN_VALUE);
        }
        super.onMeasure(i4, i5);
        if (this.f218b == null) {
            return;
        }
        View.MeasureSpec.getMode(i5);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f220d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f220d);
        }
        this.f220d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f218b;
            if (view != null) {
                this.f220d.setBounds(view.getLeft(), this.f218b.getTop(), this.f218b.getRight(), this.f218b.getBottom());
            }
        }
        boolean z3 = false;
        if (!this.f223g ? !(this.f220d != null || this.f221e != null) : this.f222f == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f222f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f222f);
        }
        this.f222f = drawable;
        boolean z3 = this.f223g;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.f222f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? !(this.f220d != null || this.f221e != null) : this.f222f == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f221e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f221e);
        }
        this.f221e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f224h && this.f221e != null) {
                throw null;
            }
        }
        boolean z3 = false;
        if (!this.f223g ? !(this.f220d != null || this.f221e != null) : this.f222f == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(a3 a3Var) {
    }

    public void setTransitioning(boolean z3) {
        this.f217a = z3;
        setDescendantFocusability(z3 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z3 = i4 == 0;
        Drawable drawable = this.f220d;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f221e;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f222f;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f220d;
        boolean z3 = this.f223g;
        return (drawable == drawable2 && !z3) || (drawable == this.f221e && this.f224h) || ((drawable == this.f222f && z3) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i4) {
        if (i4 != 0) {
            return super.startActionModeForChild(view, callback, i4);
        }
        return null;
    }
}
