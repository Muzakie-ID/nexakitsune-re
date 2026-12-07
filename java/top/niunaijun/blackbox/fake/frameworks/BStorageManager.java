package top.niunaijun.blackbox.fake.frameworks;

import android.net.Uri;
import android.os.RemoteException;
import android.os.storage.StorageVolume;
import top.niunaijun.blackbox.core.system.ServiceManager;
import top.niunaijun.blackbox.core.system.os.IBStorageManagerService;

/* JADX INFO: loaded from: classes.dex */
public class BStorageManager extends BlackManager<IBStorageManagerService> {
    private static final BStorageManager sStorageManager = new BStorageManager();

    public static BStorageManager get() {
        return sStorageManager;
    }

    @Override // top.niunaijun.blackbox.fake.frameworks.BlackManager
    public String getServiceName() {
        return ServiceManager.STORAGE_MANAGER;
    }

    public Uri getUriForFile(String str) {
        try {
            return getService().getUriForFile(str);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public StorageVolume[] getVolumeList(int i4, String str, int i5, int i6) {
        try {
            return getService().getVolumeList(i4, str, i5, i6);
        } catch (RemoteException e4) {
            e4.printStackTrace();
            return new StorageVolume[0];
        }
    }
}
