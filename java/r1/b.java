package r1;

import android.os.Parcel;
import android.os.Parcelable;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class b extends r0.b {
    public static final Parcelable.Creator<b> CREATOR = new l3(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4316e;

    public b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            b.class.getClassLoader();
        }
        this.f4316e = parcel.readInt() == 1;
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeInt(this.f4316e ? 1 : 0);
    }
}
