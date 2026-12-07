package top.niunaijun.blackbox.fake.frameworks;

import android.os.DeadObjectException;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;
import top.niunaijun.blackbox.core.system.ServiceManager;
import top.niunaijun.blackbox.core.system.user.BUserInfo;
import top.niunaijun.blackbox.core.system.user.IBUserManagerService;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class BUserManager extends BlackManager<IBUserManagerService> {
    private static final String TAG = "BUserManager";
    private static final BUserManager sUserManager = new BUserManager();

    public static BUserManager get() {
        return sUserManager;
    }

    public BUserInfo createUser(int i4) {
        try {
            IBUserManagerService service = getService();
            if (service != null) {
                return service.createUser(i4);
            }
            Slog.w(TAG, "UserManager service is null, cannot create user");
            return null;
        } catch (DeadObjectException e4) {
            Slog.w(TAG, "UserManager service died during createUser, clearing cache and retrying", e4);
            clearServiceCache();
            try {
                Thread.sleep(100L);
                IBUserManagerService service2 = getService();
                if (service2 != null) {
                    return service2.createUser(i4);
                }
                return null;
            } catch (Exception e5) {
                Slog.e(TAG, "Failed to create user after retry", e5);
                return null;
            }
        } catch (RemoteException e6) {
            Slog.e(TAG, "RemoteException in createUser", e6);
            return null;
        } catch (Exception e7) {
            Slog.e(TAG, "Unexpected error in createUser", e7);
            return null;
        }
    }

    public void deleteUser(int i4) {
        try {
            IBUserManagerService service = getService();
            if (service != null) {
                service.deleteUser(i4);
            } else {
                Slog.w(TAG, "UserManager service is null, cannot delete user");
            }
        } catch (DeadObjectException e4) {
            Slog.w(TAG, "UserManager service died during deleteUser, clearing cache and retrying", e4);
            clearServiceCache();
            try {
                Thread.sleep(100L);
                IBUserManagerService service2 = getService();
                if (service2 != null) {
                    service2.deleteUser(i4);
                }
            } catch (Exception e5) {
                Slog.e(TAG, "Failed to delete user after retry", e5);
            }
        } catch (RemoteException e6) {
            Slog.e(TAG, "RemoteException in deleteUser", e6);
        } catch (Exception e7) {
            Slog.e(TAG, "Unexpected error in deleteUser", e7);
        }
    }

    @Override // top.niunaijun.blackbox.fake.frameworks.BlackManager
    public String getServiceName() {
        return ServiceManager.USER_MANAGER;
    }

    public List<BUserInfo> getUsers() {
        try {
            IBUserManagerService service = getService();
            if (service != null) {
                return service.getUsers();
            }
            Slog.w(TAG, "UserManager service is null, returning empty list");
            return Collections.emptyList();
        } catch (DeadObjectException e4) {
            Slog.w(TAG, "UserManager service died during getUsers, clearing cache and retrying", e4);
            clearServiceCache();
            try {
                Thread.sleep(100L);
                IBUserManagerService service2 = getService();
                if (service2 != null) {
                    return service2.getUsers();
                }
            } catch (Exception e5) {
                Slog.e(TAG, "Failed to get users after retry", e5);
            }
        } catch (RemoteException e6) {
            Slog.e(TAG, "RemoteException in getUsers", e6);
        } catch (Exception e7) {
            Slog.e(TAG, "Unexpected error in getUsers", e7);
        }
    }
}
