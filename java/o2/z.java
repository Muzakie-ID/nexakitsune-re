package o2;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.nexa_kitsune.BoxActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3913h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(BoxActivity boxActivity, v2.e eVar) {
        super(eVar);
        this.f3913h = boxActivity;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new z(this.f3913h, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((z) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) {
        w2.a aVar = w2.a.f4952c;
        int i4 = this.f3912g;
        if (i4 == 0) {
            e2.a.m0(obj);
            BoxActivity boxActivity = this.f3913h;
            PackageManager packageManager = boxActivity.getPackageManager();
            List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
            g2.j.p(installedApplications, "getInstalledApplications(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : installedApplications) {
                ApplicationInfo applicationInfo = (ApplicationInfo) obj2;
                if (packageManager.getLaunchIntentForPackage(applicationInfo.packageName) != null && !g2.j.d(applicationInfo.packageName, boxActivity.getPackageName())) {
                    arrayList.add(obj2);
                }
            }
            List listB0 = t2.j.B0(arrayList, new r.f(2, packageManager));
            ArrayList arrayList2 = new ArrayList(b3.k.t0(listB0, 10));
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                arrayList2.add(packageManager.getApplicationLabel((ApplicationInfo) it.next()).toString());
            }
            String[] strArr = (String[]) arrayList2.toArray(new String[0]);
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            y yVar = new y(boxActivity, strArr, listB0, null);
            this.f3912g = 1;
            if (e2.a.o0(t0Var, yVar, this) == aVar) {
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
