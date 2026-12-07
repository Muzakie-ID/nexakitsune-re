package y;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class g extends r0.b {
    public static final Parcelable.Creator<g> CREATOR = new l3(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SparseArray f5020e;

    public g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i4 = parcel.readInt();
        int[] iArr = new int[i4];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f5020e = new SparseArray(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            this.f5020e.append(iArr[i5], parcelableArray[i5]);
        }
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        SparseArray sparseArray = this.f5020e;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr[i5] = this.f5020e.keyAt(i5);
            parcelableArr[i5] = (Parcelable) this.f5020e.valueAt(i5);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i4);
    }
}
