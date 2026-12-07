package top.niunaijun.blackbox.utils.compat;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import black.android.app.BRActivity;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRIActivityManager;
import black.android.app.BRIActivityManagerL;
import black.android.app.BRIActivityManagerN;

/* JADX INFO: loaded from: classes.dex */
public class ActivityManagerCompat {
    public static final int INTENT_SENDER_ACTIVITY = 2;
    public static final int INTENT_SENDER_ACTIVITY_RESULT = 3;
    public static final int INTENT_SENDER_BROADCAST = 1;
    public static final int INTENT_SENDER_SERVICE = 4;
    public static final int SERVICE_DONE_EXECUTING_ANON = 0;
    public static final int SERVICE_DONE_EXECUTING_START = 1;
    public static final int SERVICE_DONE_EXECUTING_STOP = 2;
    public static final int START_FLAG_DEBUG = 2;
    public static final int START_FLAG_NATIVE_DEBUGGING = 8;
    public static final int START_FLAG_TRACK_ALLOCATION = 4;
    public static final int USER_OP_SUCCESS = 0;

    public static boolean finishActivity(IBinder iBinder, int i4, Intent intent) {
        return Build.VERSION.SDK_INT >= 24 ? BRIActivityManagerN.get(BRActivityManagerNative.get().getDefault()).finishActivity(iBinder, i4, intent, 0).booleanValue() : BRIActivityManagerL.get(BRActivityManagerNative.get().getDefault()).finishActivity(iBinder, i4, intent, false).booleanValue();
    }

    public static void setActivityOrientation(Activity activity, int i4) {
        try {
            activity.setRequestedOrientation(i4);
        } catch (Throwable th) {
            th.printStackTrace();
            Activity activityMParent = BRActivity.get(activity).mParent();
            while (true) {
                Activity activityMParent2 = BRActivity.get(activityMParent).mParent();
                if (activityMParent2 == null) {
                    try {
                        BRIActivityManager.get(BRActivityManagerNative.get().getDefault()).setRequestedOrientation(BRActivity.get(activityMParent).mToken(), i4);
                        return;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return;
                    }
                }
                activityMParent = activityMParent2;
            }
        }
    }
}
