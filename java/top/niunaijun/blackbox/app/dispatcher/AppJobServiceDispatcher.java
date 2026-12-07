package top.niunaijun.blackbox.app.dispatcher;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.res.Configuration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.JobRecord;

/* JADX INFO: loaded from: classes.dex */
public class AppJobServiceDispatcher {
    private static final AppJobServiceDispatcher sServiceDispatcher = new AppJobServiceDispatcher();
    private final Map<Integer, JobRecord> mJobRecords = new HashMap();

    public static AppJobServiceDispatcher get() {
        return sServiceDispatcher;
    }

    public JobService getJobService(int i4) {
        JobService jobService;
        synchronized (this.mJobRecords) {
            JobRecord jobRecord = this.mJobRecords.get(Integer.valueOf(i4));
            if (jobRecord != null && (jobService = jobRecord.mJobService) != null) {
                return jobService;
            }
            try {
                JobRecord jobRecordQueryJobRecord = BlackBoxCore.getBJobManager().queryJobRecord(BlackBoxCore.getAppProcessName(), i4);
                JobService jobServiceCreateJobService = BlackBoxCore.currentActivityThread().createJobService(jobRecordQueryJobRecord.mServiceInfo);
                jobRecordQueryJobRecord.mJobService = jobServiceCreateJobService;
                if (jobServiceCreateJobService == null) {
                    return null;
                }
                this.mJobRecords.put(Integer.valueOf(i4), jobRecordQueryJobRecord);
                return jobRecordQueryJobRecord.mJobService;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        Iterator<JobRecord> it = this.mJobRecords.values().iterator();
        while (it.hasNext()) {
            JobService jobService = it.next().mJobService;
            if (jobService != null) {
                jobService.onConfigurationChanged(configuration);
            }
        }
    }

    public void onDestroy() {
    }

    public void onLowMemory() {
        Iterator<JobRecord> it = this.mJobRecords.values().iterator();
        while (it.hasNext()) {
            JobService jobService = it.next().mJobService;
            if (jobService != null) {
                jobService.onLowMemory();
            }
        }
    }

    public boolean onStartJob(JobParameters jobParameters) {
        try {
            JobService jobService = getJobService(jobParameters.getJobId());
            if (jobService == null) {
                return false;
            }
            return jobService.onStartJob(jobParameters);
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    public boolean onStopJob(JobParameters jobParameters) {
        JobService jobService = getJobService(jobParameters.getJobId());
        if (jobService == null) {
            return false;
        }
        boolean zOnStopJob = jobService.onStopJob(jobParameters);
        jobService.onDestroy();
        synchronized (this.mJobRecords) {
            this.mJobRecords.remove(Integer.valueOf(jobParameters.getJobId()));
        }
        return zOnStopJob;
    }

    public void onTrimMemory(int i4) {
        Iterator<JobRecord> it = this.mJobRecords.values().iterator();
        while (it.hasNext()) {
            JobService jobService = it.next().mJobService;
            if (jobService != null) {
                jobService.onTrimMemory(i4);
            }
        }
    }
}
