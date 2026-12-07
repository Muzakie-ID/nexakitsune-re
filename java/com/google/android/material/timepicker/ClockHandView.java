package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k0.f0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueAnimator f1048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f1053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f1054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f1058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1060m;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f1048a = new ValueAnimator();
        this.f1050c = new ArrayList();
        Paint paint = new Paint();
        this.f1053f = paint;
        this.f1054g = new RectF();
        this.f1060m = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m1.a.f3510e, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        g2.j.A0(context, R.attr.motionDurationLong2, 200);
        g2.j.B0(context, R.attr.motionEasingEmphasizedInterpolator, n1.a.f3544b);
        this.f1059l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f1051d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f1055h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f1052e = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = w0.f3122a;
        f0.s(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i4) {
        return i4 == 2 ? Math.round(this.f1059l * 0.66f) : this.f1059l;
    }

    public final void b(float f4) {
        ValueAnimator valueAnimator = this.f1048a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c(f4);
    }

    public final void c(float f4) {
        float f5 = f4 % 360.0f;
        this.f1056i = f5;
        this.f1058k = Math.toRadians(f5 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.f1060m);
        float fCos = (((float) Math.cos(this.f1058k)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.f1058k))) + height;
        float f6 = this.f1051d;
        this.f1054g.set(fCos - f6, fSin - f6, fCos + f6, fSin + f6);
        Iterator it = this.f1050c.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.I - f5) > 0.001f) {
                clockFaceView.I = f5;
                clockFaceView.o();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.f1060m);
        float f4 = width;
        float f5 = iA;
        float fCos = (((float) Math.cos(this.f1058k)) * f5) + f4;
        float f6 = height;
        float fSin = (f5 * ((float) Math.sin(this.f1058k))) + f6;
        Paint paint = this.f1053f;
        paint.setStrokeWidth(0.0f);
        int i4 = this.f1051d;
        canvas.drawCircle(fCos, fSin, i4, paint);
        double dSin = Math.sin(this.f1058k);
        double d4 = iA - i4;
        paint.setStrokeWidth(this.f1055h);
        canvas.drawLine(f4, f6, width + ((int) (Math.cos(this.f1058k) * d4)), height + ((int) (d4 * dSin)), paint);
        canvas.drawCircle(f4, f6, this.f1052e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        if (this.f1048a.isRunning()) {
            return;
        }
        b(this.f1056i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        int actionMasked = motionEvent.getActionMasked();
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        boolean z5 = false;
        if (actionMasked == 0) {
            this.f1057j = false;
            z3 = true;
            z4 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z4 = this.f1057j;
            if (this.f1049b) {
                this.f1060m = ((float) Math.hypot((double) (x3 - ((float) (getWidth() / 2))), (double) (y3 - ((float) (getHeight() / 2))))) <= ((float) a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
            }
            z3 = false;
        } else {
            z4 = false;
            z3 = false;
        }
        boolean z6 = this.f1057j;
        int degrees = (int) Math.toDegrees(Math.atan2(y3 - (getHeight() / 2), x3 - (getWidth() / 2)));
        int i4 = degrees + 90;
        if (i4 < 0) {
            i4 = degrees + 450;
        }
        float f4 = i4;
        boolean z7 = this.f1056i != f4;
        if (z3 && z7) {
            z5 = true;
        } else if (z7 || z4) {
            b(f4);
            z5 = true;
        }
        this.f1057j = z6 | z5;
        return true;
    }
}
