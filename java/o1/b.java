package o1;

import android.os.Parcel;
import android.os.Parcelable;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class b extends r0.b {
    public static final Parcelable.Creator<b> CREATOR = new l3(6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3615i;

    public b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3611e = parcel.readByte() != 0;
        this.f3612f = parcel.readByte() != 0;
        this.f3613g = parcel.readInt();
        this.f3614h = parcel.readFloat();
        this.f3615i = parcel.readByte() != 0;
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeByte(this.f3611e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3612f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f3613g);
        parcel.writeFloat(this.f3614h);
        parcel.writeByte(this.f3615i ? (byte) 1 : (byte) 0);
    }
}
