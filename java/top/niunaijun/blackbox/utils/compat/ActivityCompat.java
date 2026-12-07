package top.niunaijun.blackbox.utils.compat;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import black.android.app.BRActivity;
import black.com.android.internal.BRRstyleable;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.utils.DrawableUtils;

/* JADX INFO: loaded from: classes.dex */
public class ActivityCompat {
    public static void fix(Activity activity) {
        Bitmap bitmapDrawableToBitmap;
        BRActivity.get(activity).mActivityInfo();
        Context baseContext = activity.getBaseContext();
        try {
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(BRRstyleable.get().Window());
            if (typedArrayObtainStyledAttributes != null) {
                if (typedArrayObtainStyledAttributes.getBoolean(BRRstyleable.get().Window_windowShowWallpaper().intValue(), false)) {
                    activity.getWindow().setBackgroundDrawable(WallpaperManager.getInstance(activity).getDrawable());
                }
                if (typedArrayObtainStyledAttributes.getBoolean(BRRstyleable.get().Window_windowFullscreen().intValue(), false)) {
                    activity.getWindow().addFlags(1024);
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        Intent intent = activity.getIntent();
        ApplicationInfo applicationInfo = baseContext.getApplicationInfo();
        PackageManager packageManager = activity.getPackageManager();
        if (intent == null || !activity.isTaskRoot()) {
            return;
        }
        try {
            String taskDescriptionLabel = TaskDescriptionCompat.getTaskDescriptionLabel(BlackBoxCore.getUserId(), applicationInfo.loadLabel(packageManager));
            Drawable activityIcon = getActivityIcon(activity);
            if (activityIcon != null) {
                int launcherLargeIconSize = ((ActivityManager) baseContext.getSystemService("activity")).getLauncherLargeIconSize();
                bitmapDrawableToBitmap = DrawableUtils.drawableToBitmap(activityIcon, launcherLargeIconSize, launcherLargeIconSize);
            } else {
                bitmapDrawableToBitmap = null;
            }
            activity.setTaskDescription(new ActivityManager.TaskDescription(taskDescriptionLabel, bitmapDrawableToBitmap));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private static Drawable getActivityIcon(Activity activity) {
        PackageManager packageManager = activity.getPackageManager();
        try {
            Drawable activityIcon = packageManager.getActivityIcon(activity.getComponentName());
            if (activityIcon != null) {
                return activityIcon;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return activity.getApplicationInfo().loadIcon(packageManager);
    }
}
