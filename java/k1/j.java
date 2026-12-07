package k1;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f3178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f3179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f3187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f3189l;

    public j() {
        this.f3178a = new Matrix();
        this.f3179b = new ArrayList();
        this.f3180c = 0.0f;
        this.f3181d = 0.0f;
        this.f3182e = 0.0f;
        this.f3183f = 1.0f;
        this.f3184g = 1.0f;
        this.f3185h = 0.0f;
        this.f3186i = 0.0f;
        this.f3187j = new Matrix();
        this.f3189l = null;
    }

    @Override // k1.k
    public final boolean a() {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f3179b;
            if (i4 >= arrayList.size()) {
                return false;
            }
            if (((k) arrayList.get(i4)).a()) {
                return true;
            }
            i4++;
        }
    }

    @Override // k1.k
    public final boolean b(int[] iArr) {
        int i4 = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.f3179b;
            if (i4 >= arrayList.size()) {
                return zB;
            }
            zB |= ((k) arrayList.get(i4)).b(iArr);
            i4++;
        }
    }

    public final void c() {
        Matrix matrix = this.f3187j;
        matrix.reset();
        matrix.postTranslate(-this.f3181d, -this.f3182e);
        matrix.postScale(this.f3183f, this.f3184g);
        matrix.postRotate(this.f3180c, 0.0f, 0.0f);
        matrix.postTranslate(this.f3185h + this.f3181d, this.f3186i + this.f3182e);
    }

    public String getGroupName() {
        return this.f3189l;
    }

    public Matrix getLocalMatrix() {
        return this.f3187j;
    }

    public float getPivotX() {
        return this.f3181d;
    }

    public float getPivotY() {
        return this.f3182e;
    }

    public float getRotation() {
        return this.f3180c;
    }

    public float getScaleX() {
        return this.f3183f;
    }

    public float getScaleY() {
        return this.f3184g;
    }

    public float getTranslateX() {
        return this.f3185h;
    }

    public float getTranslateY() {
        return this.f3186i;
    }

    public void setPivotX(float f4) {
        if (f4 != this.f3181d) {
            this.f3181d = f4;
            c();
        }
    }

    public void setPivotY(float f4) {
        if (f4 != this.f3182e) {
            this.f3182e = f4;
            c();
        }
    }

    public void setRotation(float f4) {
        if (f4 != this.f3180c) {
            this.f3180c = f4;
            c();
        }
    }

    public void setScaleX(float f4) {
        if (f4 != this.f3183f) {
            this.f3183f = f4;
            c();
        }
    }

    public void setScaleY(float f4) {
        if (f4 != this.f3184g) {
            this.f3184g = f4;
            c();
        }
    }

    public void setTranslateX(float f4) {
        if (f4 != this.f3185h) {
            this.f3185h = f4;
            c();
        }
    }

    public void setTranslateY(float f4) {
        if (f4 != this.f3186i) {
            this.f3186i = f4;
            c();
        }
    }

    public j(j jVar, p.b bVar) {
        l hVar;
        this.f3178a = new Matrix();
        this.f3179b = new ArrayList();
        this.f3180c = 0.0f;
        this.f3181d = 0.0f;
        this.f3182e = 0.0f;
        this.f3183f = 1.0f;
        this.f3184g = 1.0f;
        this.f3185h = 0.0f;
        this.f3186i = 0.0f;
        Matrix matrix = new Matrix();
        this.f3187j = matrix;
        this.f3189l = null;
        this.f3180c = jVar.f3180c;
        this.f3181d = jVar.f3181d;
        this.f3182e = jVar.f3182e;
        this.f3183f = jVar.f3183f;
        this.f3184g = jVar.f3184g;
        this.f3185h = jVar.f3185h;
        this.f3186i = jVar.f3186i;
        String str = jVar.f3189l;
        this.f3189l = str;
        this.f3188k = jVar.f3188k;
        if (str != null) {
            bVar.put(str, this);
        }
        matrix.set(jVar.f3187j);
        ArrayList arrayList = jVar.f3179b;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            Object obj = arrayList.get(i4);
            if (obj instanceof j) {
                this.f3179b.add(new j((j) obj, bVar));
            } else {
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    i iVar2 = new i(iVar);
                    iVar2.f3168f = 0.0f;
                    iVar2.f3170h = 1.0f;
                    iVar2.f3171i = 1.0f;
                    iVar2.f3172j = 0.0f;
                    iVar2.f3173k = 1.0f;
                    iVar2.f3174l = 0.0f;
                    iVar2.f3175m = Paint.Cap.BUTT;
                    iVar2.f3176n = Paint.Join.MITER;
                    iVar2.f3177o = 4.0f;
                    iVar2.f3167e = iVar.f3167e;
                    iVar2.f3168f = iVar.f3168f;
                    iVar2.f3170h = iVar.f3170h;
                    iVar2.f3169g = iVar.f3169g;
                    iVar2.f3192c = iVar.f3192c;
                    iVar2.f3171i = iVar.f3171i;
                    iVar2.f3172j = iVar.f3172j;
                    iVar2.f3173k = iVar.f3173k;
                    iVar2.f3174l = iVar.f3174l;
                    iVar2.f3175m = iVar.f3175m;
                    iVar2.f3176n = iVar.f3176n;
                    iVar2.f3177o = iVar.f3177o;
                    hVar = iVar2;
                } else if (obj instanceof h) {
                    hVar = new h((h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f3179b.add(hVar);
                Object obj2 = hVar.f3191b;
                if (obj2 != null) {
                    bVar.put(obj2, hVar);
                }
            }
        }
    }
}
