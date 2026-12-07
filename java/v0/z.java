package v0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public final class z extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f4757b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f4756a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4758c = 1.0f;

    public z(q qVar) {
        if (qVar == null) {
            throw new NullPointerException("metadata cannot be null");
        }
        this.f4757b = qVar;
    }

    @Override // android.text.style.ReplacementSpan
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f4756a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        q qVar = this.f4757b;
        w0.a aVarC = qVar.c();
        int iA = aVarC.a(14);
        this.f4758c = fAbs / (iA != 0 ? aVarC.f4949b.getShort(iA + aVarC.f4948a) : (short) 0);
        w0.a aVarC2 = qVar.c();
        int iA2 = aVarC2.a(14);
        if (iA2 != 0) {
            aVarC2.f4949b.getShort(iA2 + aVarC2.f4948a);
        }
        w0.a aVarC3 = qVar.c();
        int iA3 = aVarC3.a(12);
        short s3 = (short) ((iA3 != 0 ? aVarC3.f4949b.getShort(iA3 + aVarC3.f4948a) : (short) 0) * this.f4758c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f4, int i6, int i7, int i8, Paint paint) {
        l.a().getClass();
        q qVar = this.f4757b;
        i.h hVar = qVar.f4727b;
        Typeface typeface = (Typeface) hVar.f2202d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) hVar.f2200b, qVar.f4726a * 2, 2, f4, i7, paint);
        paint.setTypeface(typeface2);
    }
}
