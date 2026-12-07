package top.niunaijun.blackbox.core.system.am;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import black.android.app.BRActivityManagerNative;
import black.android.app.BRIActivityManager;
import black.com.android.internal.BRRstyleable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.system.BProcessManagerService;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.core.system.ProcessRecord;
import top.niunaijun.blackbox.core.system.pm.BPackageManagerService;
import top.niunaijun.blackbox.core.system.pm.PackageManagerCompat;
import top.niunaijun.blackbox.proxy.ProxyActivity;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import top.niunaijun.blackbox.proxy.record.ProxyActivityRecord;
import top.niunaijun.blackbox.utils.ComponentUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class ActivityStack {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int LAUNCH_TIME_OUT = 0;
    public static final String TAG = "ActivityStack";
    private final Map<Integer, TaskRecord> mTasks = new LinkedHashMap();
    private final Set<ActivityRecord> mLaunchingActivities = new HashSet();
    private final Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: top.niunaijun.blackbox.core.system.am.ActivityStack.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ActivityRecord activityRecord;
            if (message.what == 0 && (activityRecord = (ActivityRecord) message.obj) != null) {
                ActivityStack.this.mLaunchingActivities.remove(activityRecord);
            }
        }
    };
    private final ActivityManager mAms = (ActivityManager) BlackBoxCore.getContext().getSystemService("activity");

    private void deliverNewIntentLocked(ActivityRecord activityRecord, Intent intent) {
        try {
            activityRecord.processRecord.bActivityThread.handleNewIntent(activityRecord.token, intent);
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    private ActivityRecord findActivityRecordByComponentName(int i4, ComponentName componentName) {
        ActivityRecord activityRecord = null;
        for (TaskRecord taskRecord : this.mTasks.values()) {
            if (i4 == taskRecord.userId) {
                for (ActivityRecord activityRecord2 : taskRecord.activities) {
                    if (activityRecord2.component.equals(componentName)) {
                        activityRecord = activityRecord2;
                        break;
                    }
                }
            }
        }
        return activityRecord;
    }

    private ActivityRecord findActivityRecordByToken(int i4, IBinder iBinder) {
        ActivityRecord activityRecord = null;
        if (iBinder != null) {
            for (TaskRecord taskRecord : this.mTasks.values()) {
                if (i4 == taskRecord.userId) {
                    for (ActivityRecord activityRecord2 : taskRecord.activities) {
                        if (activityRecord2.token == iBinder) {
                            activityRecord = activityRecord2;
                            break;
                        }
                    }
                }
            }
        }
        return activityRecord;
    }

    private TaskRecord findTaskRecordByTaskAffinityLocked(int i4, String str) {
        synchronized (this.mTasks) {
            try {
                for (TaskRecord taskRecord : this.mTasks.values()) {
                    if (i4 == taskRecord.userId && taskRecord.taskAffinity.equals(str)) {
                        return taskRecord;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private TaskRecord findTaskRecordByTokenLocked(int i4, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                for (TaskRecord taskRecord : this.mTasks.values()) {
                    if (i4 == taskRecord.userId) {
                        Iterator<ActivityRecord> it = taskRecord.activities.iterator();
                        while (it.hasNext()) {
                            if (it.next().token == iBinder) {
                                return taskRecord;
                            }
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void finishAllActivity(int i4) {
        Iterator<TaskRecord> it = this.mTasks.values().iterator();
        while (it.hasNext()) {
            for (ActivityRecord activityRecord : it.next().activities) {
                if (activityRecord.userId == i4 && activityRecord.finished) {
                    try {
                        activityRecord.processRecord.bActivityThread.finishActivity(activityRecord.token);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }
    }

    private Intent getStartStubActivityIntentInner(Intent intent, int i4, int i5, ProxyActivityRecord proxyActivityRecord, ActivityInfo activityInfo) {
        Intent intent2 = new Intent();
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            Resources resources = PackageManagerCompat.getResources(BlackBoxCore.getContext(), activityInfo.applicationInfo);
            int i6 = activityInfo.theme;
            if (i6 == 0) {
                i6 = activityInfo.applicationInfo.theme;
            }
            typedArrayObtainStyledAttributes = resources.newTheme().obtainStyledAttributes(i6, BRRstyleable.get().Window());
            boolean z3 = typedArrayObtainStyledAttributes.getBoolean(BRRstyleable.get().Window_windowIsTranslucent().intValue(), $assertionsDisabled);
            if (z3) {
                intent2.setComponent(new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.TransparentProxyActivity(i4)));
            } else {
                intent2.setComponent(new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.getProxyActivity(i4)));
            }
            Slog.d(TAG, activityInfo + ", windowIsTranslucent: " + z3);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                intent2.setComponent(new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.getProxyActivity(i4)));
                if (typedArrayObtainStyledAttributes != null) {
                }
                ProxyActivityRecord.saveStub(intent2, intent, proxyActivityRecord.mActivityInfo, proxyActivityRecord.mActivityRecord, proxyActivityRecord.mUserId);
                return intent2;
            } catch (Throwable th2) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th2;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        ProxyActivityRecord.saveStub(intent2, intent, proxyActivityRecord.mActivityInfo, proxyActivityRecord.mActivityRecord, proxyActivityRecord.mUserId);
        return intent2;
    }

    private ActivityRecord getTopActivityRecord() {
        synchronized (this.mTasks) {
            synchronizeTasks();
        }
        LinkedList linkedList = new LinkedList(this.mTasks.values());
        if (linkedList.isEmpty()) {
            return null;
        }
        return ((TaskRecord) linkedList.get(linkedList.size() - 1)).getTopActivityRecord();
    }

    private int realStartActivityLocked(IInterface iInterface, Intent intent, String str, IBinder iBinder, String str2, int i4, int i5, Bundle bundle) {
        try {
            BRIActivityManager.get(BRActivityManagerNative.get().getDefault()).startActivity(iInterface, BlackBoxCore.getHostPkg(), intent, str, iBinder, str2, i4, i5 & (-15), null, bundle);
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    private int startActivityInNewTaskLocked(int i4, Intent intent, ActivityInfo activityInfo, IBinder iBinder, int i5) {
        Intent intentStartActivityProcess = startActivityProcess(i4, intent, activityInfo, newActivityRecord(intent, activityInfo, iBinder, i4));
        intentStartActivityProcess.addFlags(134217728);
        intentStartActivityProcess.addFlags(524288);
        intentStartActivityProcess.addFlags(268435456);
        intentStartActivityProcess.addFlags(i5);
        BlackBoxCore.getContext().startActivity(intentStartActivityProcess);
        return 0;
    }

    private int startActivityInSourceTask(Intent intent, String str, IBinder iBinder, String str2, int i4, int i5, Bundle bundle, int i6, ActivityRecord activityRecord, ActivityInfo activityInfo, int i7) {
        Intent intentStartActivityProcess = startActivityProcess(i6, intent, activityInfo, newActivityRecord(intent, activityInfo, iBinder, i6));
        intentStartActivityProcess.setAction(UUID.randomUUID().toString());
        intentStartActivityProcess.addFlags(i7);
        if (iBinder == null) {
            intentStartActivityProcess.addFlags(268435456);
        }
        return realStartActivityLocked(activityRecord.processRecord.appThread, intentStartActivityProcess, str, iBinder, str2, i4, i5, bundle);
    }

    private Intent startActivityProcess(int i4, Intent intent, ActivityInfo activityInfo, ActivityRecord activityRecord) {
        ProxyActivityRecord proxyActivityRecord = new ProxyActivityRecord(i4, activityInfo, intent, activityRecord);
        ProcessRecord processRecordStartProcessLocked = BProcessManagerService.get().startProcessLocked(activityInfo.packageName, activityInfo.processName, i4, -1, Binder.getCallingPid());
        if (processRecordStartProcessLocked != null) {
            return getStartStubActivityIntentInner(intent, processRecordStartProcessLocked.bpid, i4, proxyActivityRecord, activityInfo);
        }
        throw new RuntimeException("Unable to create process, name:" + activityInfo.name);
    }

    private void synchronizeTasks() {
        List<ActivityManager.RecentTaskInfo> recentTasks = this.mAms.getRecentTasks(100, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int size = recentTasks.size() - 1; size >= 0; size--) {
            ActivityManager.RecentTaskInfo recentTaskInfo = recentTasks.get(size);
            TaskRecord taskRecord = this.mTasks.get(Integer.valueOf(recentTaskInfo.id));
            if (taskRecord != null) {
                linkedHashMap.put(Integer.valueOf(recentTaskInfo.id), taskRecord);
            }
        }
        this.mTasks.clear();
        this.mTasks.putAll(linkedHashMap);
    }

    public boolean containsFlag(Intent intent, int i4) {
        if ((intent.getFlags() & i4) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public ComponentName getCallingActivity(IBinder iBinder, int i4) {
        ActivityRecord activityRecordFindActivityRecordByToken;
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken2 = findActivityRecordByToken(i4, iBinder);
                return (activityRecordFindActivityRecordByToken2 == null || (activityRecordFindActivityRecordByToken = findActivityRecordByToken(i4, activityRecordFindActivityRecordByToken2.resultTo)) == null) ? new ComponentName(BlackBoxCore.getHostPkg(), ProxyActivity.P0.class.getName()) : activityRecordFindActivityRecordByToken.component;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getCallingPackage(IBinder iBinder, int i4) {
        ActivityRecord activityRecordFindActivityRecordByToken;
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken2 = findActivityRecordByToken(i4, iBinder);
                return (activityRecordFindActivityRecordByToken2 == null || (activityRecordFindActivityRecordByToken = findActivityRecordByToken(i4, activityRecordFindActivityRecordByToken2.resultTo)) == null) ? BlackBoxCore.getHostPkg() : activityRecordFindActivityRecordByToken.info.packageName;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ActivityRecord newActivityRecord(Intent intent, ActivityInfo activityInfo, IBinder iBinder, int i4) {
        ActivityRecord activityRecordCreate = ActivityRecord.create(intent, activityInfo, iBinder, i4);
        synchronized (this.mLaunchingActivities) {
            this.mLaunchingActivities.add(activityRecordCreate);
            this.mHandler.sendMessageDelayed(Message.obtain(this.mHandler, 0, activityRecordCreate), 2000L);
        }
        return activityRecordCreate;
    }

    public void onActivityCreated(ProcessRecord processRecord, int i4, IBinder iBinder, ActivityRecord activityRecord) {
        synchronized (this.mLaunchingActivities) {
            this.mLaunchingActivities.remove(activityRecord);
            this.mHandler.removeMessages(0, activityRecord);
        }
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                TaskRecord taskRecord = this.mTasks.get(Integer.valueOf(i4));
                if (taskRecord == null) {
                    taskRecord = new TaskRecord(i4, activityRecord.userId, ComponentUtils.getTaskAffinity(activityRecord.info));
                    taskRecord.rootIntent = activityRecord.intent;
                    this.mTasks.put(Integer.valueOf(i4), taskRecord);
                }
                activityRecord.token = iBinder;
                activityRecord.processRecord = processRecord;
                activityRecord.task = taskRecord;
                taskRecord.addTopActivity(activityRecord);
                Log.d(TAG, "onActivityCreated : " + activityRecord.component.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onActivityDestroyed(int i4, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i4, iBinder);
                if (activityRecordFindActivityRecordByToken == null) {
                    return;
                }
                activityRecordFindActivityRecordByToken.finished = true;
                Log.d(TAG, "onActivityDestroyed : " + activityRecordFindActivityRecordByToken.component.toString());
                activityRecordFindActivityRecordByToken.task.removeActivity(activityRecordFindActivityRecordByToken);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onActivityResumed(int i4, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i4, iBinder);
                if (activityRecordFindActivityRecordByToken == null) {
                    return;
                }
                Log.d(TAG, "onActivityResumed : " + activityRecordFindActivityRecordByToken.component.toString());
                activityRecordFindActivityRecordByToken.task.removeActivity(activityRecordFindActivityRecordByToken);
                activityRecordFindActivityRecordByToken.task.addTopActivity(activityRecordFindActivityRecordByToken);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onFinishActivity(int i4, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i4, iBinder);
                if (activityRecordFindActivityRecordByToken == null) {
                    return;
                }
                activityRecordFindActivityRecordByToken.finished = true;
                Log.d(TAG, "onFinishActivity : " + activityRecordFindActivityRecordByToken.component.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int startActivitiesLocked(int i4, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        if (intentArr == null) {
            throw new NullPointerException("intents is null");
        }
        if (strArr == null) {
            throw new NullPointerException("resolvedTypes is null");
        }
        if (intentArr.length != strArr.length) {
            throw new IllegalArgumentException("intents are length different than resolvedTypes");
        }
        for (int i5 = 0; i5 < intentArr.length; i5++) {
            startActivityLocked(i4, intentArr[i5], strArr[i5], iBinder, null, -1, 0, bundle);
        }
        return 0;
    }

    public int startActivityLocked(int i4, Intent intent, String str, IBinder iBinder, String str2, int i5, int i6, Bundle bundle) {
        TaskRecord taskRecordFindTaskRecordByTaskAffinityLocked;
        IBinder iBinder2;
        TaskRecord taskRecord;
        boolean z3;
        ActivityRecord activityRecord;
        boolean z4;
        IBinder iBinder3;
        ActivityRecord topActivityRecord;
        IBinder iBinder4;
        synchronized (this.mTasks) {
            synchronizeTasks();
        }
        ResolveInfo resolveInfoResolveActivity = BPackageManagerService.get().resolveActivity(intent, 1, str, i4);
        if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null) {
            return 0;
        }
        Log.d(TAG, "startActivityLocked : " + resolveInfoResolveActivity.activityInfo);
        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
        IBinder iBinder5 = iBinder;
        ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i4, iBinder5);
        if (activityRecordFindActivityRecordByToken == null) {
            iBinder5 = null;
        }
        TaskRecord taskRecord2 = activityRecordFindActivityRecordByToken != null ? activityRecordFindActivityRecordByToken.task : null;
        String taskAffinity = ComponentUtils.getTaskAffinity(activityInfo);
        boolean z5 = (containsFlag(intent, 536870912) || activityInfo.launchMode == 1) ? true : $assertionsDisabled;
        boolean zContainsFlag = containsFlag(intent, 268435456);
        boolean zContainsFlag2 = containsFlag(intent, 67108864);
        boolean zContainsFlag3 = containsFlag(intent, JarConfig.MAX_BUFFER_SIZE);
        int i7 = activityInfo.launchMode;
        if (i7 == 0 || i7 == 1 || i7 == 2) {
            taskRecordFindTaskRecordByTaskAffinityLocked = findTaskRecordByTaskAffinityLocked(i4, taskAffinity);
            if (taskRecordFindTaskRecordByTaskAffinityLocked == null && !zContainsFlag) {
                taskRecordFindTaskRecordByTaskAffinityLocked = taskRecord2;
            }
        } else {
            taskRecordFindTaskRecordByTaskAffinityLocked = i7 != 3 ? null : findTaskRecordByTaskAffinityLocked(i4, taskAffinity);
        }
        if (taskRecordFindTaskRecordByTaskAffinityLocked == null || taskRecordFindTaskRecordByTaskAffinityLocked.needNewTask()) {
            return startActivityInNewTaskLocked(i4, intent, activityInfo, iBinder5, 0);
        }
        this.mAms.moveTaskToFront(taskRecordFindTaskRecordByTaskAffinityLocked.id, 0);
        if (!zContainsFlag2 && !z5 && !zContainsFlag3 && ComponentUtils.intentFilterEquals(taskRecordFindTaskRecordByTaskAffinityLocked.rootIntent, intent) && taskRecordFindTaskRecordByTaskAffinityLocked.rootIntent.getFlags() == intent.getFlags()) {
            return 0;
        }
        ActivityRecord topActivityRecord2 = taskRecordFindTaskRecordByTaskAffinityLocked.getTopActivityRecord();
        ActivityRecord activityRecordFindActivityRecordByComponentName = findActivityRecordByComponentName(i4, ComponentUtils.toComponentName(activityInfo));
        if (!zContainsFlag2 || activityRecordFindActivityRecordByComponentName == null) {
            iBinder2 = iBinder5;
            taskRecord = taskRecord2;
            z3 = zContainsFlag;
            activityRecord = null;
        } else {
            synchronized (activityRecordFindActivityRecordByComponentName.task.activities) {
                try {
                    int size = activityRecordFindActivityRecordByComponentName.task.activities.size() - 1;
                    while (true) {
                        if (size < 0) {
                            iBinder2 = iBinder5;
                            taskRecord = taskRecord2;
                            z3 = zContainsFlag;
                        } else {
                            ActivityRecord activityRecord2 = activityRecordFindActivityRecordByComponentName.task.activities.get(size);
                            if (activityRecord2 != activityRecordFindActivityRecordByComponentName) {
                                activityRecord2.finished = true;
                                Log.d(TAG, "makerFinish: " + activityRecord2.component.toString());
                                size += -1;
                                taskRecord2 = taskRecord2;
                                iBinder5 = iBinder5;
                                zContainsFlag = zContainsFlag;
                            } else {
                                iBinder2 = iBinder5;
                                taskRecord = taskRecord2;
                                z3 = zContainsFlag;
                                if (z5) {
                                    activityRecord = activityRecordFindActivityRecordByComponentName;
                                    break;
                                }
                                activityRecordFindActivityRecordByComponentName.finished = true;
                            }
                        }
                        activityRecord = null;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!z5 || zContainsFlag2) {
            z4 = $assertionsDisabled;
        } else if (ComponentUtils.intentFilterEquals(topActivityRecord2.intent, intent)) {
            activityRecord = topActivityRecord2;
            z4 = $assertionsDisabled;
        } else {
            synchronized (this.mLaunchingActivities) {
                try {
                    z4 = $assertionsDisabled;
                    for (ActivityRecord activityRecord3 : this.mLaunchingActivities) {
                        if (!activityRecord3.finished && activityRecord3.component.equals(intent.getComponent())) {
                            z4 = true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (activityInfo.launchMode == 2 && !zContainsFlag2) {
            if (ComponentUtils.intentFilterEquals(topActivityRecord2.intent, intent)) {
                activityRecord = topActivityRecord2;
            } else {
                ActivityRecord activityRecordFindActivityRecordByComponentName2 = findActivityRecordByComponentName(i4, ComponentUtils.toComponentName(activityInfo));
                if (activityRecordFindActivityRecordByComponentName2 != null) {
                    synchronized (taskRecordFindTaskRecordByTaskAffinityLocked.activities) {
                        try {
                            boolean z6 = true;
                            int size2 = taskRecordFindTaskRecordByTaskAffinityLocked.activities.size() - 1;
                            while (size2 >= 0) {
                                ActivityRecord activityRecord4 = taskRecordFindTaskRecordByTaskAffinityLocked.activities.get(size2);
                                if (activityRecord4 == activityRecordFindActivityRecordByComponentName2) {
                                    break;
                                }
                                activityRecord4.finished = z6;
                                size2--;
                                z6 = true;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    activityRecord = activityRecordFindActivityRecordByComponentName2;
                }
            }
        }
        ActivityRecord activityRecord5 = activityInfo.launchMode == 3 ? topActivityRecord2 : activityRecord;
        if (zContainsFlag3 && z3) {
            Iterator<ActivityRecord> it = taskRecordFindTaskRecordByTaskAffinityLocked.activities.iterator();
            while (it.hasNext()) {
                it.next().finished = true;
            }
            finishAllActivity(i4);
        }
        if (activityRecord5 != null) {
            deliverNewIntentLocked(activityRecord5, intent);
            return 0;
        }
        if (z4) {
            return 0;
        }
        if (iBinder2 != null) {
            if (taskRecord == null || (topActivityRecord = taskRecord.getTopActivityRecord()) == null) {
                iBinder3 = iBinder2;
            } else {
                iBinder4 = topActivityRecord.token;
            }
            return startActivityInSourceTask(intent, str, iBinder3, str2, i5, i6, bundle, i4, topActivityRecord2, activityInfo, 0);
        }
        ActivityRecord topActivityRecord3 = taskRecordFindTaskRecordByTaskAffinityLocked.getTopActivityRecord();
        iBinder4 = topActivityRecord3 != null ? topActivityRecord3.token : iBinder2;
        iBinder3 = iBinder4;
        return startActivityInSourceTask(intent, str, iBinder3, str2, i5, i6, bundle, i4, topActivityRecord2, activityInfo, 0);
    }
}
