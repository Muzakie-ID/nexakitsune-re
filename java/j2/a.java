package j2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import k.l3;
import p.k;
import r0.b;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new l3(11);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f2590e;

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f2590e = new k();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f2590e + "}";
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        k kVar = this.f2590e;
        int i5 = kVar.f4006e;
        parcel.writeInt(i5);
        String[] strArr = new String[i5];
        Bundle[] bundleArr = new Bundle[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            strArr[i6] = (String) kVar.h(i6);
            bundleArr[i6] = (Bundle) kVar.j(i6);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i4 = parcel.readInt();
        String[] strArr = new String[i4];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i4];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f2590e = new k(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            this.f2590e.put(strArr[i5], bundleArr[i5]);
        }
    }
}
