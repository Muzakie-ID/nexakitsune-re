package z0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Parcelable {
    public static final Parcelable.Creator<g0> CREATOR = new c.a(5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5116d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f5115c);
        parcel.writeInt(this.f5116d);
    }
}
