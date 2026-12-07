package f1;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Parcelable {
    public static final Parcelable.Creator<d0> CREATOR = new c.a(8);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1602e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f1600c);
        parcel.writeInt(this.f1601d);
        parcel.writeInt(this.f1602e ? 1 : 0);
    }
}
