package g2;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class q extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f2108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2110e;

    public q(s sVar, float f4, float f5) {
        this.f2108c = sVar;
        this.f2109d = f4;
        this.f2110e = f5;
    }

    @Override // g2.u
    public final void a(Matrix matrix, f2.a aVar, int i4, Canvas canvas) {
        s sVar = this.f2108c;
        float f4 = sVar.f2119c;
        float f5 = this.f2110e;
        float f6 = sVar.f2118b;
        float f7 = this.f2109d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f4 - f5, f6 - f7), 0.0f);
        Matrix matrix2 = this.f2122a;
        matrix2.set(matrix);
        matrix2.preTranslate(f7, f5);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i4;
        rectF.offset(0.0f, -i4);
        int[] iArr = f2.a.f1923i;
        iArr[0] = aVar.f1932f;
        iArr[1] = aVar.f1931e;
        iArr[2] = aVar.f1930d;
        Paint paint = aVar.f1929c;
        float f8 = rectF.left;
        paint.setShader(new LinearGradient(f8, rectF.top, f8, rectF.bottom, iArr, f2.a.f1924j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        s sVar = this.f2108c;
        return (float) Math.toDegrees(Math.atan((sVar.f2119c - this.f2110e) / (sVar.f2118b - this.f2109d)));
    }
}
