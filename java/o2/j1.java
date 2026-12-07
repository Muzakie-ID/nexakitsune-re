package o2;

import android.app.Dialog;
import android.content.Context;
import com.nexa_kitsune.MediaHelper;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Dialog f3743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f3744j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(String str, Dialog dialog, Context context, v2.e eVar) {
        super(eVar);
        this.f3742h = str;
        this.f3743i = dialog;
        this.f3744j = context;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new j1(this.f3742h, this.f3743i, this.f3744j, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((j1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3741g;
        if (i4 == 0) {
            e2.a.m0(obj);
            StringBuilder sb = new StringBuilder("/data/data/com.lemon.lvoverseas/files/newdrafts/");
            String str = this.f3742h;
            sb.append(str);
            sb.append("/");
            sb.append(str);
            sb.append(".json");
            String string = sb.toString();
            MediaHelper mediaHelper = MediaHelper.f1140a;
            String strNativeReadRootFile = mediaHelper.nativeReadRootFile(string);
            String[] strArrNativeGetMediaPaths = mediaHelper.nativeGetMediaPaths(strNativeReadRootFile);
            MediaHelper.f1141b = str;
            MediaHelper.f1142c = strNativeReadRootFile;
            MediaHelper.f1143d = strArrNativeGetMediaPaths;
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            i1 i1Var = new i1(strArrNativeGetMediaPaths, this.f3743i, this.f3744j, null);
            this.f3741g = 1;
            if (e2.a.o0(t0Var, i1Var, this) == aVar) {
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
