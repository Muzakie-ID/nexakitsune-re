package g2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v[] f2093a = new v[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f2094b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f2095c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f2096d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f2097e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f2098f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f2099g = new v();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f2100h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f2101i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f2102j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f2103k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2104l = true;

    public n() {
        for (int i4 = 0; i4 < 4; i4++) {
            this.f2093a[i4] = new v();
            this.f2094b[i4] = new Matrix();
            this.f2095c[i4] = new Matrix();
        }
    }

    public final void a(l lVar, float f4, RectF rectF, z1.c cVar, Path path) {
        int i4;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        v[] vVarArr;
        e eVar;
        c cVar2;
        j jVar;
        n nVar = this;
        path.rewind();
        Path path2 = nVar.f2097e;
        path2.rewind();
        Path path3 = nVar.f2098f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i5 = 0;
        while (true) {
            i4 = 4;
            matrixArr = nVar.f2095c;
            fArr = nVar.f2100h;
            matrixArr2 = nVar.f2094b;
            vVarArr = nVar.f2093a;
            if (i5 >= 4) {
                break;
            }
            if (i5 == 1) {
                cVar2 = lVar.f2086g;
            } else if (i5 != 2) {
                cVar2 = i5 != 3 ? lVar.f2085f : lVar.f2084e;
            } else {
                cVar2 = lVar.f2087h;
            }
            if (i5 == 1) {
                jVar = lVar.f2082c;
            } else if (i5 != 2) {
                jVar = i5 != 3 ? lVar.f2081b : lVar.f2080a;
            } else {
                jVar = lVar.f2083d;
            }
            v vVar = vVarArr[i5];
            jVar.getClass();
            jVar.L(f4, cVar2.a(rectF), vVar);
            int i6 = i5 + 1;
            float f5 = (i6 % 4) * 90;
            matrixArr2[i5].reset();
            PointF pointF = nVar.f2096d;
            if (i5 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i5 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i5 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i5].setTranslate(pointF.x, pointF.y);
            matrixArr2[i5].preRotate(f5);
            v vVar2 = vVarArr[i5];
            fArr[0] = vVar2.f2125c;
            fArr[1] = vVar2.f2126d;
            matrixArr2[i5].mapPoints(fArr);
            matrixArr[i5].reset();
            matrixArr[i5].setTranslate(fArr[0], fArr[1]);
            matrixArr[i5].preRotate(f5);
            i5 = i6;
        }
        int i7 = 0;
        while (i7 < i4) {
            v vVar3 = vVarArr[i7];
            fArr[0] = vVar3.f2123a;
            fArr[1] = vVar3.f2124b;
            matrixArr2[i7].mapPoints(fArr);
            if (i7 == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else {
                path.lineTo(fArr[0], fArr[1]);
            }
            vVarArr[i7].b(matrixArr2[i7], path);
            if (cVar != null) {
                v vVar4 = vVarArr[i7];
                Matrix matrix = matrixArr2[i7];
                g gVar = (g) cVar.f5321b;
                BitSet bitSet = gVar.f2042d;
                vVar4.getClass();
                bitSet.set(i7, false);
                vVar4.a(vVar4.f2128f);
                gVar.f2040b[i7] = new o(new ArrayList(vVar4.f2130h), new Matrix(matrix));
            }
            int i8 = i7 + 1;
            int i9 = i8 % 4;
            v vVar5 = vVarArr[i7];
            fArr[0] = vVar5.f2125c;
            fArr[1] = vVar5.f2126d;
            matrixArr2[i7].mapPoints(fArr);
            v vVar6 = vVarArr[i9];
            float f6 = vVar6.f2123a;
            float[] fArr2 = nVar.f2101i;
            fArr2[0] = f6;
            fArr2[1] = vVar6.f2124b;
            matrixArr2[i9].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            v vVar7 = vVarArr[i7];
            fArr[0] = vVar7.f2125c;
            fArr[1] = vVar7.f2126d;
            matrixArr2[i7].mapPoints(fArr);
            if (i7 == 1 || i7 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            v vVar8 = nVar.f2099g;
            vVar8.d(0.0f, 270.0f, 0.0f);
            if (i7 == 1) {
                eVar = lVar.f2090k;
            } else if (i7 != 2) {
                eVar = i7 != 3 ? lVar.f2089j : lVar.f2088i;
            } else {
                eVar = lVar.f2091l;
            }
            eVar.getClass();
            vVar8.c(fMax, 0.0f);
            Path path4 = nVar.f2102j;
            path4.reset();
            vVar8.b(matrixArr[i7], path4);
            if (nVar.f2104l && (nVar.b(path4, i7) || nVar.b(path4, i9))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = vVar8.f2123a;
                fArr[1] = vVar8.f2124b;
                matrixArr[i7].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                vVar8.b(matrixArr[i7], path2);
            } else {
                vVar8.b(matrixArr[i7], path);
            }
            if (cVar != null) {
                Matrix matrix2 = matrixArr[i7];
                g gVar2 = (g) cVar.f5321b;
                gVar2.f2042d.set(i7 + 4, false);
                vVar8.a(vVar8.f2128f);
                gVar2.f2041c[i7] = new o(new ArrayList(vVar8.f2130h), new Matrix(matrix2));
            }
            i4 = 4;
            nVar = this;
            i7 = i8;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i4) {
        Path path2 = this.f2103k;
        path2.reset();
        this.f2093a[i4].b(this.f2094b[i4], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
