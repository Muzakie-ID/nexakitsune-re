package top.niunaijun.blackbox.fake.service;

import android.os.IBinder;
import black.android.os.BRServiceManager;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class AudioPermissionProxy extends BinderInvocationStub {
    public static final String TAG = "AudioPermissionProxy";

    @ProxyMethod("abandonAudioFocus")
    public static class AbandonAudioFocus extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: abandonAudioFocus called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getMode")
    public static class GetMode extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: getMode called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getRecordingState")
    public static class GetRecordingState extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: getRecordingState called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getRecordingStateForUser")
    public static class GetRecordingStateForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: getRecordingStateForUser called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getStreamMaxVolume")
    public static class GetStreamMaxVolume extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: getStreamMaxVolume called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getStreamVolume")
    public static class GetStreamVolume extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: getStreamVolume called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("isBluetoothScoOn")
    public static class IsBluetoothScoOn extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: isBluetoothScoOn called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("isMicrophoneMuted")
    public static class IsMicrophoneMuted extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: isMicrophoneMuted returning false");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isMicrophoneMutedForUser")
    public static class IsMicrophoneMutedForUser extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: isMicrophoneMutedForUser returning false");
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("isRecordingActive")
    public static class IsRecordingActive extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: isRecordingActive called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("isSpeakerphoneOn")
    public static class IsSpeakerphoneOn extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: isSpeakerphoneOn called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("isStreamMute")
    public static class IsStreamMute extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: isStreamMute called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("registerAudioFocusClient")
    public static class RegisterAudioFocusClient extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: registerAudioFocusClient called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("requestAudioFocus")
    public static class RequestAudioFocus extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: requestAudioFocus called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setBluetoothScoOn")
    public static class SetBluetoothScoOn extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: setBluetoothScoOn called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setMicrophoneMute")
    public static class SetMicrophoneMute extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: setMicrophoneMute called, forcing unmute");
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
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: setMicrophoneMuteForUser called, forcing unmute");
            if (objArr != null && objArr.length > 1) {
                objArr[1] = Boolean.FALSE;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setMode")
    public static class SetMode extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: setMode called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setSpeakerphoneOn")
    public static class SetSpeakerphoneOn extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: setSpeakerphoneOn called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setStreamMute")
    public static class SetStreamMute extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: setStreamMute called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setStreamVolume")
    public static class SetStreamVolume extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: setStreamVolume called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("startRecording")
    public static class StartRecording extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: startRecording called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("stopRecording")
    public static class StopRecording extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: stopRecording called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("unregisterAudioFocusClient")
    public static class UnregisterAudioFocusClient extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Slog.d(AudioPermissionProxy.TAG, "AudioPermission: unregisterAudioFocusClient called, allowing");
            return method.invoke(obj, objArr);
        }
    }

    public AudioPermissionProxy() {
        super(BRServiceManager.get().getService("audio"));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        IBinder service = BRServiceManager.get().getService("audio");
        if (service == null) {
            Slog.e(TAG, "Failed to get audio service binder");
            return null;
        }
        try {
            Object objInvoke = Class.forName("android.media.IAudioService$Stub").getMethod("asInterface", IBinder.class).invoke(null, service);
            if (objInvoke != null) {
                Slog.d(TAG, "Successfully obtained IAudioService interface");
                return objInvoke;
            }
            Slog.e(TAG, "Reflection succeeded but returned null interface");
            return null;
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to get IAudioService interface", e4);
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
