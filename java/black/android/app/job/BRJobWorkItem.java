package black.android.app.job;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRJobWorkItem {
    public static JobWorkItemStatic get() {
        return (JobWorkItemStatic) BlackReflection.create(JobWorkItemStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) JobWorkItemContext.class);
    }

    public static JobWorkItemStatic getWithException() {
        return (JobWorkItemStatic) BlackReflection.create(JobWorkItemStatic.class, null, true);
    }

    public static JobWorkItemContext get(Object obj) {
        return (JobWorkItemContext) BlackReflection.create(JobWorkItemContext.class, obj, false);
    }

    public static JobWorkItemContext getWithException(Object obj) {
        return (JobWorkItemContext) BlackReflection.create(JobWorkItemContext.class, obj, true);
    }
}
