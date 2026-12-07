package top.niunaijun.blackbox.core.system.user;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BUserInfo implements Parcelable {
    public static final Parcelable.Creator<BUserInfo> CREATOR = new Parcelable.Creator<BUserInfo>() { // from class: top.niunaijun.blackbox.core.system.user.BUserInfo.1
        @Override // android.os.Parcelable.Creator
        public BUserInfo createFromParcel(Parcel parcel) {
            return new BUserInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BUserInfo[] newArray(int i4) {
            return new BUserInfo[i4];
        }
    };
    public long createTime;
    public int id;
    public String name;
    public BUserStatus status;

    public BUserInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "BUserInfo{id=" + this.id + ", status=" + this.status + ", name='" + this.name + "', createTime=" + this.createTime + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.id);
        BUserStatus bUserStatus = this.status;
        parcel.writeInt(bUserStatus == null ? -1 : bUserStatus.ordinal());
        parcel.writeString(this.name);
        parcel.writeLong(this.createTime);
    }

    public BUserInfo(Parcel parcel) {
        this.id = parcel.readInt();
        int i4 = parcel.readInt();
        this.status = i4 == -1 ? null : BUserStatus.values()[i4];
        this.name = parcel.readString();
        this.createTime = parcel.readLong();
    }
}
