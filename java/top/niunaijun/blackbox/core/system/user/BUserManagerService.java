package top.niunaijun.blackbox.core.system.user;

import android.os.Parcel;
import f.c;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.core.system.ISystemService;
import top.niunaijun.blackbox.core.system.pm.BPackageManagerService;
import top.niunaijun.blackbox.utils.CloseUtils;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class BUserManagerService extends IBUserManagerService.Stub implements ISystemService {
    private static BUserManagerService sService = new BUserManagerService();
    public final HashMap<Integer, BUserInfo> mUsers = new HashMap<>();
    public final Object mUserLock = new Object();

    private BUserInfo createUserLocked(int i4) {
        BUserInfo bUserInfo = new BUserInfo();
        bUserInfo.id = i4;
        bUserInfo.status = BUserStatus.ENABLE;
        this.mUsers.put(Integer.valueOf(i4), bUserInfo);
        synchronized (this.mUsers) {
            saveUserInfoLocked();
        }
        return bUserInfo;
    }

    public static BUserManagerService get() {
        return sService;
    }

    private void saveUserInfoLocked() {
        Parcel parcelObtain = Parcel.obtain();
        c cVar = new c(BEnvironment.getUserInfoConf());
        try {
            parcelObtain.writeTypedList(new ArrayList(this.mUsers.values()));
            FileOutputStream fileOutputStreamA = null;
            try {
                try {
                    fileOutputStreamA = cVar.A();
                    FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamA);
                    cVar.g(fileOutputStreamA);
                    CloseUtils.close(fileOutputStreamA);
                } catch (Throwable th) {
                    CloseUtils.close(fileOutputStreamA);
                    throw th;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
                cVar.f(fileOutputStreamA);
                CloseUtils.close(fileOutputStreamA);
            }
            parcelObtain.recycle();
        } catch (Throwable th2) {
            parcelObtain.recycle();
            throw th2;
        }
    }

    private void scanUserL() {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e4;
        synchronized (this.mUserLock) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                if (!BEnvironment.getUserInfoConf().exists()) {
                    parcelObtain.recycle();
                    CloseUtils.close(null);
                    return;
                }
                fileInputStream = new FileInputStream(BEnvironment.getUserInfoConf());
                try {
                    try {
                        byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                        parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                        parcelObtain.setDataPosition(0);
                        ArrayList<BUserInfo> arrayListCreateTypedArrayList = parcelObtain.createTypedArrayList(BUserInfo.CREATOR);
                        if (arrayListCreateTypedArrayList == null) {
                            parcelObtain.recycle();
                            CloseUtils.close(fileInputStream);
                            return;
                        }
                        synchronized (this.mUsers) {
                            try {
                                this.mUsers.clear();
                                for (BUserInfo bUserInfo : arrayListCreateTypedArrayList) {
                                    this.mUsers.put(Integer.valueOf(bUserInfo.id), bUserInfo);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        parcelObtain.recycle();
                        CloseUtils.close(fileInputStream);
                    } catch (Exception e5) {
                        e4 = e5;
                        e4.printStackTrace();
                        parcelObtain.recycle();
                        CloseUtils.close(fileInputStream);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    parcelObtain.recycle();
                    CloseUtils.close(fileInputStream);
                    throw th;
                }
            } catch (Exception e6) {
                fileInputStream = null;
                e4 = e6;
            } catch (Throwable th4) {
                fileInputStream = null;
                th = th4;
                parcelObtain.recycle();
                CloseUtils.close(fileInputStream);
                throw th;
            }
            e4.printStackTrace();
            parcelObtain.recycle();
            CloseUtils.close(fileInputStream);
        }
    }

    @Override // top.niunaijun.blackbox.core.system.user.IBUserManagerService
    public BUserInfo createUser(int i4) {
        synchronized (this.mUserLock) {
            try {
                if (exists(i4)) {
                    return getUserInfo(i4);
                }
                return createUserLocked(i4);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.user.IBUserManagerService
    public void deleteUser(int i4) {
        synchronized (this.mUserLock) {
            synchronized (this.mUsers) {
                BPackageManagerService.get().deleteUser(i4);
                this.mUsers.remove(Integer.valueOf(i4));
                saveUserInfoLocked();
                FileUtils.deleteDir(BEnvironment.getUserDir(i4));
                FileUtils.deleteDir(BEnvironment.getExternalUserDir(i4));
            }
        }
    }

    @Override // top.niunaijun.blackbox.core.system.user.IBUserManagerService
    public boolean exists(int i4) {
        boolean z3;
        synchronized (this.mUsers) {
            z3 = this.mUsers.get(Integer.valueOf(i4)) != null;
        }
        return z3;
    }

    public List<BUserInfo> getAllUsers() {
        ArrayList arrayList;
        synchronized (this.mUsers) {
            arrayList = new ArrayList(this.mUsers.values());
        }
        return arrayList;
    }

    @Override // top.niunaijun.blackbox.core.system.user.IBUserManagerService
    public BUserInfo getUserInfo(int i4) {
        BUserInfo bUserInfo;
        synchronized (this.mUserLock) {
            bUserInfo = this.mUsers.get(Integer.valueOf(i4));
        }
        return bUserInfo;
    }

    @Override // top.niunaijun.blackbox.core.system.user.IBUserManagerService
    public List<BUserInfo> getUsers() {
        ArrayList arrayList;
        synchronized (this.mUsers) {
            try {
                arrayList = new ArrayList();
                for (BUserInfo bUserInfo : this.mUsers.values()) {
                    if (bUserInfo.id >= 0) {
                        arrayList.add(bUserInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // top.niunaijun.blackbox.core.system.ISystemService
    public void systemReady() {
        scanUserL();
    }
}
