package o2;

import android.content.SharedPreferences;
import android.widget.Toast;
import com.nexa_kitsune.SettingsActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsActivity f3756d;

    public /* synthetic */ k2(SettingsActivity settingsActivity, int i4) {
        this.f3755c = i4;
        this.f3756d = settingsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f3755c;
        SettingsActivity settingsActivity = this.f3756d;
        switch (i4) {
            case 0:
                SettingsActivity.p(settingsActivity);
                break;
            case 1:
                SettingsActivity.q(settingsActivity);
                break;
            default:
                int i5 = SettingsActivity.B;
                g2.j.q(settingsActivity, "this$0");
                ((SharedPreferences) settingsActivity.A.a()).edit().putBoolean("IS_ROOT_MODE", false).apply();
                settingsActivity.r();
                Toast.makeText(settingsActivity, "Mode Non-Root (Virtual) aktif!", 0).show();
                break;
        }
    }
}
