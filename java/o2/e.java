package o2;

import com.nexa_kitsune.AutoJJActivity;
import com.nexa_kitsune.DraftCleaner;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class e extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AutoJJActivity f3686j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, String str2, AutoJJActivity autoJJActivity, v2.e eVar) {
        super(eVar);
        this.f3684h = str;
        this.f3685i = str2;
        this.f3686j = autoJJActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new e(this.f3684h, this.f3685i, this.f3686j, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((e) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        String str = this.f3685i;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3683g;
        AutoJJActivity autoJJActivity = this.f3686j;
        try {
            if (i4 == 0) {
                e2.a.m0(obj);
                String str2 = this.f3684h;
                String strNativeReadRootFile = autoJJActivity.nativeReadRootFile("/data/data/com.lemon.lvoverseas/files/newdrafts/" + str2 + "/" + str2 + ".json");
                String strNativeReadRootFile2 = autoJJActivity.nativeReadRootFile("/data/data/com.lemon.lvoverseas/files/newdrafts/" + str + "/" + str + ".json");
                if (strNativeReadRootFile.length() == 0 || j3.m.U0(strNativeReadRootFile, "ERROR") || strNativeReadRootFile2.length() == 0 || j3.m.U0(strNativeReadRootFile2, "ERROR")) {
                    throw new Exception("Gagal membaca file JSON draf sumber atau target.");
                }
                String strNativeJalankanSinkronisasi = autoJJActivity.nativeJalankanSinkronisasi(strNativeReadRootFile, strNativeReadRootFile2);
                if (j3.m.U0(strNativeJalankanSinkronisasi, "ERROR")) {
                    throw new Exception(strNativeJalankanSinkronisasi);
                }
                File file = new File(autoJJActivity.getCacheDir(), "temp_autojj.json");
                e2.a.p0(file, strNativeJalankanSinkronisasi);
                String absolutePath = file.getAbsolutePath();
                g2.j.p(absolutePath, "getAbsolutePath(...)");
                boolean zNativeExecuteSync = autoJJActivity.nativeExecuteSync(absolutePath, str);
                d3.k kVar = new d3.k();
                if (zNativeExecuteSync) {
                    kVar.f1318c = DraftCleaner.f1118a.bersihkanDraftNative();
                }
                p3.d dVar = k3.v.f3437a;
                k3.t0 t0Var = o3.m.f3951a;
                c cVar = new c(zNativeExecuteSync, kVar, autoJJActivity, null);
                this.f3683g = 1;
                if (e2.a.o0(t0Var, cVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1 && i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e2.a.m0(obj);
            }
        } catch (Exception e4) {
            p3.d dVar2 = k3.v.f3437a;
            k3.t0 t0Var2 = o3.m.f3951a;
            d dVar3 = new d(autoJJActivity, e4, null);
            this.f3683g = 2;
            if (e2.a.o0(t0Var2, dVar3, this) == aVar) {
                return aVar;
            }
        }
        return s2.g.f4412a;
    }
}
