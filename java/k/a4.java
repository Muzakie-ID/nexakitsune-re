package k;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a4 extends r0.b {
    public static final Parcelable.Creator<a4> CREATOR = new l3(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2634f;

    public a4(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2633e = parcel.readInt();
        this.f2634f = parcel.readInt() != 0;
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeInt(this.f2633e);
        parcel.writeInt(this.f2634f ? 1 : 0);
    }
}
