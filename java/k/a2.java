package k;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class a2 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y1 f2627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o0.g f2631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a.k f2632l;

    public a2(Context context, boolean z3) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f2621a = new Rect();
        this.f2622b = 0;
        this.f2623c = 0;
        this.f2624d = 0;
        this.f2625e = 0;
        this.f2629i = z3;
        setCacheColorHint(0);
    }

    public final int a(int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i6 = 0;
        View view = null;
        for (int i7 = 0; i7 < count; i7++) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i8 = layoutParams.height;
            view.measure(i4, i8 > 0 ? View.MeasureSpec.makeMeasureSpec(i8, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i7 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i5) {
                return i5;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0164  */
    /* JADX WARN: Code duplicated, block: B:88:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x017d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0181  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i4) {
        boolean z3;
        boolean zA;
        View childAt;
        View childAt2;
        o0.g gVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z4 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z3 = true;
            } else if (actionMasked != 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 || z4) {
                this.f2630j = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f2626f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z3) {
                if (this.f2631k == null) {
                    this.f2631k = new o0.g(this);
                }
                o0.g gVar2 = this.f2631k;
                boolean z5 = gVar2.f3599p;
                gVar2.f3599p = true;
                gVar2.d(this, motionEvent);
            } else {
                gVar = this.f2631k;
                if (gVar != null) {
                    if (gVar.f3599p) {
                        gVar.e();
                    }
                    gVar.f3599p = false;
                }
            }
            return z3;
        }
        z3 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i4);
        if (iFindPointerIndex < 0) {
            z3 = false;
        } else {
            int x3 = (int) motionEvent.getX(iFindPointerIndex);
            int y3 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x3, y3);
            if (iPointToPosition == -1) {
                z4 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f4 = x3;
                float f5 = y3;
                this.f2630j = true;
                v1.a(this, f4, f5);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i5 = this.f2626f;
                if (i5 != -1 && (childAt = getChildAt(i5 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f2626f = iPointToPosition;
                v1.a(childAt3, f4 - childAt3.getLeft(), f5 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z6 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z6) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top2 = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f2621a;
                rect.set(left, top2, right, bottom);
                rect.left -= this.f2622b;
                rect.top -= this.f2623c;
                rect.right += this.f2624d;
                rect.bottom += this.f2625e;
                if (g0.b.a()) {
                    zA = x1.a(this);
                } else {
                    Field field = z1.f3003a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e4) {
                            e4.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z7 = !zA;
                    if (g0.b.a()) {
                        x1.b(this, z7);
                    } else {
                        Field field2 = z1.f3003a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z7));
                            } catch (IllegalAccessException e5) {
                                e5.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z6) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    e0.b.e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    e0.b.e(selector2, f4, f5);
                }
                y1 y1Var = this.f2627g;
                if (y1Var != null) {
                    y1Var.f2992b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z3 = true;
                z4 = false;
            }
        }
        if (z3) {
            this.f2630j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f2626f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f2630j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f2626f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z3) {
            if (this.f2631k == null) {
                this.f2631k = new o0.g(this);
            }
            o0.g gVar3 = this.f2631k;
            boolean z8 = gVar3.f3599p;
            gVar3.f3599p = true;
            gVar3.d(this, motionEvent);
        } else {
            gVar = this.f2631k;
            if (gVar != null) {
                if (gVar.f3599p) {
                    gVar.e();
                }
                gVar.f3599p = false;
            }
        }
        return z3;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f2621a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f2632l != null) {
            return;
        }
        super.drawableStateChanged();
        y1 y1Var = this.f2627g;
        if (y1Var != null) {
            y1Var.f2992b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f2630j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f2629i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f2629i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f2629i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f2629i && this.f2628h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f2632l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int i5 = 2;
        if (actionMasked == 10 && this.f2632l == null) {
            a.k kVar = new a.k(i5, this);
            this.f2632l = kVar;
            post(kVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i4 < 30 || !w1.f2970d) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            w1.f2967a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                            w1.f2968b.invoke(this, Integer.valueOf(iPointToPosition));
                            w1.f2969c.invoke(this, Integer.valueOf(iPointToPosition));
                        } catch (IllegalAccessException e4) {
                            e4.printStackTrace();
                        } catch (InvocationTargetException e5) {
                            e5.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f2630j && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f2626f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        a.k kVar = this.f2632l;
        if (kVar != null) {
            a2 a2Var = (a2) kVar.f32d;
            a2Var.f2632l = null;
            a2Var.removeCallbacks(kVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z3) {
        this.f2628h = z3;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        y1 y1Var;
        if (drawable != null) {
            y1Var = new y1(drawable);
            y1Var.f2992b = true;
        } else {
            y1Var = null;
        }
        this.f2627g = y1Var;
        super.setSelector(y1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f2622b = rect.left;
        this.f2623c = rect.top;
        this.f2624d = rect.right;
        this.f2625e = rect.bottom;
    }
}
