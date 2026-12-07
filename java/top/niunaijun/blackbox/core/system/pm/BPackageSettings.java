package top.niunaijun.blackbox.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AtomicFile;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.niunaijun.blackbox.core.env.BEnvironment;
import top.niunaijun.blackbox.entity.pm.InstallOption;
import top.niunaijun.blackbox.utils.CloseUtils;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class BPackageSettings implements Parcelable {
    public int appId;
    public InstallOption installOption;
    public BPackage pkg;
    public Map<Integer, BPackageUserState> userState;
    static final BPackageUserState DEFAULT_USER_STATE = new BPackageUserState();
    public static final Parcelable.Creator<BPackageSettings> CREATOR = new Parcelable.Creator<BPackageSettings>() { // from class: top.niunaijun.blackbox.core.system.pm.BPackageSettings.1
        @Override // android.os.Parcelable.Creator
        public BPackageSettings createFromParcel(Parcel parcel) {
            return new BPackageSettings(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BPackageSettings[] newArray(int i4) {
            return new BPackageSettings[i4];
        }
    };

    public BPackageSettings() {
        this.userState = new HashMap();
    }

    private BPackageUserState modifyUserState(int i4) {
        BPackageUserState bPackageUserState = this.userState.get(Integer.valueOf(i4));
        if (bPackageUserState != null) {
            return bPackageUserState;
        }
        BPackageUserState bPackageUserState2 = new BPackageUserState();
        this.userState.put(Integer.valueOf(i4), bPackageUserState2);
        return bPackageUserState2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean getHidden(int i4) {
        return readUserState(i4).hidden;
    }

    public boolean getInstalled(int i4) {
        return readUserState(i4).installed;
    }

    public boolean getStopped(int i4) {
        return readUserState(i4).stopped;
    }

    public List<Integer> getUserIds() {
        return new ArrayList(this.userState.keySet());
    }

    public List<BPackageUserState> getUserState() {
        return new ArrayList(this.userState.values());
    }

    public BPackageUserState readUserState(int i4) {
        BPackageUserState bPackageUserState = this.userState.get(Integer.valueOf(i4));
        if (bPackageUserState == null) {
            bPackageUserState = new BPackageUserState();
        }
        BPackageUserState bPackageUserState2 = new BPackageUserState(bPackageUserState);
        if (i4 == -1) {
            bPackageUserState2.installed = true;
        }
        return bPackageUserState2;
    }

    public void removeUser(int i4) {
        this.userState.remove(Integer.valueOf(i4));
    }

    public boolean save() {
        synchronized (this) {
            Parcel parcelObtain = Parcel.obtain();
            AtomicFile atomicFile = new AtomicFile(BEnvironment.getPackageConf(this.pkg.packageName));
            FileOutputStream fileOutputStreamStartWrite = null;
            try {
                writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                fileOutputStreamStartWrite = atomicFile.startWrite();
                FileUtils.writeParcelToOutput(parcelObtain, fileOutputStreamStartWrite);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                parcelObtain.recycle();
                CloseUtils.close(fileOutputStreamStartWrite);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    parcelObtain.recycle();
                    CloseUtils.close(fileOutputStreamStartWrite);
                    return false;
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    CloseUtils.close(fileOutputStreamStartWrite);
                    throw th2;
                }
            }
        }
        return true;
    }

    public void setHidden(boolean z3, int i4) {
        modifyUserState(i4).hidden = z3;
    }

    public void setInstalled(boolean z3, int i4) {
        modifyUserState(i4).installed = z3;
    }

    public void setStopped(boolean z3, int i4) {
        modifyUserState(i4).stopped = z3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.pkg, i4);
        parcel.writeInt(this.appId);
        parcel.writeParcelable(this.installOption, i4);
        parcel.writeInt(this.userState.size());
        for (Map.Entry<Integer, BPackageUserState> entry : this.userState.entrySet()) {
            parcel.writeValue(entry.getKey());
            parcel.writeParcelable(entry.getValue(), i4);
        }
    }

    public BPackageSettings(Parcel parcel) {
        this.userState = new HashMap();
        this.pkg = (BPackage) parcel.readParcelable(BPackage.class.getClassLoader());
        this.appId = parcel.readInt();
        this.installOption = (InstallOption) parcel.readParcelable(InstallOption.class.getClassLoader());
        int i4 = parcel.readInt();
        this.userState = new HashMap(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            this.userState.put((Integer) parcel.readValue(Integer.class.getClassLoader()), (BPackageUserState) parcel.readParcelable(BPackageUserState.class.getClassLoader()));
        }
    }
}
