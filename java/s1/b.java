package s1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import f1.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class b extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4400b;

    public b() {
        Paint paint = new Paint();
        this.f4399a = paint;
        this.f4400b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // f1.r0
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        int iF;
        Paint paint = this.f4399a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        for (e eVar : this.f4400b) {
            eVar.getClass();
            ThreadLocal threadLocal = d0.a.f1211a;
            float f4 = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * 0.0f) + (Color.alpha(-65281) * f4)), (int) ((Color.red(-16776961) * 0.0f) + (Color.red(-65281) * f4)), (int) ((Color.green(-16776961) * 0.0f) + (Color.green(-65281) * f4)), (int) ((Color.blue(-16776961) * 0.0f) + (Color.blue(-65281) * f4))));
            int I = 0;
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).I0()) {
                eVar.getClass();
                c cVar = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f835p;
                switch (cVar.f4401b) {
                    case 0:
                        break;
                    default:
                        I = cVar.f4402c.I();
                        break;
                }
                float f5 = I;
                eVar.getClass();
                c cVar2 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f835p;
                int i4 = cVar2.f4401b;
                CarouselLayoutManager carouselLayoutManager = cVar2.f4402c;
                switch (i4) {
                    case 0:
                        iF = carouselLayoutManager.f1844o;
                        break;
                    default:
                        iF = carouselLayoutManager.f1844o - carouselLayoutManager.F();
                        break;
                }
                canvas.drawLine(0.0f, f5, 0.0f, iF, paint);
            } else {
                c cVar3 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f835p;
                switch (cVar3.f4401b) {
                    case 0:
                        I = cVar3.f4402c.G();
                        break;
                }
                eVar.getClass();
                float fA = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f835p.a();
                eVar.getClass();
                canvas.drawLine(I, 0.0f, fA, 0.0f, paint);
            }
        }
    }
}
