package top.niunaijun.blackbox.fake.service;

import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class MediaRecorderClassProxy extends ClassInvocationStub {
    public static final String TAG = "MediaRecorderClassProxy";

    @ProxyMethod("<init>")
    public static class Constructor extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: Constructor called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("prepare")
    public static class Prepare extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: prepare called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("release")
    public static class Release extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: release called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("reset")
    public static class Reset extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: reset called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setAudioEncoder")
    public static class SetAudioEncoder extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: setAudioEncoder called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setAudioSource")
    public static class SetAudioSource extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: setAudioSource called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setOutputFile")
    public static class SetOutputFile extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: setOutputFile called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setOutputFormat")
    public static class SetOutputFormat extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: setOutputFormat called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("start")
    public static class Start extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: start called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("stop")
    public static class Stop extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(MediaRecorderClassProxy.TAG, "MediaRecorder: stop called, allowing");
            return method.invoke(obj, objArr);
        }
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
