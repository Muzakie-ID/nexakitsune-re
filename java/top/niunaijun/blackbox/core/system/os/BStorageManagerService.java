package top.niunaijun.blackbox.core.system.os;

import android.net.Uri;
import android.net.a;
import android.os.Binder;
import android.os.Process;
import android.os.storage.StorageVolume;
import black.android.os.storage.BRStorageManager;
import black.android.os.storage.BRStorageVolume;
import java.io.File;
import java.lang.reflect.Field;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.ISystemService;
import top.niunaijun.blackbox.core.system.user.BUserHandle;
import top.niunaijun.blackbox.fake.provider.FileProvider;
import top.niunaijun.blackbox.proxy.ProxyManifest;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class BStorageManagerService extends IBStorageManagerService.Stub implements ISystemService {
    private static final BStorageManagerService sService = new BStorageManagerService();

    public static BStorageManagerService get() {
        return sService;
    }

    @Override // top.niunaijun.blackbox.core.system.os.IBStorageManagerService
    public Uri getUriForFile(String str) {
        return FileProvider.getUriForFile(BlackBoxCore.getContext(), ProxyManifest.getProxyFileProvider(), new File(str));
    }

    @Override // top.niunaijun.blackbox.core.system.os.IBStorageManagerService
    public StorageVolume[] getVolumeList(int i4, String str, int i5, int i6) {
        BBDiag.log("BStorageManagerService", "getVolumeList callerPid=" + Binder.getCallingPid() + " myPid=" + Process.myPid() + " uid=" + i4 + " pkg=" + str + " flags=" + i5 + " userId=" + i6);
        if (BRStorageManager.get().getVolumeList(0, 0) == null) {
            return null;
        }
        try {
            StorageVolume[] volumeList = BRStorageManager.get().getVolumeList(BUserHandle.getUserId(Process.myUid()), 0);
            if (volumeList == null) {
                return null;
            }
            File externalUserDir = BEnvironment.getExternalUserDir(i6);
            FileUtils.mkdirs(externalUserDir);
            for (StorageVolume storageVolume : volumeList) {
                try {
                    BRStorageVolume.get(storageVolume)._set_mPath(externalUserDir);
                    if (BuildCompat.isPie()) {
                        BRStorageVolume.get(storageVolume)._set_mInternalPath(externalUserDir);
                    }
                } catch (Throwable th) {
                    BBDiag.log("BStorageManagerService", "BRStorageVolume set path gagal: " + th);
                }
                try {
                    Field declaredField = a.n().getDeclaredField("mPath");
                    declaredField.setAccessible(true);
                    declaredField.set(storageVolume, externalUserDir);
                } catch (Throwable th2) {
                    BBDiag.log("BStorageManagerService", "refleksi mPath gagal: " + th2);
                }
                try {
                    Field declaredField2 = a.n().getDeclaredField("mInternalPath");
                    declaredField2.setAccessible(true);
                    declaredField2.set(storageVolume, externalUserDir);
                } catch (NoSuchFieldException unused) {
                } catch (Throwable th3) {
                    BBDiag.log("BStorageManagerService", "refleksi mInternalPath gagal: " + th3);
                }
                BBDiag.log("BStorageManagerService", "vol path=" + storageVolume.toString());
            }
            return volumeList;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() {
    }
}
