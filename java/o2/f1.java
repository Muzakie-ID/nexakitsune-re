package o2;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3.m f3703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f3704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3705i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(d3.m mVar, ImageView imageView, String str, v2.e eVar) {
        super(eVar);
        this.f3703g = mVar;
        this.f3704h = imageView;
        this.f3705i = str;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new f1(this.f3703g, this.f3704h, this.f3705i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        f1 f1Var = (f1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        f1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        Object obj2 = this.f3703g.f1320c;
        ImageView imageView = this.f3704h;
        if (obj2 != null) {
            imageView.setImageBitmap((Bitmap) obj2);
        } else if (j3.m.E0(this.f3705i, ".mp4", false)) {
            imageView.setBackgroundColor(Color.parseColor("#000000"));
        }
        return s2.g.f4412a;
    }
}
