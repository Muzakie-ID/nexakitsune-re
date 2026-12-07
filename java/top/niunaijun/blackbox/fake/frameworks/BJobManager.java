package top.niunaijun.blackbox.fake.frameworks;

import android.app.job.JobInfo;
import android.os.RemoteException;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.core.system.ServiceManager;
import top.niunaijun.blackbox.core.system.am.IBJobManagerService;
import top.niunaijun.blackbox.entity.JobRecord;

/* JADX INFO: loaded from: classes.dex */
public class BJobManager extends BlackManager<IBJobManagerService> {
    private static final BJobManager sJobManager = new BJobManager();

    public static BJobManager get() {
        return sJobManager;
    }

    public int cancel(String str, int i4) {
        try {
            return getService().cancel(str, i4, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return -1;
        }
    }

    public void cancelAll(String str) {
        try {
            getService().cancelAll(str, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
        }
    }

    @Override // top.niunaijun.blackbox.fake.frameworks.BlackManager
    public String getServiceName() {
        return ServiceManager.JOB_MANAGER;
    }

    public JobRecord queryJobRecord(String str, int i4) {
        try {
            return getService().queryJobRecord(str, i4, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public JobInfo schedule(JobInfo jobInfo) {
        try {
            return getService().schedule(jobInfo, BActivityThread.getUserId());
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
