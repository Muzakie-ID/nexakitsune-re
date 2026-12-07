package o2;

import com.nexa_kitsune.MediaHelper;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f3721g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(String str, v2.e eVar) {
        super(eVar);
        this.f3721g = str;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new h1(this.f3721g, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        h1 h1Var = (h1) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        h1Var.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        StringBuilder sb = new StringBuilder("/data/data/com.lemon.lvoverseas/files/newdrafts/");
        String str = this.f3721g;
        sb.append(str);
        sb.append("/");
        sb.append(str);
        sb.append(".json");
        String string = sb.toString();
        MediaHelper mediaHelper = MediaHelper.f1140a;
        String strNativeReadRootFile = mediaHelper.nativeReadRootFile(string);
        if (strNativeReadRootFile.length() > 0 && !j3.m.U0(strNativeReadRootFile, "ERROR")) {
            MediaHelper.f1141b = str;
            MediaHelper.f1142c = strNativeReadRootFile;
            MediaHelper.f1143d = mediaHelper.nativeGetMediaPaths(strNativeReadRootFile);
        }
        return s2.g.f4412a;
    }
}
