package g2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2012a;

    public a(float f4) {
        this.f2012a = f4;
    }

    @Override // g2.c
    public final float a(RectF rectF) {
        return this.f2012a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f2012a == ((a) obj).f2012a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2012a)});
    }
}
