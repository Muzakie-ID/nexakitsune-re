package top.niunaijun.blackbox.fake.delegate;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.Instrumentation;
import android.app.UiAutomation;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.UserHandle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import java.lang.reflect.Method;
import java.util.Iterator;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.configuration.AppLifecycleCallback;
import top.niunaijun.blackbox.utils.Reflector;

/* JADX INFO: loaded from: classes.dex */
public class BaseInstrumentationDelegate extends Instrumentation {
    protected Instrumentation mBaseInstrumentation;

    private static Reflector invokeExecStartActivity(Object obj, Class<?>... clsArr) throws NoSuchMethodException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                return Reflector.on(obj.getClass()).method("execStartActivity", clsArr);
            } catch (Exception unused) {
            }
        }
        throw new NoSuchMethodException();
    }

    private void storeResultsForOlderVersions(Bundle bundle) {
        try {
            Method method = Class.forName("top.niunaijun.blackbox.utils.ResultsStorage").getMethod("storeResults", String.class, Bundle.class);
            String str = "results_" + System.currentTimeMillis() + "_" + Process.myPid();
            method.invoke(null, str, bundle);
            Log.d("BaseInstrumentationDelegate", "Stored results with key: " + str);
        } catch (Exception e4) {
            Log.w("BaseInstrumentationDelegate", "Failed to store results in static storage: " + e4.getMessage());
        }
    }

    private void storeResultsInPreferences(Bundle bundle) {
        try {
            Context context = getContext();
            if (context != null) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("instrumentation_results", 0).edit();
                for (String str : bundle.keySet()) {
                    Object obj = bundle.get(str);
                    if (obj instanceof String) {
                        editorEdit.putString(str, (String) obj);
                    } else if (obj instanceof Integer) {
                        editorEdit.putInt(str, ((Integer) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Long) {
                        editorEdit.putLong(str, ((Long) obj).longValue());
                    } else if (obj instanceof Float) {
                        editorEdit.putFloat(str, ((Float) obj).floatValue());
                    }
                }
                editorEdit.putLong("timestamp", System.currentTimeMillis());
                editorEdit.putInt("pid", Process.myPid());
                editorEdit.apply();
                Log.d("BaseInstrumentationDelegate", "Stored results in SharedPreferences");
            }
        } catch (Exception e4) {
            Log.w("BaseInstrumentationDelegate", "Failed to store results in preferences: " + e4.getMessage());
        }
    }

    @Override // android.app.Instrumentation
    public void addMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        this.mBaseInstrumentation.addMonitor(activityMonitor);
    }

    @Override // android.app.Instrumentation
    public void addResults(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.mBaseInstrumentation.addResults(bundle);
            return;
        }
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                this.mBaseInstrumentation.sendStatus(0, bundle);
                storeResultsForOlderVersions(bundle);
                storeResultsInPreferences(bundle);
            } catch (Exception e4) {
                Log.w("BaseInstrumentationDelegate", "Failed to handle results on older Android version: " + e4.getMessage());
            }
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        this.mBaseInstrumentation.callActivityOnCreate(activity, bundle);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        this.mBaseInstrumentation.callActivityOnDestroy(activity);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivityDestroyed(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        this.mBaseInstrumentation.callActivityOnNewIntent(activity, intent);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        this.mBaseInstrumentation.callActivityOnPause(activity);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivityPaused(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        this.mBaseInstrumentation.callActivityOnPostCreate(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        this.mBaseInstrumentation.callActivityOnRestart(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        this.mBaseInstrumentation.callActivityOnRestoreInstanceState(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        this.mBaseInstrumentation.callActivityOnResume(activity);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivityResumed(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) {
        this.mBaseInstrumentation.callActivityOnSaveInstanceState(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        this.mBaseInstrumentation.callActivityOnStart(activity);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivityStarted(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        this.mBaseInstrumentation.callActivityOnStop(activity);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivityStopped(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        this.mBaseInstrumentation.callActivityOnUserLeaving(activity);
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        this.mBaseInstrumentation.callApplicationOnCreate(application);
    }

    @Override // android.app.Instrumentation
    public boolean checkMonitorHit(Instrumentation.ActivityMonitor activityMonitor, int i4) {
        return this.mBaseInstrumentation.checkMonitorHit(activityMonitor, i4);
    }

    @Override // android.app.Instrumentation
    public void endPerformanceSnapshot() {
        this.mBaseInstrumentation.endPerformanceSnapshot();
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i4, Bundle bundle) {
        return (Instrumentation.ActivityResult) invokeExecStartActivity(this.mBaseInstrumentation, Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class).callByCaller(this.mBaseInstrumentation, context, iBinder, iBinder2, activity, intent, Integer.valueOf(i4), bundle);
    }

    @Override // android.app.Instrumentation
    public void finish(int i4, Bundle bundle) {
        this.mBaseInstrumentation.finish(i4, bundle);
    }

    @Override // android.app.Instrumentation
    public Bundle getAllocCounts() {
        return this.mBaseInstrumentation.getAllocCounts();
    }

    @Override // android.app.Instrumentation
    public Bundle getBinderCounts() {
        return this.mBaseInstrumentation.getBinderCounts();
    }

    @Override // android.app.Instrumentation
    public ComponentName getComponentName() {
        return this.mBaseInstrumentation.getComponentName();
    }

    @Override // android.app.Instrumentation
    public Context getContext() {
        return this.mBaseInstrumentation.getContext();
    }

    @Override // android.app.Instrumentation
    public Context getTargetContext() {
        return this.mBaseInstrumentation.getTargetContext();
    }

    @Override // android.app.Instrumentation
    public UiAutomation getUiAutomation() {
        return this.mBaseInstrumentation.getUiAutomation();
    }

    @Override // android.app.Instrumentation
    public boolean invokeContextMenuAction(Activity activity, int i4, int i5) {
        return this.mBaseInstrumentation.invokeContextMenuAction(activity, i4, i5);
    }

    @Override // android.app.Instrumentation
    public boolean invokeMenuActionSync(Activity activity, int i4, int i5) {
        return this.mBaseInstrumentation.invokeMenuActionSync(activity, i4, i5);
    }

    @Override // android.app.Instrumentation
    public boolean isProfiling() {
        return this.mBaseInstrumentation.isProfiling();
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(Class<?> cls, Context context, IBinder iBinder, Application application, Intent intent, ActivityInfo activityInfo, CharSequence charSequence, Activity activity, String str, Object obj) {
        return this.mBaseInstrumentation.newActivity(cls, context, iBinder, application, intent, activityInfo, charSequence, activity, str, obj);
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) {
        return this.mBaseInstrumentation.newApplication(classLoader, str, context);
    }

    @Override // android.app.Instrumentation
    public void onCreate(Bundle bundle) {
        this.mBaseInstrumentation.onCreate(bundle);
    }

    @Override // android.app.Instrumentation
    public void onDestroy() {
        this.mBaseInstrumentation.onDestroy();
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th) {
        return this.mBaseInstrumentation.onException(obj, th);
    }

    @Override // android.app.Instrumentation
    public void onStart() {
        this.mBaseInstrumentation.onStart();
    }

    @Override // android.app.Instrumentation
    public void removeMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        this.mBaseInstrumentation.removeMonitor(activityMonitor);
    }

    @Override // android.app.Instrumentation
    public void runOnMainSync(Runnable runnable) {
        this.mBaseInstrumentation.runOnMainSync(runnable);
    }

    @Override // android.app.Instrumentation
    public void sendCharacterSync(int i4) {
        this.mBaseInstrumentation.sendCharacterSync(i4);
    }

    @Override // android.app.Instrumentation
    public void sendKeyDownUpSync(int i4) {
        this.mBaseInstrumentation.sendKeyDownUpSync(i4);
    }

    @Override // android.app.Instrumentation
    public void sendKeySync(KeyEvent keyEvent) {
        this.mBaseInstrumentation.sendKeySync(keyEvent);
    }

    @Override // android.app.Instrumentation
    public void sendPointerSync(MotionEvent motionEvent) {
        this.mBaseInstrumentation.sendPointerSync(motionEvent);
    }

    @Override // android.app.Instrumentation
    public void sendStatus(int i4, Bundle bundle) {
        this.mBaseInstrumentation.sendStatus(i4, bundle);
    }

    @Override // android.app.Instrumentation
    public void sendStringSync(String str) {
        this.mBaseInstrumentation.sendStringSync(str);
    }

    @Override // android.app.Instrumentation
    public void sendTrackballEventSync(MotionEvent motionEvent) {
        this.mBaseInstrumentation.sendTrackballEventSync(motionEvent);
    }

    @Override // android.app.Instrumentation
    public void setAutomaticPerformanceSnapshots() {
        this.mBaseInstrumentation.setAutomaticPerformanceSnapshots();
    }

    @Override // android.app.Instrumentation
    public void setInTouchMode(boolean z3) {
        this.mBaseInstrumentation.setInTouchMode(z3);
    }

    @Override // android.app.Instrumentation
    public void start() {
        this.mBaseInstrumentation.start();
    }

    @Override // android.app.Instrumentation
    public Activity startActivitySync(Intent intent) {
        return this.mBaseInstrumentation.startActivitySync(intent);
    }

    @Override // android.app.Instrumentation
    public void startAllocCounting() {
        this.mBaseInstrumentation.startAllocCounting();
    }

    @Override // android.app.Instrumentation
    public void startPerformanceSnapshot() {
        this.mBaseInstrumentation.startPerformanceSnapshot();
    }

    @Override // android.app.Instrumentation
    public void startProfiling() {
        this.mBaseInstrumentation.startProfiling();
    }

    @Override // android.app.Instrumentation
    public void stopAllocCounting() {
        this.mBaseInstrumentation.stopAllocCounting();
    }

    @Override // android.app.Instrumentation
    public void stopProfiling() {
        this.mBaseInstrumentation.stopProfiling();
    }

    @Override // android.app.Instrumentation
    public void waitForIdle(Runnable runnable) {
        this.mBaseInstrumentation.waitForIdle(runnable);
    }

    @Override // android.app.Instrumentation
    public void waitForIdleSync() {
        this.mBaseInstrumentation.waitForIdleSync();
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitor(Instrumentation.ActivityMonitor activityMonitor) {
        return this.mBaseInstrumentation.waitForMonitor(activityMonitor);
    }

    @Override // android.app.Instrumentation
    public Activity waitForMonitorWithTimeout(Instrumentation.ActivityMonitor activityMonitor, long j4) {
        return this.mBaseInstrumentation.waitForMonitorWithTimeout(activityMonitor, j4);
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(IntentFilter intentFilter, Instrumentation.ActivityResult activityResult, boolean z3) {
        return this.mBaseInstrumentation.addMonitor(intentFilter, activityResult, z3);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        this.mBaseInstrumentation.callActivityOnPostCreate(activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        this.mBaseInstrumentation.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        this.mBaseInstrumentation.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivitySaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        return this.mBaseInstrumentation.newActivity(classLoader, str, intent);
    }

    @Override // android.app.Instrumentation
    public Instrumentation.ActivityMonitor addMonitor(String str, Instrumentation.ActivityResult activityResult, boolean z3) {
        return this.mBaseInstrumentation.addMonitor(str, activityResult, z3);
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, String str, Intent intent, int i4, Bundle bundle) {
        return (Instrumentation.ActivityResult) invokeExecStartActivity(this.mBaseInstrumentation, Context.class, IBinder.class, IBinder.class, String.class, Intent.class, Integer.TYPE, Bundle.class).callByCaller(this.mBaseInstrumentation, context, iBinder, iBinder2, str, intent, Integer.valueOf(i4), bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        this.mBaseInstrumentation.callActivityOnCreate(activity, bundle, persistableBundle);
        Iterator<AppLifecycleCallback> it = BlackBoxCore.get().getAppLifecycleCallbacks().iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(activity, bundle);
        }
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i4) {
        return (Instrumentation.ActivityResult) invokeExecStartActivity(this.mBaseInstrumentation, Context.class, IBinder.class, IBinder.class, Fragment.class, Intent.class, Integer.TYPE).callByCaller(this.mBaseInstrumentation, context, iBinder, iBinder2, fragment, intent, Integer.valueOf(i4));
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i4) {
        return (Instrumentation.ActivityResult) invokeExecStartActivity(this.mBaseInstrumentation, Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE).callByCaller(this.mBaseInstrumentation, context, iBinder, iBinder2, activity, intent, Integer.valueOf(i4));
    }

    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Fragment fragment, Intent intent, int i4, Bundle bundle) {
        return (Instrumentation.ActivityResult) invokeExecStartActivity(this.mBaseInstrumentation, Context.class, IBinder.class, IBinder.class, Fragment.class, Intent.class, Integer.TYPE, Bundle.class).callByCaller(this.mBaseInstrumentation, context, iBinder, iBinder2, fragment, intent, Integer.valueOf(i4), bundle);
    }

    @TargetApi(17)
    public Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, Activity activity, Intent intent, int i4, Bundle bundle, UserHandle userHandle) {
        return (Instrumentation.ActivityResult) invokeExecStartActivity(this.mBaseInstrumentation, Context.class, IBinder.class, IBinder.class, Activity.class, Intent.class, Integer.TYPE, Bundle.class, UserHandle.class).callByCaller(this.mBaseInstrumentation, context, iBinder, iBinder2, activity, intent, Integer.valueOf(i4), bundle, userHandle);
    }
}
