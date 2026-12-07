package g2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f2105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f2106d;

    public o(ArrayList arrayList, Matrix matrix) {
        this.f2105c = arrayList;
        this.f2106d = matrix;
    }

    @Override // g2.u
    public final void a(Matrix matrix, f2.a aVar, int i4, Canvas canvas) {
        Iterator it = this.f2105c.iterator();
        while (it.hasNext()) {
            ((u) it.next()).a(this.f2106d, aVar, i4, canvas);
        }
    }
}
