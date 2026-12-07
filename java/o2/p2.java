package o2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f3811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f3812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f3813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f3814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f3815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f3816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f3817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f3818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f3819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f3820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f3821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f3822n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(Context context, int i4) {
        super(context);
        g2.j.q(context, "context");
        this.f3809a = i4;
        this.f3810b = t2.l.f4569c;
        this.f3811c = new float[0];
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#808080"));
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setAlpha(80);
        this.f3812d = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor("#FFD700"));
        paint2.setStrokeWidth(5.0f);
        paint2.setStyle(style);
        this.f3813e = paint2;
        Paint paint3 = new Paint();
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setColor(Color.parseColor("#8A2BE2"));
        this.f3814f = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(style);
        paint4.setColor(-1);
        paint4.setStrokeWidth(3.0f);
        this.f3815g = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(style2);
        Object obj = b0.e.f632a;
        paint5.setColor(b0.d.a(context, R.color.background));
        this.f3816h = paint5;
        Paint paint6 = new Paint();
        paint6.setStyle(style);
        paint6.setColor(b0.d.a(context, R.color.text_primary));
        paint6.setStrokeWidth(3.0f);
        this.f3817i = paint6;
        Paint paint7 = new Paint();
        paint7.setColor(-1);
        paint7.setTextSize(28.0f);
        paint7.setAntiAlias(true);
        this.f3818j = paint7;
        Paint paint8 = new Paint();
        paint8.setColor(-1);
        paint8.setTextSize(45.0f);
        paint8.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint8.setTextAlign(align);
        this.f3819k = paint8;
        Paint paint9 = new Paint();
        paint9.setColor(Color.parseColor("#151515"));
        paint9.setStyle(style2);
        paint9.setAlpha(230);
        this.f3820l = paint9;
        Paint paint10 = new Paint();
        paint10.setColor(Color.parseColor("#A0A0A0"));
        paint10.setTextSize(24.0f);
        paint10.setAntiAlias(true);
        paint10.setTextAlign(align);
        paint10.setTypeface(Typeface.MONOSPACE);
        this.f3821m = paint10;
        this.f3822n = new RectF();
    }

    public final d1 a(float f4, float f5) {
        for (d1 d1Var : this.f3810b) {
            float f6 = d1Var.f3677d + 20.0f;
            float f7 = (d1Var.f3675b + this.f3809a) - 30.0f;
            float f8 = d1Var.f3676c + f7 + 30.0f;
            float f9 = f6 - 0.0f;
            float f10 = f6 + 230.0f;
            if (f7 <= f4 && f4 <= f8 && f9 <= f5 && f5 <= f10) {
                return d1Var;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i4;
        g2.j.q(canvas, "canvas");
        super.onDraw(canvas);
        Iterator it = this.f3810b.iterator();
        float f4 = 0.0f;
        while (it.hasNext()) {
            float f5 = ((d1) it.next()).f3677d;
            if (f5 > f4) {
                f4 = f5;
            }
        }
        int i5 = ((int) (f4 / 120.0f)) + 4;
        int i6 = 0;
        if (i5 >= 0) {
            int i7 = 0;
            while (true) {
                float f6 = (i7 * 120.0f) + 65.0f;
                canvas.drawLine(-50000.0f, f6, 150000.0f, f6, this.f3812d);
                if (i7 == i5) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        float f7 = (i5 * 120.0f) + 3000.0f;
        float[] fArr = this.f3811c;
        int length = fArr.length;
        int i8 = 0;
        while (true) {
            i4 = this.f3809a;
            if (i8 >= length) {
                break;
            }
            float f8 = fArr[i8] + i4;
            canvas.drawLine(f8, -1000.0f, f8, f7, this.f3813e);
            i8++;
        }
        for (d1 d1Var : this.f3810b) {
            float f9 = d1Var.f3677d + 20.0f;
            RectF rectF = this.f3822n;
            float f10 = d1Var.f3675b;
            rectF.set(i4 + f10, f9, f10 + i4 + d1Var.f3676c, 90.0f + f9);
            if (d1Var.f3674a) {
                canvas.drawRoundRect(rectF, 12.0f, 12.0f, this.f3814f);
                canvas.drawRoundRect(rectF, 12.0f, 12.0f, this.f3815g);
            } else {
                canvas.drawRoundRect(rectF, 12.0f, 12.0f, this.f3816h);
                canvas.drawRoundRect(rectF, 12.0f, 12.0f, this.f3817i);
            }
            canvas.save();
            canvas.clipRect(rectF);
            float fCenterY = rectF.centerY();
            Paint paint = this.f3818j;
            float f11 = 2;
            float fAscent = fCenterY - ((paint.ascent() + paint.descent()) / f11);
            float fCenterY2 = rectF.centerY();
            Paint paint2 = this.f3819k;
            float fAscent2 = fCenterY2 - ((paint2.ascent() + paint2.descent()) / f11);
            canvas.drawText(d1Var.f3678e, rectF.left + 20.0f, fAscent, paint);
            for (float f12 : d1Var.f3680g) {
                canvas.drawText("◆", rectF.left + f12, fAscent2, paint2);
            }
            canvas.restore();
        }
        float scrollX = getScrollX();
        float scrollY = getScrollY();
        canvas.drawRect(scrollX, scrollY, scrollX + 70.0f, scrollY + getHeight(), this.f3820l);
        if (i5 < 0) {
            return;
        }
        while (true) {
            Paint paint3 = this.f3821m;
            int i9 = i6 + 1;
            canvas.drawText(String.valueOf(i9), 35.0f + scrollX, ((i6 * 120.0f) + 65.0f) - ((paint3.ascent() + paint3.descent()) / 2), paint3);
            if (i6 == i5) {
                return;
            } else {
                i6 = i9;
            }
        }
    }
}
