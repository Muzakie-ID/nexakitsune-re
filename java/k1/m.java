package k1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Matrix f3194p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f3197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f3198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f3199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PathMeasure f3200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f3201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f3207m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f3208n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p.b f3209o;

    public m() {
        this.f3197c = new Matrix();
        this.f3202h = 0.0f;
        this.f3203i = 0.0f;
        this.f3204j = 0.0f;
        this.f3205k = 0.0f;
        this.f3206l = 255;
        this.f3207m = null;
        this.f3208n = null;
        this.f3209o = new p.b();
        this.f3201g = new j();
        this.f3195a = new Path();
        this.f3196b = new Path();
    }

    public final void a(j jVar, Matrix matrix, Canvas canvas, int i4, int i5) {
        int i6;
        float f4;
        jVar.f3178a.set(matrix);
        Matrix matrix2 = jVar.f3178a;
        matrix2.preConcat(jVar.f3187j);
        canvas.save();
        char c4 = 0;
        int i7 = 0;
        while (true) {
            ArrayList arrayList = jVar.f3179b;
            if (i7 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            k kVar = (k) arrayList.get(i7);
            if (kVar instanceof j) {
                a((j) kVar, matrix2, canvas, i4, i5);
            } else {
                if (kVar instanceof l) {
                    l lVar = (l) kVar;
                    float f5 = i4 / this.f3204j;
                    float f6 = i5 / this.f3205k;
                    float fMin = Math.min(f5, f6);
                    Matrix matrix3 = this.f3197c;
                    matrix3.set(matrix2);
                    matrix3.postScale(f5, f6);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix2.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c4], fArr[1]);
                    i6 = i7;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f7 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f7) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        lVar.getClass();
                        Path path = this.f3195a;
                        path.reset();
                        d0.f[] fVarArr = lVar.f3190a;
                        if (fVarArr != null) {
                            d0.f.b(fVarArr, path);
                        }
                        Path path2 = this.f3196b;
                        path2.reset();
                        if (lVar instanceof h) {
                            path2.setFillType(lVar.f3192c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix3);
                            canvas.clipPath(path2);
                        } else {
                            i iVar = (i) lVar;
                            float f8 = iVar.f3172j;
                            if (f8 != 0.0f || iVar.f3173k != 1.0f) {
                                float f9 = iVar.f3174l;
                                float f10 = (f8 + f9) % 1.0f;
                                float f11 = (iVar.f3173k + f9) % 1.0f;
                                if (this.f3200f == null) {
                                    this.f3200f = new PathMeasure();
                                }
                                this.f3200f.setPath(path, false);
                                float length = this.f3200f.getLength();
                                float f12 = f10 * length;
                                float f13 = f11 * length;
                                path.reset();
                                if (f12 > f13) {
                                    this.f3200f.getSegment(f12, length, path, true);
                                    f4 = 0.0f;
                                    this.f3200f.getSegment(0.0f, f13, path, true);
                                } else {
                                    f4 = 0.0f;
                                    this.f3200f.getSegment(f12, f13, path, true);
                                }
                                path.rLineTo(f4, f4);
                            }
                            path2.addPath(path, matrix3);
                            c0.d dVar = iVar.f3169g;
                            if ((dVar.f716a == null && dVar.f718c == 0) ? false : true) {
                                if (this.f3199e == null) {
                                    Paint paint = new Paint(1);
                                    this.f3199e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                }
                                Paint paint2 = this.f3199e;
                                Shader shader = dVar.f716a;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix3);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(iVar.f3171i * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i8 = dVar.f718c;
                                    float f14 = iVar.f3171i;
                                    PorterDuff.Mode mode = p.f3223j;
                                    paint2.setColor((i8 & 16777215) | (((int) (Color.alpha(i8) * f14)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(iVar.f3192c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            c0.d dVar2 = iVar.f3167e;
                            if (dVar2.f716a != null || dVar2.f718c != 0) {
                                if (this.f3198d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f3198d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f3198d;
                                Paint.Join join = iVar.f3176n;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = iVar.f3175m;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(iVar.f3177o);
                                Shader shader2 = dVar2.f716a;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix3);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(iVar.f3170h * 255.0f));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i9 = dVar2.f718c;
                                    float f15 = iVar.f3170h;
                                    PorterDuff.Mode mode2 = p.f3223j;
                                    paint4.setColor((i9 & 16777215) | (((int) (Color.alpha(i9) * f15)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(iVar.f3168f * fAbs * fMin);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i7 = i6 + 1;
                c4 = 0;
            }
            i6 = i7;
            i7 = i6 + 1;
            c4 = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f3206l;
    }

    public void setAlpha(float f4) {
        setRootAlpha((int) (f4 * 255.0f));
    }

    public void setRootAlpha(int i4) {
        this.f3206l = i4;
    }

    public m(m mVar) {
        this.f3197c = new Matrix();
        this.f3202h = 0.0f;
        this.f3203i = 0.0f;
        this.f3204j = 0.0f;
        this.f3205k = 0.0f;
        this.f3206l = 255;
        this.f3207m = null;
        this.f3208n = null;
        p.b bVar = new p.b();
        this.f3209o = bVar;
        this.f3201g = new j(mVar.f3201g, bVar);
        this.f3195a = new Path(mVar.f3195a);
        this.f3196b = new Path(mVar.f3196b);
        this.f3202h = mVar.f3202h;
        this.f3203i = mVar.f3203i;
        this.f3204j = mVar.f3204j;
        this.f3205k = mVar.f3205k;
        this.f3206l = mVar.f3206l;
        this.f3207m = mVar.f3207m;
        String str = mVar.f3207m;
        if (str != null) {
            bVar.put(str, this);
        }
        this.f3208n = mVar.f3208n;
    }
}
