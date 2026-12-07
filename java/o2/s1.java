package o2;

import com.nexa_kitsune.DraftCleaner;
import com.nexa_kitsune.NexSyncActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f3855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ NexSyncActivity f3856j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(String str, String str2, NexSyncActivity nexSyncActivity, v2.e eVar) {
        super(eVar);
        this.f3854h = str;
        this.f3855i = str2;
        this.f3856j = nexSyncActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new s1(this.f3854h, this.f3855i, this.f3856j, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((s1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3853g;
        NexSyncActivity nexSyncActivity = this.f3856j;
        try {
            if (i4 == 0) {
                e2.a.m0(obj);
                String strH = androidx.lifecycle.x.h(new StringBuilder("/data/data/com.lemon.lvoverseas/files/tem_projects_root/"), this.f3854h, "/template.json");
                StringBuilder sb = new StringBuilder("/data/data/com.lemon.lvoverseas/files/newdrafts/");
                String str = this.f3855i;
                sb.append(str);
                sb.append("/");
                sb.append(str);
                sb.append(".json");
                String string = sb.toString();
                String strNativeReadRootFile = nexSyncActivity.nativeReadRootFile(strH);
                String strNativeReadRootFile2 = nexSyncActivity.nativeReadRootFile(string);
                if (strNativeReadRootFile.length() == 0 || strNativeReadRootFile2.length() == 0) {
                    throw new Exception("Gagal membaca file JSON");
                }
                String strNativeJalankanTransplantasi = nexSyncActivity.nativeJalankanTransplantasi(strNativeReadRootFile, strNativeReadRootFile2);
                if (strNativeJalankanTransplantasi.length() == 0) {
                    throw new Exception("Parsing JSON di Native gagal");
                }
                File file = new File(nexSyncActivity.getCacheDir(), "temp_nexsync.json");
                e2.a.p0(file, strNativeJalankanTransplantasi);
                String absolutePath = file.getAbsolutePath();
                g2.j.p(absolutePath, "getAbsolutePath(...)");
                boolean zNativeExecuteSync = nexSyncActivity.nativeExecuteSync(absolutePath, str);
                d3.k kVar = new d3.k();
                if (zNativeExecuteSync) {
                    kVar.f1318c = DraftCleaner.f1118a.bersihkanDraftNative();
                }
                p3.d dVar = k3.v.f3437a;
                k3.t0 t0Var = o3.m.f3951a;
                q1 q1Var = new q1(zNativeExecuteSync, kVar, nexSyncActivity, null);
                this.f3853g = 1;
                if (e2.a.o0(t0Var, q1Var, this) == aVar) {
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
            r1 r1Var = new r1(nexSyncActivity, e4, null);
            this.f3853g = 2;
            if (e2.a.o0(t0Var2, r1Var, this) == aVar) {
                return aVar;
            }
        }
        return s2.g.f4412a;
    }
}
