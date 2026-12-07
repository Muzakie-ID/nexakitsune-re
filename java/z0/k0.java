package z0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Parcelable {
    public static final Parcelable.Creator<k0> CREATOR = new c.a(6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f5150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f5151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b[] f5152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f5155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f5156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f5157j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeTypedList(this.f5150c);
        parcel.writeStringList(this.f5151d);
        parcel.writeTypedArray(this.f5152e, i4);
        parcel.writeInt(this.f5153f);
        parcel.writeString(this.f5154g);
        parcel.writeStringList(this.f5155h);
        parcel.writeTypedList(this.f5156i);
        parcel.writeTypedList(this.f5157j);
    }
}
