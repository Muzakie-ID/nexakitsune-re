package o2;

import android.os.Build;
import android.os.Environment;
import android.widget.Toast;
import com.nexa_kitsune.BoxActivity;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public final class u extends d3.h implements c3.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BoxActivity f3874e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(BoxActivity boxActivity, int i4) {
        super(1);
        this.f3873d = i4;
        this.f3874e = boxActivity;
    }

    @Override // c3.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        s2.g gVar = s2.g.f4412a;
        switch (this.f3873d) {
            case 0:
                d((q2) obj);
                break;
            default:
                d((q2) obj);
                break;
        }
        return gVar;
    }

    public final void d(q2 q2Var) {
        boolean zIsExternalStorageManager;
        int i4 = this.f3873d;
        BoxActivity boxActivity = this.f3874e;
        switch (i4) {
            case 0:
                g2.j.q(q2Var, "tool");
                if (!g2.j.d(q2Var.f3830a, "AddVirtual")) {
                    String str = q2Var.f3835f;
                    if (str != null) {
                        int i5 = BoxActivity.f1094x;
                        boxActivity.p(str, q2Var.f3831b);
                    }
                } else {
                    int i6 = BoxActivity.f1094x;
                    if (Build.VERSION.SDK_INT >= 30) {
                        boxActivity.getClass();
                        zIsExternalStorageManager = Environment.isExternalStorageManager();
                    } else {
                        zIsExternalStorageManager = boxActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
                    }
                    if (!zIsExternalStorageManager) {
                        Toast.makeText(boxActivity, "Aktifkan izin 'Akses Semua File' dulu sebelum menambah aplikasi virtual.", 1).show();
                        boxActivity.q();
                    } else {
                        Toast.makeText(boxActivity, "Memuat daftar aplikasi...", 0).show();
                        e2.a.H(g2.j.P(boxActivity), k3.v.f3438b, new z(boxActivity, null), 2);
                    }
                }
                break;
            default:
                g2.j.q(q2Var, "tool");
                String str2 = q2Var.f3835f;
                if (str2 != null) {
                    int i7 = BoxActivity.f1094x;
                    boxActivity.getClass();
                    BlackBoxCore blackBoxCore = BlackBoxCore.get();
                    boolean zIsInstalled = blackBoxCore.isInstalled(str2, 0);
                    String str3 = q2Var.f3831b;
                    if (!zIsInstalled) {
                        Toast.makeText(boxActivity, str3 + " belum di-clone", 0).show();
                    } else {
                        f.i iVar = new f.i(boxActivity);
                        iVar.b(str3);
                        k kVar = new k(boxActivity, str2, str3, blackBoxCore);
                        f.e eVar = (f.e) iVar.f1469b;
                        eVar.f1388j = new String[]{"Buka Aplikasi", "Hentikan Paksa (Force Stop)", "Hapus dari Virtual (Uninstall)"};
                        eVar.f1390l = kVar;
                        iVar.a().show();
                    }
                }
                break;
        }
    }
}
