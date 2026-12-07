package top.niunaijun.blackbox.fake.service;

import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class AndroidIdProxy extends ClassInvocationStub {
    public static final String TAG = "AndroidIdProxy";

    @ProxyMethod("get")
    public static class Get extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AndroidIdProxy.TAG, "AndroidId: Handling get call");
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if (str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) {
                            if (objInvoke == null || "0".equals(objInvoke.toString()) || "".equals(objInvoke.toString())) {
                                Slog.w(AndroidIdProxy.TAG, "AndroidId: Invalid Android ID get detected, returning mock ID");
                                return AndroidIdProxy.generateMockAndroidId();
                            }
                        }
                    }
                }
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(AndroidIdProxy.TAG, "AndroidId: Get error, returning original result", e4);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getAndroidId")
    public static class GetAndroidId extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AndroidIdProxy.TAG, "AndroidId: Handling getAndroidId call");
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null && !"0".equals(objInvoke.toString()) && !"".equals(objInvoke.toString())) {
                    return objInvoke;
                }
                Slog.w(AndroidIdProxy.TAG, "AndroidId: Invalid Android ID detected, returning mock ID");
                return AndroidIdProxy.generateMockAndroidId();
            } catch (Exception e4) {
                Slog.w(AndroidIdProxy.TAG, "AndroidId: GetAndroidId error, returning mock ID", e4);
                return AndroidIdProxy.generateMockAndroidId();
            }
        }
    }

    @ProxyMethod("getLong")
    public static class GetLong extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AndroidIdProxy.TAG, "AndroidId: Handling getLong call");
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if (str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) {
                            if (objInvoke == null || ((Number) objInvoke).longValue() == 0) {
                                Slog.w(AndroidIdProxy.TAG, "AndroidId: Invalid Android ID long detected, returning mock ID");
                                return AndroidIdProxy.generateMockAndroidIdLong();
                            }
                        }
                    }
                }
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(AndroidIdProxy.TAG, "AndroidId: GetLong error, returning original result", e4);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getString")
    public static class GetString extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AndroidIdProxy.TAG, "AndroidId: Handling getString call");
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if (str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) {
                            if (objInvoke == null || "0".equals(objInvoke.toString()) || "".equals(objInvoke.toString())) {
                                Slog.w(AndroidIdProxy.TAG, "AndroidId: Invalid Android ID string detected, returning mock ID");
                                return AndroidIdProxy.generateMockAndroidId();
                            }
                        }
                    }
                }
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(AndroidIdProxy.TAG, "AndroidId: GetString error, returning original result", e4);
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("read")
    public static class Read extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Slog.d(AndroidIdProxy.TAG, "AndroidId: Handling read call");
                Object objInvoke = method.invoke(obj, objArr);
                if (objArr != null && objArr.length > 0) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if (str.contains("android_id") || str.contains("ANDROID_ID") || str.contains("secure_id") || str.contains("device_id")) {
                            if (objInvoke == null || "0".equals(objInvoke.toString()) || "".equals(objInvoke.toString())) {
                                Slog.w(AndroidIdProxy.TAG, "AndroidId: Invalid Android ID read detected, returning mock ID");
                                return AndroidIdProxy.generateMockAndroidId();
                            }
                        }
                    }
                }
                return objInvoke;
            } catch (Exception e4) {
                Slog.w(AndroidIdProxy.TAG, "AndroidId: Read error, returning original result", e4);
                return method.invoke(obj, objArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String generateMockAndroidId() {
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < 16; i4++) {
            sb.append(Integer.toHexString((int) (Math.random() * 16.0d)));
        }
        String upperCase = sb.toString().toUpperCase();
        Slog.d(TAG, "AndroidId: Generated mock Android ID: " + upperCase);
        return upperCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Long generateMockAndroidIdLong() {
        long jRandom = (long) (Math.random() * 9.223372036854776E18d);
        Slog.d(TAG, "AndroidId: Generated mock Android ID long: " + jRandom);
        return Long.valueOf(jRandom);
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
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
