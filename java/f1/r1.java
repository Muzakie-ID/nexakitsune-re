package f1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements Parcelable {
    public static final Parcelable.Creator<r1> CREATOR = new c.a(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1798f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1795c + ", mGapDir=" + this.f1796d + ", mHasUnwantedGapAfter=" + this.f1798f + ", mGapPerSpan=" + Arrays.toString(this.f1797e) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f1795c);
        parcel.writeInt(this.f1796d);
        parcel.writeInt(this.f1798f ? 1 : 0);
        int[] iArr = this.f1797e;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f1797e);
        }
    }
}
