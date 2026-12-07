package o2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.nexa_kitsune.MediaHelper;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ImageView f3715j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(String str, Context context, ImageView imageView, v2.e eVar) {
        super(eVar);
        this.f3713h = str;
        this.f3714i = context;
        this.f3715j = imageView;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new g1(this.f3713h, this.f3714i, this.f3715j, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((g1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3712g;
        if (i4 == 0) {
            e2.a.m0(obj);
            d3.m mVar = new d3.m();
            String str = this.f3713h;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
            mVar.f1320c = bitmapDecodeFile;
            if (bitmapDecodeFile == null && !j3.m.D0(str, ".mp4", false)) {
                try {
                    File file = new File(this.f3714i.getCacheDir(), "preview_img_" + str.hashCode() + ".jpg");
                    if (!file.exists() || file.length() == 0) {
                        MediaHelper.f1140a.nativeExecuteRoot("su -mm -c 'cat \"" + str + "\" > \"" + file.getAbsolutePath() + "\"'");
                    }
                    mVar.f1320c = BitmapFactory.decodeFile(file.getAbsolutePath());
                } catch (Exception unused) {
                }
            }
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            f1 f1Var = new f1(mVar, this.f3715j, str, null);
            this.f3712g = 1;
            if (e2.a.o0(t0Var, f1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2.a.m0(obj);
        }
        return s2.g.f4412a;
    }
}
