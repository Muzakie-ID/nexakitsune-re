package top.niunaijun.blackbox.fake.service;

import android.app.job.JobInfo;
import android.os.RemoteException;
import black.android.app.job.BRIJobSchedulerStub;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.UIDSpoofingHelper;

/* JADX INFO: loaded from: classes.dex */
public class IJobServiceProxy extends BinderInvocationStub {
    public static final String TAG = "JobServiceStub";

    @ProxyMethod("cancel")
    public static class Cancel extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Integer num = (Integer) objArr[0];
                if (num == null) {
                    Slog.w(IJobServiceProxy.TAG, "Cancel: JobId is null");
                    return method.invoke(obj, objArr);
                }
                objArr[0] = Integer.valueOf(BlackBoxCore.getBJobManager().cancel(BActivityThread.getAppConfig().processName, num.intValue()));
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.e(IJobServiceProxy.TAG, "Cancel: Error canceling job", e4);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("cancelAll")
    public static class CancelAll extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                BlackBoxCore.getBJobManager().cancelAll(BActivityThread.getAppConfig().processName);
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.e(IJobServiceProxy.TAG, "CancelAll: Error canceling all jobs", e4);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("enqueue")
    public static class Enqueue extends MethodHook {
        private JobInfo createMinimalJobInfo(String str) {
            try {
                Slog.d(IJobServiceProxy.TAG, "Enqueue: Creating minimal JobInfo for work ID: " + str);
                return null;
            } catch (Exception e4) {
                Slog.w(IJobServiceProxy.TAG, "Enqueue: Failed to create minimal JobInfo", e4);
                return null;
            }
        }

        private Object enqueueWithUIDSpoofing(Object obj, Method method, Object[] objArr, JobInfo jobInfo) {
            try {
                String packageName = jobInfo.getService().getPackageName();
                Slog.d(IJobServiceProxy.TAG, "Enqueue: Attempting UID spoofing for package: " + packageName);
                UIDSpoofingHelper.logUIDInfo("job_enqueue", packageName);
                if (!UIDSpoofingHelper.needsUIDSpoofing("job_enqueue", packageName)) {
                    Slog.d(IJobServiceProxy.TAG, "Enqueue: No UID spoofing needed, proceeding normally");
                    return method.invoke(obj, objArr);
                }
                Slog.d(IJobServiceProxy.TAG, "Enqueue: UID spoofing needed, attempting to bypass validation");
                Slog.w(IJobServiceProxy.TAG, "Enqueue: UID spoofing not fully implemented, returning RESULT_FAILURE");
                return 0;
            } catch (Exception e4) {
                Slog.w(IJobServiceProxy.TAG, "Enqueue: UID spoofing failed", e4);
                return 0;
            }
        }

