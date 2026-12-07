package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import d1.e;
import f.r0;
import g2.j;
import java.io.File;
import l.a;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            e.p(context, new a(2), new r0(23, this), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if (!"WRITE_SKIP_FILE".equals(string)) {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        r0 r0Var = new r0(23, this);
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        new d1.a(11, 1, r0Var, null).run();
                        return;
                    }
                    return;
                }
                r0 r0Var2 = new r0(23, this);
                try {
                    e.d(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                    new d1.a(10, 1, r0Var2, null).run();
                    return;
                } catch (PackageManager.NameNotFoundException e4) {
                    new d1.a(7, 1, r0Var2, e4).run();
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            r0 r0Var3 = new r0(23, this);
            if (Build.VERSION.SDK_INT < 24) {
                r0Var3.n(13, null);
                return;
            } else {
                Process.sendSignal(Process.myPid(), 10);
                r0Var3.n(12, null);
                return;
            }
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        r0 r0Var4 = new r0(23, this);
        if (!"DROP_SHADER_CACHE".equals(string2)) {
            r0Var4.n(16, null);
            return;
        }
        if (j.D(Build.VERSION.SDK_INT >= 24 ? context.createDeviceProtectedStorageContext().getCodeCacheDir() : context.getCodeCacheDir())) {
            r0Var4.n(14, null);
        } else {
            r0Var4.n(15, null);
        }
    }
}
