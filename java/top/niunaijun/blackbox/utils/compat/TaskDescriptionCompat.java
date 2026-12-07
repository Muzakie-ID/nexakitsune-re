package top.niunaijun.blackbox.utils.compat;

import android.app.ActivityManager;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.Locale;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class TaskDescriptionCompat {
    public static ActivityManager.TaskDescription fix(ActivityManager.TaskDescription taskDescription) {
        return (taskDescription.getLabel() == null || taskDescription.getIcon() == null) ? new ActivityManager.TaskDescription(getTaskDescriptionLabel(BlackBoxCore.getUserId(), getApplicationLabel()), (Bitmap) null, taskDescription.getPrimaryColor()) : taskDescription;
    }

    private static Drawable getApplicationIcon() {
        return null;
    }

    private static CharSequence getApplicationLabel() {
        try {
            PackageManager packageManager = BlackBoxCore.getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(BlackBoxCore.getAppPackageName(), 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static String getTaskDescriptionLabel(int i4, CharSequence charSequence) {
        return String.format(Locale.CHINA, "[B%d]%s", Integer.valueOf(i4), charSequence);
    }
}
