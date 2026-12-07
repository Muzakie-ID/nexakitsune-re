package f1;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1706d;

    public /* synthetic */ l(int i4, Object obj) {
        this.f1705c = i4;
        this.f1706d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    @Override // java.lang.Runnable
    public final void run() {
        int iD;
        int iD2;
        int i4 = this.f1705c;
        Object obj = this.f1706d;
        switch (i4) {
            case 0:
                p pVar = (p) obj;
                int i5 = pVar.A;
                ValueAnimator valueAnimator = pVar.f1767z;
                if (i5 == 1) {
                    valueAnimator.cancel();
                } else if (i5 != 2) {
                }
                pVar.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                break;
            case 1:
                y yVar = (y) obj;
                if (yVar.f1886c != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j4 = yVar.C;
                    long j5 = j4 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j4;
                    u0 layoutManager = yVar.f1901r.getLayoutManager();
                    if (yVar.B == null) {
                        yVar.B = new Rect();
                    }
                    View view = yVar.f1886c.f1711a;
                    Rect rect = yVar.B;
                    RecyclerView recyclerView = layoutManager.f1831b;
                    if (recyclerView == null) {
                        rect.set(0, 0, 0, 0);
                    } else {
                        rect.set(recyclerView.N(view));
                    }
                    if (layoutManager.d()) {
                        int i6 = (int) (yVar.f1893j + yVar.f1891h);
                        int paddingLeft = (i6 - yVar.B.left) - yVar.f1901r.getPaddingLeft();
                        float f4 = yVar.f1891h;
                        if ((f4 >= 0.0f || paddingLeft >= 0) && (f4 <= 0.0f || (paddingLeft = ((yVar.f1886c.f1711a.getWidth() + i6) + yVar.B.right) - (yVar.f1901r.getWidth() - yVar.f1901r.getPaddingRight())) <= 0)) {
                            iD = 0;
                        } else {
                            iD = paddingLeft;
                        }
                    } else {
                        iD = 0;
                    }
                    if (layoutManager.e()) {
                        int i7 = (int) (yVar.f1894k + yVar.f1892i);
                        int paddingTop = (i7 - yVar.B.top) - yVar.f1901r.getPaddingTop();
                        float f5 = yVar.f1892i;
                        if (f5 < 0.0f && paddingTop < 0) {
                            iD2 = paddingTop;
                        } else if (f5 <= 0.0f || (iD2 = ((yVar.f1886c.f1711a.getHeight() + i7) + yVar.B.bottom) - (yVar.f1901r.getHeight() - yVar.f1901r.getPaddingBottom())) <= 0) {
                            iD2 = 0;
                        }
                    } else {
                        iD2 = 0;
                    }
                    if (iD != 0) {
                        x xVar = yVar.f1896m;
                        RecyclerView recyclerView2 = yVar.f1901r;
                        int width = yVar.f1886c.f1711a.getWidth();
                        yVar.f1901r.getWidth();
                        iD = xVar.d(recyclerView2, width, iD, j5);
                    }
                    int i8 = iD;
                    if (iD2 != 0) {
                        x xVar2 = yVar.f1896m;
                        RecyclerView recyclerView3 = yVar.f1901r;
                        int height = yVar.f1886c.f1711a.getHeight();
                        yVar.f1901r.getHeight();
                        iD2 = xVar2.d(recyclerView3, height, iD2, j5);
                    }
                    if (i8 == 0 && iD2 == 0) {
                        yVar.C = Long.MIN_VALUE;
                    } else {
                        if (yVar.C == Long.MIN_VALUE) {
                            yVar.C = jCurrentTimeMillis;
                        }
                        yVar.f1901r.scrollBy(i8, iD2);
                        l1 l1Var = yVar.f1886c;
                        if (l1Var != null) {
                            yVar.n(l1Var);
                        }
                        yVar.f1901r.removeCallbacks(yVar.f1902s);
                        RecyclerView recyclerView4 = yVar.f1901r;
                        WeakHashMap weakHashMap = k0.w0.f3122a;
                        k0.f0.m(recyclerView4, this);
                    }
                }
                break;
            default:
                ((StaggeredGridLayoutManager) obj).F0();
                break;
        }
    }
}
