package android.content.pm;

import android.os.Parcel;
import android.os.Parcelable;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
public class VerifierInfo implements Parcelable {
    public static final Parcelable.Creator<VerifierInfo> CREATOR = new Parcelable.Creator<VerifierInfo>() { // from class: android.content.pm.VerifierInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerifierInfo createFromParcel(Parcel parcel) {
            return new VerifierInfo(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerifierInfo[] newArray(int i4) {
            return new VerifierInfo[i4];
        }
    };

    public /* synthetic */ VerifierInfo(Parcel parcel, int i4) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        throw new RuntimeException("Stub!");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        throw new RuntimeException("Stub!");
    }

    public VerifierInfo(String str, PublicKey publicKey) {
        throw new RuntimeException("Stub!");
    }

    private VerifierInfo(Parcel parcel) {
        throw new RuntimeException("Stub!");
    }
}
