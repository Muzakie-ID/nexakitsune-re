package top.niunaijun.blackbox.core.system.notification;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.os.Binder;
import black.android.app.BRNotificationChannel;
import black.android.app.BRNotificationChannelGroup;
import black.android.app.BRNotificationO;
import black.android.app.NotificationChannelContext;
import black.android.app.NotificationChannelGroupContext;
import black.android.app.NotificationOContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.system.BProcessManagerService;
import top.niunaijun.blackbox.core.system.ISystemService;
import top.niunaijun.blackbox.core.system.ProcessRecord;
import top.niunaijun.blackbox.core.system.am.a;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class BNotificationManagerService extends IBNotificationManagerService.Stub implements ISystemService {
    public static final String CHANNEL_BLACK = "@black-";
    public static final String GROUP_BLACK = "@black-group-";
    private static final BNotificationManagerService sService = new BNotificationManagerService();
    private NotificationChannelManager mNotificationChannelManager;
    private final Map<String, NotificationRecord> mNotificationRecords = new HashMap();
    private final NotificationManager mRealNotificationManager = (NotificationManager) BlackBoxCore.getContext().getSystemService("notification");

    public static BNotificationManagerService get() {
        return sService;
    }

    private String getBlackChannelId(String str, int i4) {
        if (str == null || str.contains(CHANNEL_BLACK)) {
            return str;
        }
        return str + CHANNEL_BLACK + i4;
    }

    private String getBlackGroupId(String str, int i4) {
        if (str == null || str.contains(GROUP_BLACK)) {
            return str;
        }
        return str + GROUP_BLACK + i4;
    }

    public static int getNotificationId(int i4, int i5, String str) {
        return (str + i4 + i5).hashCode();
    }

    private NotificationRecord getNotificationRecord(String str, int i4) {
        NotificationRecord notificationRecord;
        String str2 = str + "-" + i4;
        synchronized (this.mNotificationRecords) {
            try {
                notificationRecord = this.mNotificationRecords.get(str2);
                if (notificationRecord == null) {
                    notificationRecord = new NotificationRecord();
                    this.mNotificationRecords.put(str2, notificationRecord);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return notificationRecord;
    }

    private String getRealChannelId(String str) {
        return (str == null || !str.contains(CHANNEL_BLACK)) ? str : str.split(CHANNEL_BLACK)[0];
    }

    private String getRealGroupId(String str) {
        return (str == null || !str.contains(GROUP_BLACK)) ? str : str.split(GROUP_BLACK)[0];
    }

    @TargetApi(26)
    private void handleNotificationChannel(NotificationChannel notificationChannel, int i4) {
        NotificationChannelContext notificationChannelContext = BRNotificationChannel.get(notificationChannel);
        notificationChannelContext._set_mId(getBlackChannelId(notificationChannelContext.mId(), i4));
        notificationChannel.setGroup(getBlackGroupId(notificationChannel.getGroup(), i4));
    }

    private void handleNotificationGroup(NotificationChannelGroup notificationChannelGroup, int i4) {
        NotificationChannelGroupContext notificationChannelGroupContext = BRNotificationChannelGroup.get(notificationChannelGroup);
        notificationChannelGroupContext._set_mId(getBlackGroupId(notificationChannelGroupContext.mId(), i4));
        List<NotificationChannel> listMChannels = notificationChannelGroupContext.mChannels();
        if (listMChannels != null) {
            Iterator<NotificationChannel> it = listMChannels.iterator();
            while (it.hasNext()) {
                createNotificationChannel(a.d(it.next()), i4);
            }
        }
    }

    private void removeNotificationRecord(String str, int i4) {
        String str2 = str + "-" + i4;
        synchronized (this.mNotificationRecords) {
            this.mNotificationRecords.remove(str2);
        }
    }

    private void resetNotificationChannel(NotificationChannel notificationChannel) {
        NotificationChannelContext notificationChannelContext = BRNotificationChannel.get(notificationChannel);
        notificationChannelContext._set_mId(getRealChannelId(notificationChannelContext.mId()));
    }

    private void resetNotificationGroup(NotificationChannelGroup notificationChannelGroup) {
        NotificationChannelGroupContext notificationChannelGroupContext = BRNotificationChannelGroup.get(notificationChannelGroup);
        notificationChannelGroupContext._set_mId(getRealGroupId(notificationChannelGroupContext.mId()));
        List<NotificationChannel> listMChannels = notificationChannelGroupContext.mChannels();
        if (listMChannels != null) {
            Iterator<NotificationChannel> it = listMChannels.iterator();
            while (it.hasNext()) {
                resetNotificationChannel(a.d(it.next()));
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    public void cancelNotificationWithTag(int i4, String str, int i5) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        int notificationId = getNotificationId(i5, i4, processRecordFindProcessByPid.getPackageName());
        this.mRealNotificationManager.cancel(notificationId);
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i5);
        synchronized (notificationRecord.mIds) {
            notificationRecord.mIds.remove(Integer.valueOf(notificationId));
        }
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void createNotificationChannel(NotificationChannel notificationChannel, int i4) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        handleNotificationChannel(notificationChannel, i4);
        this.mRealNotificationManager.createNotificationChannel(notificationChannel);
        resetNotificationChannel(notificationChannel);
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i4);
        synchronized (notificationRecord.mNotificationChannels) {
            notificationRecord.mNotificationChannels.put(notificationChannel.getId(), notificationChannel);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i4) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        handleNotificationGroup(notificationChannelGroup, i4);
        this.mRealNotificationManager.createNotificationChannelGroup(notificationChannelGroup);
        resetNotificationGroup(notificationChannelGroup);
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i4);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            notificationRecord.mNotificationChannelGroups.put(notificationChannelGroup.getId(), notificationChannelGroup);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void deleteNotificationChannel(String str, int i4) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i4);
        synchronized (notificationRecord.mNotificationChannels) {
            try {
                NotificationChannel notificationChannelD = a.d(notificationRecord.mNotificationChannels.remove(str));
                if (notificationChannelD != null) {
                    this.mRealNotificationManager.deleteNotificationChannel(getBlackChannelId(notificationChannelD.getId(), i4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void deleteNotificationChannelGroup(String str, int i4) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i4);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            try {
                NotificationChannelGroup notificationChannelGroupF = a.f(notificationRecord.mNotificationChannelGroups.remove(str));
                if (notificationChannelGroupF != null) {
                    this.mRealNotificationManager.deleteNotificationChannelGroup(getBlackGroupId(notificationChannelGroupF.getId(), i4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void deletePackageNotification(String str, int i4) {
        NotificationRecord notificationRecord = getNotificationRecord(str, i4);
        if (BuildCompat.isOreo()) {
            Iterator<NotificationChannelGroup> it = notificationRecord.mNotificationChannelGroups.values().iterator();
            while (it.hasNext()) {
                this.mRealNotificationManager.deleteNotificationChannelGroup(getBlackGroupId(a.f(it.next()).getId(), i4));
            }
            Iterator<NotificationChannel> it2 = notificationRecord.mNotificationChannels.values().iterator();
            while (it2.hasNext()) {
                this.mRealNotificationManager.deleteNotificationChannel(getBlackChannelId(a.d(it2.next()).getId(), i4));
            }
        }
        Iterator<Integer> it3 = notificationRecord.mIds.iterator();
        while (it3.hasNext()) {
            this.mRealNotificationManager.cancel(it3.next().intValue());
        }
        removeNotificationRecord(str, i4);
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    public void enqueueNotificationWithTag(int i4, String str, Notification notification, int i5) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        int notificationId = getNotificationId(i5, i4, processRecordFindProcessByPid.getPackageName());
        if (BuildCompat.isOreo()) {
            NotificationOContext notificationOContext = BRNotificationO.get(notification);
            if (notificationOContext._check_mChannelId() != null) {
                notificationOContext._set_mChannelId(getBlackChannelId(notificationOContext.mChannelId(), i5));
            }
            if (notificationOContext._check_mGroupKey() != null) {
                notificationOContext._set_mGroupKey(getBlackGroupId(notificationOContext.mGroupKey(), i5));
            }
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i5);
        synchronized (notificationRecord.mIds) {
            notificationRecord.mIds.add(Integer.valueOf(notificationId));
        }
        this.mRealNotificationManager.notify(notificationId, notification);
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public NotificationChannel getNotificationChannel(String str, int i4) {
        NotificationChannel notificationChannelD;
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return null;
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i4);
        synchronized (notificationRecord.mNotificationChannels) {
            notificationChannelD = a.d(notificationRecord.mNotificationChannels.get(str));
        }
        return notificationChannelD;
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    public List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i4) {
        ArrayList arrayList;
        NotificationRecord notificationRecord = getNotificationRecord(str, i4);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            arrayList = new ArrayList(notificationRecord.mNotificationChannelGroups.values());
        }
        return arrayList;
    }

    @Override // top.niunaijun.blackbox.core.system.notification.IBNotificationManagerService
    public List<NotificationChannel> getNotificationChannels(String str, int i4) {
        ArrayList arrayList;
        NotificationRecord notificationRecord = getNotificationRecord(str, i4);
        synchronized (notificationRecord.mNotificationChannels) {
            arrayList = new ArrayList(notificationRecord.mNotificationChannels.values());
        }
        return arrayList;
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() {
        this.mNotificationChannelManager = NotificationChannelManager.get();
    }
}
