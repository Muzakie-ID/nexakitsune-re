package top.niunaijun.blackbox.fake.service;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.Collections;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class WorkManagerProxy extends ClassInvocationStub {
    public static final String TAG = "WorkManagerProxy";

    @ProxyMethod("cancelAllWork")
    public static class CancelAllWork extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(WorkManagerProxy.TAG, "WorkManager: cancelAllWork() called");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: cancelAllWork() failed, ignoring", e4);
                return null;
            }
        }
    }

    @ProxyMethod("cancelWorkById")
    public static class CancelWorkById extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(WorkManagerProxy.TAG, "WorkManager: cancelWorkById() called");
                if (objArr != null && objArr.length > 0) {
                    Slog.d(WorkManagerProxy.TAG, "WorkManager: Cancelling work ID: " + ((String) objArr[0]));
                }
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: cancelWorkById() failed, ignoring", e4);
                return null;
            }
        }
    }

    @ProxyMethod("enqueue")
    public static class Enqueue extends MethodHook {
        private Object createMockWorkResult() {
            try {
                Class.forName("androidx.work.Operation");
                return null;
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: Failed to create mock result", e4);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(WorkManagerProxy.TAG, "WorkManager: enqueue() called");
                if (objArr != null) {
                    for (int i4 = 0; i4 < objArr.length; i4++) {
                        if (objArr[i4] != null) {
                            Slog.d(WorkManagerProxy.TAG, "WorkManager: args[" + i4 + "] = " + objArr[i4].getClass().getSimpleName() + ": " + objArr[i4]);
                        }
                    }
                }
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: enqueue() failed, returning mock result", e4);
                return createMockWorkResult();
            }
        }
    }

    @ProxyMethod("enqueueUniquePeriodicWork")
    public static class EnqueueUniquePeriodicWork extends MethodHook {
        private Object createMockWorkResult() {
            try {
                Class.forName("androidx.work.Operation");
                return null;
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: Failed to create mock result", e4);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(WorkManagerProxy.TAG, "WorkManager: enqueueUniquePeriodicWork() called");
                if (objArr != null && objArr.length > 0) {
                    Slog.d(WorkManagerProxy.TAG, "WorkManager: Periodic work name: " + ((String) objArr[0]));
                }
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: enqueueUniquePeriodicWork() failed, returning mock result", e4);
                return createMockWorkResult();
            }
        }
    }

    @ProxyMethod("enqueueUniqueWork")
    public static class EnqueueUniqueWork extends MethodHook {
        private Object createMockWorkResult() {
            try {
                Class.forName("androidx.work.Operation");
                return null;
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: Failed to create mock result", e4);
                return null;
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(WorkManagerProxy.TAG, "WorkManager: enqueueUniqueWork() called");
                if (objArr != null && objArr.length > 0) {
                    Slog.d(WorkManagerProxy.TAG, "WorkManager: Unique work name: " + ((String) objArr[0]));
                }
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: enqueueUniqueWork() failed, returning mock result", e4);
                return createMockWorkResult();
            }
        }
    }

    @ProxyMethod("getWorkInfos")
    public static class GetWorkInfos extends MethodHook {
        private Object createEmptyWorkInfoList() {
            try {
                Class.forName("androidx.work.WorkInfo");
                return Collections.emptyList();
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: Failed to create empty work info list", e4);
                return Collections.emptyList();
            }
        }

        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(WorkManagerProxy.TAG, "WorkManager: getWorkInfos() called");
                return method.invoke(obj, objArr);
            } catch (Exception e4) {
                Slog.w(WorkManagerProxy.TAG, "WorkManager: getWorkInfos() failed, returning empty list", e4);
                return createEmptyWorkInfoList();
            }
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        try {
            Context context = BlackBoxCore.getContext();
            if (context != null) {
                return Class.forName("androidx.work.WorkManager").getMethod("getInstance", Context.class).invoke(null, context);
            }
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to get WorkManager instance", e4);
        }
        return null;
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
