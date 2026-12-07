package g2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2014b;

    public b(float f4, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f2013a;
            f4 += ((b) cVar).f2014b;
        }
        this.f2013a = cVar;
        this.f2014b = f4;
    }

    @Override // g2.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f2013a.a(rectF) + this.f2014b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2013a.equals(bVar.f2013a) && this.f2014b == bVar.f2014b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2013a, Float.valueOf(this.f2014b)});
    }
}
