package f1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s1 implements Parcelable {
    public static final Parcelable.Creator<s1> CREATOR = new c.a(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f1810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f1812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f1813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1816l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f1807c);
        parcel.writeInt(this.f1808d);
        parcel.writeInt(this.f1809e);
        if (this.f1809e > 0) {
            parcel.writeIntArray(this.f1810f);
        }
        parcel.writeInt(this.f1811g);
        if (this.f1811g > 0) {
            parcel.writeIntArray(this.f1812h);
        }
        parcel.writeInt(this.f1814j ? 1 : 0);
        parcel.writeInt(this.f1815k ? 1 : 0);
        parcel.writeInt(this.f1816l ? 1 : 0);
        parcel.writeList(this.f1813i);
    }
}
