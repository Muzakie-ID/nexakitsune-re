package black.android.app.job;

import top.niunaijun.blackreflection.BlackReflection;
import top.niunaijun.blackreflection.utils.ClassUtil;

/* JADX INFO: loaded from: classes.dex */
public class BRJobInfo {
    public static JobInfoStatic get() {
        return (JobInfoStatic) BlackReflection.create(JobInfoStatic.class, null, false);
    }

    public static Class getRealClass() {
        return ClassUtil.classReady((Class<?>) JobInfoContext.class);
    }

    public static JobInfoStatic getWithException() {
        return (JobInfoStatic) BlackReflection.create(JobInfoStatic.class, null, true);
    }

    public static JobInfoContext get(Object obj) {
        return (JobInfoContext) BlackReflection.create(JobInfoContext.class, obj, false);
    }

    public static JobInfoContext getWithException(Object obj) {
        return (JobInfoContext) BlackReflection.create(JobInfoContext.class, obj, true);
    }
}
