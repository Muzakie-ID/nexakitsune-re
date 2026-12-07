package com.nexa_kitsune;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import c3.l;
import g2.j;
import o2.n1;
import o2.x0;

/* JADX INFO: loaded from: classes.dex */
public final class MiniTimelineView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f1152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f1153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f1155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f1156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ScaleGestureDetector f1160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1162n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f1164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Paint f1165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f1166r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f1167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f1168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Paint f1169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Paint f1170v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f1171w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f1172x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniTimelineView(Context context) {
        this(context, null, 6, 0);
        j.q(context, "context");
    }

    public final void a() {
        float width = getWidth() / 2.0f;
        boolean z3 = false;
        for (float f4 : this.f1152d) {
            if (Math.abs(((((this.f1150b + f4) - this.f1157i) * this.f1159k) + width) - width) < 25.0f) {
                z3 = true;
                break;
            }
        }
        this.f1156h.c(Boolean.valueOf(z3));
    }

    public final String getEffectName() {
        return this.f1149a;
    }

    public final float getEffectPosX() {
        return this.f1150b;
    }

    public final float getEffectWidth() {
        return this.f1151c;
    }

    public final float[] getKeyframeXList() {
        return this.f1152d;
    }

    public final float[] getListBeats() {
        return this.f1153e;
    }

    public final l getOnKeyframeCheck() {
        return this.f1156h;
    }

    public final l getOnScrubTimeOffset() {
        return this.f1155g;
    }

    public final float getSkalaPixel() {
        return this.f1154f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        j.q(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float f4 = width / 2.0f;
        canvas.drawColor(Color.parseColor("#1C1C1C"));
        float f5 = height / 2.0f;
        canvas.drawLine(0.0f, f5, width, f5, this.f1164p);
        for (float f6 : this.f1153e) {
            float f7 = ((f6 - this.f1157i) * this.f1159k) + f4;
            canvas.drawLine(f7, 0.0f, f7, height, this.f1165q);
        }
        float f8 = this.f1151c;
        float f9 = this.f1159k;
        float f10 = ((this.f1150b - this.f1157i) * f9) + f4;
        float f11 = f5 - 45.0f;
        RectF rectF = this.f1172x;
        rectF.set(f10, f11, (f8 * f9) + f10, 90.0f + f11);
        canvas.drawRoundRect(rectF, 14.0f, 14.0f, this.f1166r);
        canvas.drawRoundRect(rectF, 14.0f, 14.0f, this.f1167s);
        float fCenterY = rectF.centerY();
        Paint paint = this.f1168t;
        float f12 = 2;
        canvas.drawText(this.f1149a, rectF.left + 24.0f, fCenterY - ((paint.ascent() + paint.descent()) / f12), paint);
        float fCenterY2 = rectF.centerY();
        Paint paint2 = this.f1169u;
        float fAscent = fCenterY2 - ((paint2.ascent() + paint2.descent()) / f12);
        for (float f13 : this.f1152d) {
            float f14 = (f13 * this.f1159k) + rectF.left;
            if (Math.abs(f14 - f4) < 25.0f) {
                canvas.drawText("♦", f14, fAscent, this.f1170v);
            } else {
                canvas.drawText("♦", f14, fAscent, paint2);
            }
        }
        canvas.drawLine(f4, 0.0f, f4, height, this.f1171w);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        long j4;
        j.q(motionEvent, "event");
        ScaleGestureDetector scaleGestureDetector = this.f1160l;
        if (scaleGestureDetector == null) {
            j.K0("scaleGestureDetector");
            throw null;
        }
        scaleGestureDetector.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1158j = motionEvent.getX();
            this.f1161m = motionEvent.getX();
            this.f1162n = motionEvent.getY();
            this.f1163o = true;
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (scaleGestureDetector == null) {
                    j.K0("scaleGestureDetector");
                    throw null;
                }
                if (!scaleGestureDetector.isInProgress()) {
                    float x3 = motionEvent.getX() - this.f1158j;
                    this.f1158j = motionEvent.getX();
                    if (Math.abs(motionEvent.getX() - this.f1161m) > 15.0f || Math.abs(motionEvent.getY() - this.f1162n) > 15.0f) {
                        this.f1163o = false;
                    }
                    this.f1157i -= x3 / this.f1159k;
                    invalidate();
                    a();
                    long j5 = (long) ((this.f1157i - this.f1150b) * this.f1154f);
                    j4 = j5 >= 0 ? j5 : 0L;
                    l lVar = this.f1155g;
                    if (lVar != null) {
                        lVar.c(Long.valueOf(j4));
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                return true;
            }
        }
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        if (this.f1163o && motionEvent.getActionMasked() == 1) {
            RectF rectF = this.f1172x;
            if (Math.abs(motionEvent.getY() - rectF.centerY()) < 80.0f) {
                for (float f4 : this.f1152d) {
                    if (Math.abs(motionEvent.getX() - ((this.f1159k * f4) + rectF.left)) < 40.0f) {
                        this.f1157i = this.f1150b + f4;
                        invalidate();
                        a();
                        long j6 = (long) ((this.f1157i - this.f1150b) * this.f1154f);
                        j4 = j6 >= 0 ? j6 : 0L;
                        l lVar2 = this.f1155g;
                        if (lVar2 == null) {
                            break;
                        }
                        lVar2.c(Long.valueOf(j4));
                        break;
                    }
                }
            }
        }
        return true;
    }

    public final void setCenterWorldManual(float f4) {
        this.f1157i = f4;
        invalidate();
    }

    public final void setEffectName(String str) {
        j.q(str, "<set-?>");
        this.f1149a = str;
    }

    public final void setEffectPosX(float f4) {
        this.f1150b = f4;
        invalidate();
    }

    public final void setEffectWidth(float f4) {
        this.f1151c = f4;
    }

    public final void setKeyframeXList(float[] fArr) {
        j.q(fArr, "<set-?>");
        this.f1152d = fArr;
    }

    public final void setListBeats(float[] fArr) {
        j.q(fArr, "<set-?>");
        this.f1153e = fArr;
    }

    public final void setOnKeyframeCheck(l lVar) {
        j.q(lVar, "<set-?>");
        this.f1156h = lVar;
    }

    public final void setOnScrubTimeOffset(l lVar) {
        this.f1155g = lVar;
    }

    public final void setSkalaPixel(float f4) {
        this.f1154f = f4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniTimelineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        j.q(context, "context");
    }

    public /* synthetic */ MiniTimelineView(Context context, AttributeSet attributeSet, int i4, int i5) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniTimelineView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        j.q(context, "context");
        this.f1149a = "Efek";
        this.f1151c = 300.0f;
        this.f1152d = new float[0];
        this.f1153e = new float[0];
        this.f1154f = 4000.0f;
        this.f1156h = x0.f3901h;
        this.f1159k = 1.0f;
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#444444"));
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f1164p = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor("#FFD700"));
        paint2.setStrokeWidth(4.5f);
        paint2.setStyle(style);
        this.f1165q = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(Color.parseColor("#8A2BE2"));
        paint3.setStyle(Paint.Style.FILL);
        this.f1166r = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(-1);
        paint4.setStyle(style);
        paint4.setStrokeWidth(3.0f);
        this.f1167s = paint4;
        Paint paint5 = new Paint();
        paint5.setColor(-1);
        paint5.setTextSize(30.0f);
        paint5.setAntiAlias(true);
        paint5.setFakeBoldText(true);
        this.f1168t = paint5;
        Paint paint6 = new Paint();
        paint6.setColor(-1);
        paint6.setTextSize(46.0f);
        paint6.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint6.setTextAlign(align);
        this.f1169u = paint6;
        Paint paint7 = new Paint();
        paint7.setColor(Color.parseColor("#00E5FF"));
        paint7.setTextSize(54.0f);
        paint7.setAntiAlias(true);
        paint7.setTextAlign(align);
        this.f1170v = paint7;
        Paint paint8 = new Paint();
        paint8.setColor(-1);
        paint8.setStrokeWidth(3.5f);
        paint8.setStyle(style);
        this.f1171w = paint8;
        this.f1172x = new RectF();
        this.f1160l = new ScaleGestureDetector(context, new n1(this, 0));
    }
}
