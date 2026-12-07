package q1;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import k.l3;

/* JADX INFO: loaded from: classes.dex */
public final class d extends r0.b {
    public static final Parcelable.Creator<d> CREATOR = new l3(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4230i;

    public d(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4226e = parcel.readInt();
        this.f4227f = parcel.readInt();
        this.f4228g = parcel.readInt() == 1;
        this.f4229h = parcel.readInt() == 1;
        this.f4230i = parcel.readInt() == 1;
    }

    @Override // r0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f4315c, i4);
        parcel.writeInt(this.f4226e);
        parcel.writeInt(this.f4227f);
        parcel.writeInt(this.f4228g ? 1 : 0);
        parcel.writeInt(this.f4229h ? 1 : 0);
        parcel.writeInt(this.f4230i ? 1 : 0);
    }

    public d(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
        super(absSavedState);
        this.f4226e = bottomSheetBehavior.L;
        this.f4227f = bottomSheetBehavior.f785e;
        this.f4228g = bottomSheetBehavior.f779b;
        this.f4229h = bottomSheetBehavior.I;
        this.f4230i = bottomSheetBehavior.J;
    }
}
