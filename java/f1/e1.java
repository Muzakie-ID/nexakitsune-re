package f1;

import android.os.Parcel;
import android.os.Parcelable;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends r0.b {
    public static final Parcelable.Creator<e1> CREATOR = new l3(5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Parcelable f1623e;

    public e1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1623e = parcel.readParcelable(classLoader == null ? u0.class.getClassLoader() : classLoader);
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeParcelable(this.f1623e, 0);
    }
}
