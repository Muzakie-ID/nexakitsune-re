package top.niunaijun.blackbox.fake.service;

import android.os.IBinder;
import android.os.IInterface;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Reflector;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class IAudioServiceProxy extends BinderInvocationStub {
    public static final String TAG = "AudioServiceProxy";

    @ProxyMethod("abandonAudioFocus")
    public static class AbandonAudioFocus extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: abandonAudioFocus called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getRecordingState")
    public static class GetRecordingState extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: getRecordingState called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getRecordingStateForUser")
    public static class GetRecordingStateForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: getRecordingStateForUser called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("isMicrophoneMuted")
    public static class IsMicrophoneMuted extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: isMicrophoneMuted returning false");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isMicrophoneMutedForUser")
    public static class IsMicrophoneMutedForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: isMicrophoneMutedForUser returning false");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isRecordingActive")
    public static class IsRecordingActive extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: isRecordingActive called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerAudioFocusClient")
    public static class RegisterAudioFocusClient extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: registerAudioFocusClient called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("requestAudioFocus")
    public static class RequestAudioFocus extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: requestAudioFocus called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setMicrophoneMute")
    public static class SetMicrophoneMute extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: setMicrophoneMute called, forcing unmute");
            if (objArr != null && objArr.length > 0) {
                objArr[0] = Boolean.FALSE;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setMicrophoneMuteForUser")
    public static class SetMicrophoneMuteForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: setMicrophoneMuteForUser called, forcing unmute");
            if (objArr != null && objArr.length > 1) {
                objArr[1] = Boolean.FALSE;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startRecording")
    public static class StartRecording extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: startRecording called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("stopRecording")
    public static class StopRecording extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: stopRecording called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterAudioFocusClient")
    public static class UnregisterAudioFocusClient extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(IAudioServiceProxy.TAG, "AudioService: unregisterAudioFocusClient called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    public IAudioServiceProxy() {
        super(BRServiceManager.get().getService("audio"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        Object objInvoke;
        IBinder service = BRServiceManager.get().getService("audio");
        if (service == null) {
            Slog.e(TAG, "Failed to get AUDIO_SERVICE binder");
            return null;
        }
        try {
            try {
                objInvoke = Reflector.on("android.media.IAudioService$Stub").call("asInterface", service);
            } catch (Exception e4) {
                Slog.d(TAG, "Failed Android 16+ path, trying alternative: " + e4.getMessage());
                try {
                    objInvoke = Reflector.on("android.media.IAudioService").call("asInterface", service);
                } catch (Exception e5) {
                    Slog.d(TAG, "Failed alternative path: " + e5.getMessage());
                    try {
                        objInvoke = Class.forName("android.media.IAudioService$Stub").getMethod("asInterface", IBinder.class).invoke(null, service);
                    } catch (Exception e6) {
                        Slog.e(TAG, "All reflection paths failed for IAudioService", e6);
                        return null;
                    }
                }
            }
            if (objInvoke != null) {
                Slog.d(TAG, "Successfully obtained IAudioService interface");
                return (IInterface) objInvoke;
            }
            Slog.e(TAG, "Reflection succeeded but returned null interface");
            return null;
        } catch (Exception e7) {
            Slog.e(TAG, "Failed to get IAudioService interface", e7);
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("audio");
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
