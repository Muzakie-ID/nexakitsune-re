package j1;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2496a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2497b;

    public b() {
        super(Matrix.class, "imageMatrixProperty");
        this.f2497b = new Matrix();
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f2496a) {
            case 0:
                ((Drawable) obj).copyBounds((Rect) this.f2497b);
                Rect rect = (Rect) this.f2497b;
                return new PointF(rect.left, rect.top);
            default:
                ((Matrix) this.f2497b).set(((ImageView) obj).getImageMatrix());
                return (Matrix) this.f2497b;
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f2496a) {
            case 0:
                Drawable drawable = (Drawable) obj;
                PointF pointF = (PointF) obj2;
                drawable.copyBounds((Rect) this.f2497b);
                ((Rect) this.f2497b).offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                drawable.setBounds((Rect) this.f2497b);
                break;
            default:
                ((ImageView) obj).setImageMatrix((Matrix) obj2);
                break;
        }
    }

    public b(int i4) {
        super(PointF.class, "boundsOrigin");
        this.f2497b = new Rect();
    }
}
