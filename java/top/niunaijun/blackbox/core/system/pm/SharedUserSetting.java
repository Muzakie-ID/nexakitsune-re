package top.niunaijun.blackbox.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AtomicFile;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.utils.FileUtils;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public final class SharedUserSetting implements Parcelable {
    public static final String TAG = "SharedUserSetting";
    String name;
    int seInfoTargetSdkVersion;
    int userId;
    public static final Map<String, SharedUserSetting> sSharedUsers = new HashMap();
    public static final Parcelable.Creator<SharedUserSetting> CREATOR = new Parcelable.Creator<SharedUserSetting>() { // from class: top.niunaijun.blackbox.core.system.pm.SharedUserSetting.1
        @Override // android.os.Parcelable.Creator
        public SharedUserSetting createFromParcel(Parcel parcel) {
            SharedUserSetting sharedUserSetting = new SharedUserSetting();
            sharedUserSetting.readFromParcel(parcel);
            return sharedUserSetting;
        }

        @Override // android.os.Parcelable.Creator
        public SharedUserSetting[] newArray(int i4) {
            return new SharedUserSetting[i4];
        }
    };

    public SharedUserSetting(String str) {
        this.name = str;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void loadSharedUsers() {
        Map<String, SharedUserSetting> map;
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                try {
                    byte[] byteArray = FileUtils.toByteArray(BEnvironment.getSharedUserConf());
                    if (byteArray != null && byteArray.length != 0) {
                        if (byteArray.length < 100) {
                            Slog.w(TAG, "Detected old format SharedUserSetting data, clearing for fresh start");
                            BEnvironment.getSharedUserConf().delete();
                            Map<String, SharedUserSetting> map2 = sSharedUsers;
                            synchronized (map2) {
                                map2.clear();
                            }
                            parcelObtain.recycle();
                            return;
                        }
                        parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                        parcelObtain.setDataPosition(0);
                        HashMap hashMap = parcelObtain.readHashMap(SharedUserSetting.class.getClassLoader());
                        Map<String, SharedUserSetting> map3 = sSharedUsers;
                        synchronized (map3) {
                            map3.clear();
                            map3.putAll(hashMap);
                        }
                        parcelObtain.recycle();
                    }
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            } catch (Exception unused) {
                BEnvironment.getSharedUserConf().delete();
                map = sSharedUsers;
                synchronized (map) {
                    map.clear();
                }
                parcelObtain.recycle();
            }
        } catch (Exception unused2) {
            map = sSharedUsers;
            synchronized (map) {
                map.clear();
            }
        }
    }

    public static void saveSharedUsers() {
        Parcel parcelObtain = Parcel.obtain();
        AtomicFile atomicFile = new AtomicFile(BEnvironment.getSharedUserConf());
        FileOutputStream fileOutputStreamStartWrite = null;
        try {
            try {
                parcelObtain.writeMap(sSharedUsers);
                fileOutputStreamStartWrite = atomicFile.startWrite();
                FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamStartWrite);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e4) {
                e4.printStackTrace();
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        this.name = parcel.readString();
        this.userId = parcel.readInt();
        this.seInfoTargetSdkVersion = parcel.readInt();
    }

    public String toString() {
        return "SharedUserSetting{" + Integer.toHexString(System.identityHashCode(this)) + " " + this.name + "/" + this.userId + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.name);
        parcel.writeInt(this.userId);
        parcel.writeInt(this.seInfoTargetSdkVersion);
    }

    public SharedUserSetting() {
    }
}
