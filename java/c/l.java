package c;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new a(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IntentSender f701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Intent f702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f704f;

    public l(IntentSender intentSender, Intent intent, int i4, int i5) {
        g2.j.q(intentSender, "intentSender");
        this.f701c = intentSender;
        this.f702d = intent;
        this.f703e = i4;
        this.f704f = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        g2.j.q(parcel, "dest");
        parcel.writeParcelable(this.f701c, i4);
        parcel.writeParcelable(this.f702d, i4);
        parcel.writeInt(this.f703e);
        parcel.writeInt(this.f704f);
    }
}
