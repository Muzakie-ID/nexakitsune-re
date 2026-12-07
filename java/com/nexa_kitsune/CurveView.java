package com.nexa_kitsune;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.x;
import c3.l;
import c3.q;
import g2.j;
import j3.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import o2.c0;
import s2.a;

/* JADX INFO: loaded from: classes.dex */
public final class CurveView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f1097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f1103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f1105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f1106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f1107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f1108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f1109m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f1110n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f1111o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f1112p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Path f1113q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CurveView(Context context) {
        this(context, null);
        j.q(context, "context");
    }

    public static float b(float f4, float f5, float f6) {
        return ((f5 - (2 * f6)) * f4) + f6;
    }

    private final float getPadX() {
        return a(23.0f);
    }

    private final float getPadY() {
        return a(this.f1101e ? 150.0f : 100.0f);
    }

    public final float a(float f4) {
        return f4 * getResources().getDisplayMetrics().density;
    }

    public final void c() {
        CurveNative curveNative = CurveNative.f1096a;
        int i4 = this.f1098b;
        int i5 = this.f1099c;
        ArrayList arrayList = this.f1102f;
        j.q(arrayList, "points");
        float[] fArrSampleNative = curveNative.sampleNative(i4, CurveNative.a(arrayList), i5, 0.5f);
        j.q(fArrSampleNative, "raw");
        int length = fArrSampleNative.length / 6;
        ArrayList arrayList2 = new ArrayList(length);
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = i6 * 6;
            arrayList2.add(new c0(fArrSampleNative[i7], fArrSampleNative[i7 + 1], fArrSampleNative[i7 + 2], fArrSampleNative[i7 + 3], fArrSampleNative[i7 + 4], fArrSampleNative[i7 + 5]));
        }
        this.f1103g = arrayList2;
    }

    public final String getBezierString() {
        ArrayList arrayList = this.f1102f;
        if (arrayList.size() < 4) {
            return "";
        }
        Locale locale = Locale.US;
        String str = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{((a) arrayList.get(1)).f4404c}, 1));
        j.p(str, "format(...)");
        String str2 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(1.0f - ((Number) ((a) arrayList.get(1)).f4405d).floatValue())}, 1));
        j.p(str2, "format(...)");
        String str3 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{((a) arrayList.get(2)).f4404c}, 1));
        j.p(str3, "format(...)");
        String str4 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(1.0f - ((Number) ((a) arrayList.get(2)).f4405d).floatValue())}, 1));
        j.p(str4, "format(...)");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(",");
        sb.append(str2);
        sb.append(",");
        sb.append(str3);
        return x.h(sb, ",", str4);
    }

    public final int getKind() {
        return this.f1098b;
    }

    public final l getOnCurveChanged() {
        return this.f1097a;
    }

    public final q getOnStats() {
        return null;
    }

    public final int getSampleCount() {
        return this.f1099c;
    }

    public final float getTraveler() {
        return this.f1100d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        c0 c0Var;
        j.q(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float padX = getPadX();
        float padY = getPadY();
        float f4 = 2;
        float f5 = width - (padX * f4);
        float f6 = height - (f4 * padY);
        for (int i4 = 0; i4 < 9; i4++) {
            float f7 = i4;
            float f8 = ((f5 * f7) / 8.0f) + padX;
            float f9 = ((f7 * f6) / 8.0f) + padY;
            Paint paint = this.f1107k;
            canvas.drawLine(f8, padY, f8, height - padY, paint);
            canvas.drawLine(padX, f9, width - padX, f9, paint);
        }
        int i5 = this.f1098b;
        Path path = this.f1113q;
        ArrayList arrayList = this.f1102f;
        if (i5 <= 2) {
            path.reset();
            int i6 = 0;
            for (Object obj : arrayList) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    e2.a.l0();
                    throw null;
                }
                a aVar = (a) obj;
                float fFloatValue = (((Number) aVar.f4404c).floatValue() * f5) + padX;
                float fB = b(((Number) aVar.f4405d).floatValue(), height, padY);
                if (i6 == 0) {
                    path.moveTo(fFloatValue, fB);
                } else {
                    path.lineTo(fFloatValue, fB);
                }
                i6 = i7;
            }
            canvas.drawPath(path, this.f1106j);
        }
        path.reset();
        int i8 = 0;
        for (Object obj2 : this.f1103g) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                e2.a.l0();
                throw null;
            }
            c0 c0Var2 = (c0) obj2;
            float f10 = (c0Var2.f3658a * f5) + padX;
            float fB2 = b(c0Var2.f3659b, height, padY);
            if (i8 == 0) {
                path.moveTo(f10, fB2);
            } else {
                path.lineTo(f10, fB2);
            }
            i8 = i9;
        }
        canvas.drawPath(path, this.f1105i);
        if (this.f1098b <= 2) {
            int i10 = 0;
            for (Object obj3 : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    e2.a.l0();
                    throw null;
                }
                a aVar2 = (a) obj3;
                float fFloatValue2 = (((Number) aVar2.f4404c).floatValue() * f5) + padX;
                float fB3 = b(((Number) aVar2.f4405d).floatValue(), height, padY);
                float fA = a(7.0f);
                if (i10 == 0 || i10 == e2.a.A(arrayList)) {
                    canvas.drawCircle(fFloatValue2, fB3, fA, this.f1108l);
                } else {
                    canvas.drawCircle(fFloatValue2, fB3, fA, this.f1109m);
                    canvas.drawCircle(fFloatValue2, fB3, fA, this.f1110n);
                }
                i10 = i11;
            }
        }
        if (!this.f1103g.isEmpty()) {
            float f11 = this.f1100d;
            if (f11 > 0.0f) {
                if (this.f1103g.isEmpty()) {
                    c0Var = new c0(0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    CurveNative curveNative = CurveNative.f1096a;
                    int i12 = this.f1098b;
                    float fL = e2.a.l(f11, 0.0f, 1.0f);
                    j.q(arrayList, "points");
                    float[] fArrEvaluateNative = curveNative.evaluateNative(i12, CurveNative.a(arrayList), fL, 0.5f);
                    c0Var = new c0(fArrEvaluateNative[0], fArrEvaluateNative[1], fArrEvaluateNative[2], fArrEvaluateNative[3], fArrEvaluateNative[4], fArrEvaluateNative[5]);
                }
                float f12 = (c0Var.f3658a * f5) + padX;
                float fB4 = b(c0Var.f3659b, height, padY);
                float fA2 = a(28.0f) * c0Var.f3660c;
                int i13 = this.f1098b;
                float f13 = c0Var.f3661d;
                if (i13 >= 3) {
                    f13 = -f13;
                }
                canvas.drawLine(f12, fB4, f12 + fA2, fB4 + (a(28.0f) * f13), this.f1112p);
                canvas.drawCircle(f12, fB4, a(5.5f), this.f1111o);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f4;
        float f5;
        l lVar;
        j.q(motionEvent, "event");
        if (this.f1098b > 2) {
            return false;
        }
        float width = getWidth();
        float height = getHeight();
        float padX = getPadX();
        float padY = getPadY();
        float f6 = 2;
        float f7 = width - (padX * f6);
        float fL = e2.a.l((motionEvent.getX() - padX) / f7, 0.0f, 1.0f);
        float y3 = (motionEvent.getY() - padY) / (height - (f6 * padY));
        int actionMasked = motionEvent.getActionMasked();
        int i4 = -1;
        ArrayList arrayList = this.f1102f;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (this.f1104h != -1) {
                    this.f1104h = -1;
                    lVar = this.f1097a;
                    if (lVar != null) {
                        lVar.c(getBezierString());
                    }
                }
            } else if (actionMasked == 2) {
                int i5 = this.f1104h;
                if (i5 > 0 && i5 < e2.a.A(arrayList)) {
                    if (!this.f1101e) {
                        y3 = e2.a.l(y3, 0.0f, 1.0f);
                    }
                    arrayList.set(this.f1104h, new a(Float.valueOf(fL), Float.valueOf(y3)));
                    c();
                    invalidate();
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f1104h != -1) {
                    this.f1104h = -1;
                    lVar = this.f1097a;
                    if (lVar != null) {
                        lVar.c(getBezierString());
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        float x3 = motionEvent.getX();
        float y4 = motionEvent.getY();
        float fA = a(32.0f);
        int i6 = 0;
        for (Object obj : arrayList) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                e2.a.l0();
                throw null;
            }
            a aVar = (a) obj;
            if (i6 == 0 || i6 == e2.a.A(arrayList)) {
                f4 = f7;
                f5 = y4;
            } else {
                f4 = f7;
                f5 = y4;
                float fHypot = (float) Math.hypot(((((Number) aVar.f4404c).floatValue() * f7) + padX) - x3, b(((Number) aVar.f4405d).floatValue(), height, padY) - y4);
                if (fHypot < fA) {
                    fA = fHypot;
                    i4 = i6;
                }
                f7 = f4;
                i6 = i7;
                y4 = f5;
            }
            i4 = i4;
            f7 = f4;
            i6 = i7;
            y4 = f5;
        }
        this.f1104h = i4;
        getParent().requestDisallowInterceptTouchEvent(true);
        return this.f1104h >= 0;
    }

    public final void setBezierFromString(String str) {
        j.q(str, "bezierStr");
        int length = str.length();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        ArrayList arrayList = this.f1102f;
        if (length == 0 || j.d(str, "linear")) {
            arrayList.clear();
            arrayList.add(new a(fValueOf, fValueOf2));
            arrayList.add(new a(Float.valueOf(0.33f), Float.valueOf(0.66f)));
            arrayList.add(new a(Float.valueOf(0.66f), Float.valueOf(0.33f)));
            arrayList.add(new a(fValueOf2, fValueOf));
            c();
            invalidate();
            return;
        }
        List listT0 = m.T0(str, new String[]{","});
        if (listT0.size() == 4) {
            try {
                arrayList.clear();
                arrayList.add(new a(fValueOf, fValueOf2));
                arrayList.add(new a(Float.valueOf(Float.parseFloat((String) listT0.get(0))), Float.valueOf(1.0f - Float.parseFloat((String) listT0.get(1)))));
                arrayList.add(new a(Float.valueOf(Float.parseFloat((String) listT0.get(2))), Float.valueOf(1.0f - Float.parseFloat((String) listT0.get(3)))));
                arrayList.add(new a(fValueOf2, fValueOf));
                c();
                invalidate();
            } catch (Exception unused) {
            }
        }
    }

    public final void setKind(int i4) {
        this.f1098b = i4;
        c();
        invalidate();
    }

    public final void setOnCurveChanged(l lVar) {
        this.f1097a = lVar;
    }

    public final void setOnStats(q qVar) {
    }

    public final void setOvershootEnabled(boolean z3) {
        this.f1101e = z3;
        if (!z3) {
            ArrayList arrayList = this.f1102f;
            int iA = e2.a.A(arrayList);
            for (int i4 = 1; i4 < iA; i4++) {
                arrayList.set(i4, new a(((a) arrayList.get(i4)).f4404c, Float.valueOf(e2.a.l(((Number) ((a) arrayList.get(i4)).f4405d).floatValue(), 0.0f, 1.0f))));
            }
            c();
        }
        invalidate();
    }

    public final void setSampleCount(int i4) {
        this.f1099c = e2.a.m(i4, 8, 256);
        c();
        invalidate();
    }

    public final void setTraveler(float f4) {
        this.f1100d = f4;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.q(context, "context");
        this.f1099c = 64;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        this.f1102f = e2.a.Q(new a(fValueOf, fValueOf2), new a(Float.valueOf(0.42f), fValueOf2), new a(Float.valueOf(0.58f), fValueOf), new a(fValueOf2, fValueOf));
        this.f1103g = t2.l.f4569c;
        this.f1104h = -1;
        Paint paint = new Paint(1);
        paint.setColor(-7691088);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(a(2.4f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.f1105i = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(1720421779);
        paint2.setStyle(style);
        paint2.setStrokeWidth(a(1.2f));
        paint2.setPathEffect(new DashPathEffect(new float[]{a(6.0f), a(5.0f)}, 0.0f));
        this.f1106j = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(585952488);
        paint3.setStrokeWidth(a(1.0f));
        this.f1107k = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1250072);
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        this.f1108l = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(-16053234);
        paint5.setStyle(style2);
        this.f1109m = paint5;
        Paint paint6 = new Paint(1);
        paint6.setColor(-1250072);
        paint6.setStyle(style);
        paint6.setStrokeWidth(a(1.6f));
        this.f1110n = paint6;
        Paint paint7 = new Paint(1);
        paint7.setColor(-1250072);
        paint7.setStyle(style2);
        this.f1111o = paint7;
        Paint paint8 = new Paint(1);
        paint8.setColor(-2566964);
        paint8.setStrokeWidth(a(1.5f));
        paint8.setStrokeCap(cap);
        this.f1112p = paint8;
        this.f1113q = new Path();
        setBackgroundColor(-16053234);
        c();
    }
}
