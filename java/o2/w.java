package o2;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.nexa_kitsune.BoxActivity;
import java.util.ArrayList;
import java.util.Iterator;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class w extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3889h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(BoxActivity boxActivity, v2.e eVar) {
        super(eVar);
        this.f3889h = boxActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new w(this.f3889h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((w) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        BoxActivity boxActivity = this.f3889h;
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3888g;
        if (i4 == 0) {
            e2.a.m0(obj);
            int i5 = 0;
            ArrayList arrayListQ = e2.a.Q(new q2("Virtual_com.lemon.lvoverseas", "CapCut", R.drawable.ic_capcut, null, "com.lemon.lvoverseas", 24));
            try {
                PackageManager packageManager = boxActivity.getPackageManager();
                Iterator<ApplicationInfo> it = BlackBoxCore.get().getInstalledApplications(0, 0).iterator();
                while (it.hasNext()) {
                    String str = it.next().packageName;
                    if (!g2.j.d(str, "com.lemon.lvoverseas") && !g2.j.d(str, boxActivity.getPackageName())) {
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, i5);
                            g2.j.p(applicationInfo, "getApplicationInfo(...)");
                            arrayListQ.add(new q2("Virtual_" + str, packageManager.getApplicationLabel(applicationInfo).toString(), 0, packageManager.getApplicationIcon(applicationInfo), str, 12));
                        } catch (Exception unused) {
                        }
                        i5 = 0;
                    }
                }
            } catch (Throwable unused2) {
            }
            arrayListQ.add(new q2("AddVirtual", "Tambah", android.R.drawable.ic_input_add, null, null, 56));
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            v vVar = new v(boxActivity, arrayListQ, null);
            this.f3888g = 1;
            if (e2.a.o0(t0Var, vVar, this) == aVar) {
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
