package k2;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class z extends r0.b {
    public static final Parcelable.Creator<z> CREATOR = new l3(12);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f3355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3356f;

    public z(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3355e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3356f = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f3355e) + "}";
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        TextUtils.writeToParcel(this.f3355e, parcel, i4);
        parcel.writeInt(this.f3356f ? 1 : 0);
    }
}
