package top.niunaijun.blackbox.fake.service;

import black.android.app.BRActivityThread;
import black.android.os.BRServiceManager;
import black.android.permission.BRIPermissionManagerStub;
import java.lang.reflect.Method;
import top.niunaijun.blackbox.fake.hook.BinderInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.service.base.PkgMethodProxy;
import top.niunaijun.blackbox.fake.service.base.ValueMethodProxy;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class IPermissionManagerProxy extends BinderInvocationStub {
    private static final String P = "permissionmgr";
    public static final String TAG = "IPermissionManagerProxy";

    public static class GrantStorageMedia extends MethodHook {
        @Override // top.niunaijun.blackbox.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr != null) {
                for (Object obj2 : objArr) {
                    if ((obj2 instanceof String) && IPermissionManagerProxy.isStorageOrMediaPermission((String) obj2)) {
                        return 0;
                    }
                }
            }
            return method.invoke(obj, objArr);
        }
    }

    public IPermissionManagerProxy() {
        super(BRServiceManager.get().getService(P));
    }

    public static boolean isStorageOrMediaPermission(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("android.permission.READ_EXTERNAL_STORAGE") || str.equals("android.permission.WRITE_EXTERNAL_STORAGE") || str.equals("android.permission.READ_MEDIA_IMAGES") || str.equals("android.permission.READ_MEDIA_VIDEO") || str.equals("android.permission.READ_MEDIA_AUDIO") || str.equals("android.permission.READ_MEDIA_VISUAL") || str.equals("android.permission.READ_MEDIA_AURAL") || str.equals("android.permission.ACCESS_MEDIA_LOCATION") || str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_IMAGES_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_VIDEO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_AUDIO_USER_SELECTED") || str.equals("android.permission.READ_MEDIA_AURAL_USER_SELECTED");
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BRIPermissionManagerStub.get().asInterface(BRServiceManager.get().getService(P));
    }

    @Override // top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService(P);
        BRActivityThread.getWithException()._set_sPermissionManager(obj2);
    }

    @Override // top.niunaijun.blackbox.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    @Override // top.niunaijun.blackbox.fake.hook.BinderInvocationStub, top.niunaijun.blackbox.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        addMethodHook("checkPermission", new GrantStorageMedia());
        addMethodHook("checkUidPermission", new GrantStorageMedia());
        addMethodHook("checkPermissionForDevice", new GrantStorageMedia());
        addMethodHook("checkUidPermissionForDevice", new GrantStorageMedia());
        Boolean bool = Boolean.TRUE;
        addMethodHook(new ValueMethodProxy("addPermissionAsync", bool));
        addMethodHook(new ValueMethodProxy("addPermission", bool));
        addMethodHook(new ValueMethodProxy("performDexOpt", bool));
        Boolean bool2 = Boolean.FALSE;
        addMethodHook(new ValueMethodProxy("performDexOptIfNeeded", bool2));
        addMethodHook(new ValueMethodProxy("performDexOptSecondary", bool));
        addMethodHook(new ValueMethodProxy("addOnPermissionsChangeListener", 0));
        addMethodHook(new ValueMethodProxy("removeOnPermissionsChangeListener", 0));
        addMethodHook(new ValueMethodProxy("checkDeviceIdentifierAccess", bool2));
        addMethodHook(new PkgMethodProxy("shouldShowRequestPermissionRationale"));
        if (BuildCompat.isOreo()) {
            addMethodHook(new ValueMethodProxy("notifyDexLoad", 0));
            addMethodHook(new ValueMethodProxy("notifyPackageUse", 0));
            addMethodHook(new ValueMethodProxy("setInstantAppCookie", bool2));
            addMethodHook(new ValueMethodProxy("isInstantApp", bool2));
        }
    }
}
