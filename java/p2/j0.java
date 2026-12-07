package p2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f4084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f4085k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AmProjectActivity amProjectActivity, int i4, String str, boolean z3, v2.e eVar) {
        super(eVar);
        this.f4082h = amProjectActivity;
        this.f4083i = i4;
        this.f4084j = str;
        this.f4085k = z3;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new j0(this.f4082h, this.f4083i, this.f4084j, this.f4085k, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((j0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) throws Throwable {
        ImageView imageView;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f4081g;
        AmProjectActivity amProjectActivity = this.f4082h;
        if (i4 == 0) {
            e2.a.m0(obj);
            p3.c cVar = k3.v.f3438b;
            i0 i0Var = new i0(amProjectActivity, this.f4084j, null, this.f4085k);
            this.f4081g = 1;
            obj = e2.a.o0(cVar, i0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && (imageView = (ImageView) amProjectActivity.L.get(new Integer(this.f4083i))) != null) {
            imageView.setImageBitmap(bitmap);
        }
        return s2.g.f4412a;
    }
}
