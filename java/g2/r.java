package g2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f2111h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2117g;

    public r(float f4, float f5, float f6, float f7) {
        this.f2112b = f4;
        this.f2113c = f5;
        this.f2114d = f6;
        this.f2115e = f7;
    }

    @Override // g2.t
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f2120a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f2111h;
        rectF.set(this.f2112b, this.f2113c, this.f2114d, this.f2115e);
        path.arcTo(rectF, this.f2116f, this.f2117g, false);
        path.transform(matrix);
    }
}
