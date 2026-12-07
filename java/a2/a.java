package a2;

import android.os.Parcel;
import android.os.Parcelable;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class a extends r0.b {
    public static final Parcelable.Creator<a> CREATOR = new l3(9);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f116e;

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f116e = parcel.readInt() == 1;
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeInt(this.f116e ? 1 : 0);
    }
}
