package s0;

import android.graphics.Rect;
import java.util.Comparator;
import l0.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4368a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4369b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g2.e f4371d;

    public c(boolean z3, g2.e eVar) {
        this.f4370c = z3;
        this.f4371d = eVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f4371d.getClass();
        Rect rect = this.f4368a;
        ((q) obj).f(rect);
        Rect rect2 = this.f4369b;
        ((q) obj2).f(rect2);
        int i4 = rect.top;
        int i5 = rect2.top;
        if (i4 < i5) {
            return -1;
        }
        if (i4 > i5) {
            return 1;
        }
        int i6 = rect.left;
        int i7 = rect2.left;
        boolean z3 = this.f4370c;
        if (i6 < i7) {
            return z3 ? 1 : -1;
        }
        if (i6 > i7) {
            return z3 ? -1 : 1;
        }
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        if (i8 < i9) {
            return -1;
        }
        if (i8 > i9) {
            return 1;
        }
        int i10 = rect.right;
        int i11 = rect2.right;
        if (i10 < i11) {
            return z3 ? 1 : -1;
        }
        if (i10 > i11) {
            return z3 ? -1 : 1;
        }
        return 0;
    }
}
