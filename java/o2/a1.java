package o2;

import android.media.MediaScannerConnection;
import com.nexa_kitsune.HomeActivity;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f3633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(HomeActivity homeActivity, v2.e eVar) {
        super(eVar);
        this.f3633h = homeActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new a1(this.f3633h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((a1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    @Override // x2.a
    public final Object h(Object obj) {
        File[] fileArrListFiles;
        String str = "getName(...)";
        HomeActivity homeActivity = this.f3633h;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3632g;
        s2.g gVar = s2.g.f4412a;
        try {
            if (i4 == 0) {
                e2.a.m0(obj);
                File file = new File("/storage/emulated/0/Android/data/" + homeActivity.getPackageName() + "/files/blackbox/storage/emulated/0/DCIM/Camera");
                if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                    return gVar;
                }
                File file2 = new File("/storage/emulated/0/DCIM/Camera");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                ArrayList arrayList = new ArrayList();
                int length = fileArrListFiles.length;
                boolean z3 = false;
                int i5 = 0;
                while (i5 < length) {
                    File file3 = fileArrListFiles[i5];
                    if (file3.isFile()) {
                        String name = file3.getName();
                        g2.j.p(name, str);
                        if (j3.m.E0(name, ".tmp", z3)) {
                            str = str;
                            fileArrListFiles = fileArrListFiles;
                            i5 = i5;
                        } else {
                            File file4 = new File(file2, file3.getName());
                            if (file4.exists()) {
                                String name2 = file3.getName();
                                g2.j.p(name2, str);
                                String strB1 = j3.m.b1(name2, ".", name2);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String name3 = file3.getName();
                                g2.j.p(name3, str);
                                file4 = new File(file2, strB1 + "_" + jCurrentTimeMillis + "." + j3.m.X0(name3, '.', ""));
                            }
                            if (!file3.renameTo(file4)) {
                                b3.k.w0(file3, file4);
                                file3.delete();
                            }
                            if (file4.exists()) {
                                String absolutePath = file4.getAbsolutePath();
                                g2.j.p(absolutePath, "getAbsolutePath(...)");
                                arrayList.add(absolutePath);
                            }
                        }
                    } else {
                        str = str;
                        fileArrListFiles = fileArrListFiles;
                        i5 = i5;
                    }
                    i5++;
                    str = str;
                    fileArrListFiles = fileArrListFiles;
                    z3 = false;
                }
                if (!arrayList.isEmpty()) {
                    MediaScannerConnection.scanFile(homeActivity.getApplicationContext(), (String[]) arrayList.toArray(new String[0]), null, null);
                    p3.d dVar = k3.v.f3437a;
                    k3.t0 t0Var = o3.m.f3951a;
                    z0 z0Var = new z0(homeActivity, arrayList, null);
                    this.f3632g = 1;
                    if (e2.a.o0(t0Var, z0Var, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e2.a.m0(obj);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return gVar;
    }
}
