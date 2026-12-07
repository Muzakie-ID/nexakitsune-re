package g2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class p extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f2107c;

    public p(r rVar) {
        this.f2107c = rVar;
    }

    @Override // g2.u
    public final void a(Matrix matrix, f2.a aVar, int i4, Canvas canvas) {
        r rVar = this.f2107c;
        float f4 = rVar.f2116f;
        float f5 = rVar.f2117g;
        RectF rectF = new RectF(rVar.f2112b, rVar.f2113c, rVar.f2114d, rVar.f2115e);
        aVar.getClass();
        boolean z3 = f5 < 0.0f;
        Path path = aVar.f1933g;
        int[] iArr = f2.a.f1925k;
        if (z3) {
            iArr[0] = 0;
            iArr[1] = aVar.f1932f;
            iArr[2] = aVar.f1931e;
            iArr[3] = aVar.f1930d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f4, f5);
            path.close();
            float f6 = -i4;
            rectF.inset(f6, f6);
            iArr[0] = 0;
            iArr[1] = aVar.f1930d;
            iArr[2] = aVar.f1931e;
            iArr[3] = aVar.f1932f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f7 = 1.0f - (i4 / fWidth);
        float[] fArr = f2.a.f1926l;
        fArr[1] = f7;
        fArr[2] = ((1.0f - f7) / 2.0f) + f7;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = aVar.f1928b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z3) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f1934h);
        }
        canvas.drawArc(rectF, f4, f5, true, paint);
        canvas.restore();
    }
}
