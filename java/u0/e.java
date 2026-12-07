package u0;

import android.os.Parcel;
import android.os.Parcelable;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class e extends r0.b {
    public static final Parcelable.Creator<e> CREATOR = new l3(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4656i;

    public e(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4652e = 0;
        this.f4652e = parcel.readInt();
        this.f4653f = parcel.readInt();
        this.f4654g = parcel.readInt();
        this.f4655h = parcel.readInt();
        this.f4656i = parcel.readInt();
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeInt(this.f4652e);
        parcel.writeInt(this.f4653f);
        parcel.writeInt(this.f4654g);
        parcel.writeInt(this.f4655h);
        parcel.writeInt(this.f4656i);
    }
}