        private Object handleNonJobInfoEnqueue(Object obj, Method method, Object[] objArr) {
            try {
                Object obj2 = objArr[0];
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    Slog.d(IJobServiceProxy.TAG, "Enqueue: Handling WorkManager string ID: " + str);
                    JobInfo jobInfoCreateMinimalJobInfo = createMinimalJobInfo(str);
                    if (jobInfoCreateMinimalJobInfo != null) {
                        objArr[0] = jobInfoCreateMinimalJobInfo;
                        return method.invoke(obj, objArr);
                    }
                }
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IJobServiceProxy.TAG, "Enqueue: Failed to handle non-JobInfo enqueue", e4);
                return 0;
            }
        }

        private boolean isUIDValidationError(Exception exc) {
            if (exc.getCause() instanceof IllegalArgumentException) {
                String message = exc.getCause().getMessage();
                return message != null && message.contains("cannot schedule job");
            }
            if (!(exc.getCause() instanceof RemoteException)) {
                return false;
            }
            String message2 = exc.getCause().getMessage();
            return message2 != null && message2.contains("cannot schedule job");
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length != 0) {
                        Object obj2 = objArr[0];
                        if (obj2 == null) {
                            Slog.w(IJobServiceProxy.TAG, "Enqueue: args[0] is null, returning RESULT_FAILURE");
                            return 0;
                        }
                        if (!(obj2 instanceof JobInfo)) {
                            Slog.w(IJobServiceProxy.TAG, "Enqueue: args[0] is not JobInfo: ".concat(obj2.getClass().getSimpleName()));
                            return handleNonJobInfoEnqueue(obj, method, objArr);
                        }
                        JobInfo jobInfo = (JobInfo) obj2;
                        Slog.d(IJobServiceProxy.TAG, "Enqueue: Processing JobInfo for package: " + jobInfo.getService().getPackageName());
                        try {
                            JobInfo jobInfoSchedule = BlackBoxCore.getBJobManager().schedule(jobInfo);
                            if (jobInfoSchedule != null) {
                                objArr[0] = jobInfoSchedule;
                                Slog.d(IJobServiceProxy.TAG, "Enqueue: Successfully created proxy JobInfo");
                                obj = method.invoke(obj, objArr);
                                return obj;
                            }
                        } catch (Exception e4) {
                            Slog.w(IJobServiceProxy.TAG, "Enqueue: BlackBox job manager failed, trying system fallback", e4);
                        }
                        return enqueueWithUIDSpoofing(obj, method, objArr, jobInfo);
                    }
                } catch (Exception e5) {
                    Slog.e(IJobServiceProxy.TAG, "Enqueue: Error processing job", e5);
                    if (isUIDValidationError(e5)) {
                        Slog.w(IJobServiceProxy.TAG, "UID validation failed for job enqueuing, returning RESULT_FAILURE: " + e5.getCause().getMessage());
                        return 0;
                    }
                    try {
                        return method.invoke(obj, objArr);
                    } catch (Exception e6) {
                        Slog.e(IJobServiceProxy.TAG, "Enqueue: Fallback also failed", e6);
                        return 0;
                    }
                }
            }
            Slog.w(IJobServiceProxy.TAG, "Enqueue: No arguments provided, returning RESULT_FAILURE");
            return 0;
        }
    }

    @ProxyMethod("schedule")
    public static class Schedule extends MethodHook {
        private JobInfo createMinimalJobInfo(String str) {
            try {
                Slog.d(IJobServiceProxy.TAG, "Schedule: Creating minimal JobInfo for work ID: " + str);
                return null;
            } catch (Exception e4) {
                Slog.w(IJobServiceProxy.TAG, "Schedule: Failed to create minimal JobInfo", e4);
                return null;
            }
        }

        private Object handleNonJobInfoSchedule(Object obj, Method method, Object[] objArr) {
            try {
                Object obj2 = objArr[0];
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    Slog.d(IJobServiceProxy.TAG, "Schedule: Handling WorkManager string ID: " + str);
                    JobInfo jobInfoCreateMinimalJobInfo = createMinimalJobInfo(str);
                    if (jobInfoCreateMinimalJobInfo != null) {
                        objArr[0] = jobInfoCreateMinimalJobInfo;
                        return method.invoke(obj, objArr);
                    }
                }
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(IJobServiceProxy.TAG, "Schedule: Failed to handle non-JobInfo schedule", e4);
                return 0;
            }
        }

        private boolean isUIDValidationError(Exception exc) {
            if (exc.getCause() instanceof IllegalArgumentException) {
                String message = exc.getCause().getMessage();
                return message != null && message.contains("cannot schedule job");
            }
            if (!(exc.getCause() instanceof RemoteException)) {
                return false;
            }
            String message2 = exc.getCause().getMessage();
            return message2 != null && message2.contains("cannot schedule job");
        }

        private Object scheduleWithUIDSpoofing(Object obj, Method method, Object[] objArr, JobInfo jobInfo) {
            try {
                String packageName = jobInfo.getService().getPackageName();
                Slog.d(IJobServiceProxy.TAG, "Schedule: Attempting UID spoofing for package: " + packageName);
                UIDSpoofingHelper.logUIDInfo("job_schedule", packageName);
                if (!UIDSpoofingHelper.needsUIDSpoofing("job_schedule", packageName)) {
                    Slog.d(IJobServiceProxy.TAG, "Schedule: No UID spoofing needed, proceeding normally");
                    return method.invoke(obj, objArr);
                }
                Slog.d(IJobServiceProxy.TAG, "Schedule: UID spoofing needed, attempting to bypass validation");
                Slog.w(IJobServiceProxy.TAG, "Schedule: UID spoofing not fully implemented, returning RESULT_FAILURE");
                return 0;
            } catch (Exception e4) {
                Slog.w(IJobServiceProxy.TAG, "Schedule: UID spoofing failed", e4);
                return 0;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length != 0) {
                        Object obj2 = objArr[0];
                        if (obj2 == null) {
                            Slog.w(IJobServiceProxy.TAG, "Schedule: args[0] is null, returning RESULT_FAILURE");
                            return 0;
                        }
                        if (!(obj2 instanceof JobInfo)) {
                            Slog.w(IJobServiceProxy.TAG, "Schedule: args[0] is not JobInfo: ".concat(obj2.getClass().getSimpleName()));
                            return handleNonJobInfoSchedule(obj, method, objArr);
                        }
                        JobInfo jobInfo = (JobInfo) obj2;
                        Slog.d(IJobServiceProxy.TAG, "Schedule: Processing JobInfo for package: " + jobInfo.getService().getPackageName());
                        try {
                            JobInfo jobInfoSchedule = BlackBoxCore.getBJobManager().schedule(jobInfo);
                            if (jobInfoSchedule != null) {
                                objArr[0] = jobInfoSchedule;
                                Slog.d(IJobServiceProxy.TAG, "Schedule: Successfully created proxy JobInfo");
                                obj = method.invoke(obj, objArr);
                                return obj;
                            }
                        } catch (Exception e4) {
                            Slog.w(IJobServiceProxy.TAG, "Schedule: BlackBox job manager failed, trying system fallback", e4);
                        }
                        return scheduleWithUIDSpoofing(obj, method, objArr, jobInfo);
                    }
                } catch (Exception e5) {
                    Slog.e(IJobServiceProxy.TAG, "Schedule: Error processing job", e5);
                    if (isUIDValidationError(e5)) {
                        Slog.w(IJobServiceProxy.TAG, "UID validation failed for job scheduling, returning RESULT_FAILURE: " + e5.getCause().getMessage());
                        return 0;
                    }
                    try {
                        return method.invoke(obj, objArr);
                    } catch (Exception e6) {
                        Slog.e(IJobServiceProxy.TAG, "Schedule: Fallback also failed", e6);
                        return 0;
                    }
                }
            }
            Slog.w(IJobServiceProxy.TAG, "Schedule: No arguments provided, returning RESULT_FAILURE");
            return 0;
        }
    }

    public IJobServiceProxy() {
        super(BRServiceManager.get().getService("jobscheduler"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BRIJobSchedulerStub.get().asInterface(BRServiceManager.get().getService("jobscheduler"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("jobscheduler");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
