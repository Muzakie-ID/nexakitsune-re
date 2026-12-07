package g2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2061a;

    public h(float f4) {
        this.f2061a = f4;
    }

    @Override // g2.c
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f2061a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f2061a == ((h) obj).f2061a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2061a)});
    }
}
