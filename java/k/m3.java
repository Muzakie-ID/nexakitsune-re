package k;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class m3 extends r0.b {
    public static final Parcelable.Creator<m3> CREATOR = new l3(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2815e;

    public m3(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2815e = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f2815e + "}";
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeValue(Boolean.valueOf(this.f2815e));
    }
}
