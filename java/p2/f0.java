package p2;

import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.nexa_kitsune.amTcc.AmProjectActivity;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AmProjectActivity f4054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Uri f4057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f4058l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AmProjectActivity amProjectActivity, int i4, boolean z3, Uri uri, String str, v2.e eVar) {
        super(eVar);
        this.f4054h = amProjectActivity;
        this.f4055i = i4;
        this.f4056j = z3;
        this.f4057k = uri;
        this.f4058l = str;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new f0(this.f4054h, this.f4055i, this.f4056j, this.f4057k, this.f4058l, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((f0) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) throws Throwable {
        ImageView imageView;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f4053g;
        boolean z3 = this.f4056j;
        AmProjectActivity amProjectActivity = this.f4054h;
        if (i4 != 0) {
            if (i4 == 1) {
                e2.a.m0(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e2.a.m0(obj);
            }
            return s2.g.f4412a;
        }
        e2.a.m0(obj);
        p3.c cVar = k3.v.f3438b;
        e0 e0Var = new e0(amProjectActivity, this.f4058l, null, z3);
        this.f4053g = 1;
        obj = e2.a.o0(cVar, e0Var, this);
        if (obj == aVar) {
            return aVar;
        }
        Bitmap bitmap = (Bitmap) obj;
        int i5 = this.f4055i;
        if (bitmap != null) {
            ImageView imageView2 = (ImageView) amProjectActivity.L.get(new Integer(i5));
            if (imageView2 != null) {
                imageView2.setImageBitmap(bitmap);
            }
            String[] strArr = amProjectActivity.H;
            int length = strArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    i6 = -1;
                    break;
                }
                if (strArr[i6].length() > 0) {
                    break;
                }
                i6++;
            }
            if (i6 == i5) {
                p3.c cVar2 = k3.v.f3438b;
                d0 d0Var = new d0(amProjectActivity, bitmap, null);
                this.f4053g = 2;
                if (e2.a.o0(cVar2, d0Var, this) == aVar) {
                    return aVar;
                }
            }
        } else if (!z3 && (imageView = (ImageView) amProjectActivity.L.get(new Integer(i5))) != null) {
            imageView.setImageURI(this.f4057k);
        }
        return s2.g.f4412a;
    }
}
