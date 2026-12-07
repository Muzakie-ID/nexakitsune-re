package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import l1.a;
import l1.b;
import l1.c;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f402a;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f402a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f403b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f3478e);
        }
        remoteActionCompat.f403b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f404c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f3478e);
        }
        remoteActionCompat.f404c = charSequence2;
        remoteActionCompat.f405d = (PendingIntent) aVar.f(remoteActionCompat.f405d, 4);
        boolean z3 = remoteActionCompat.f406e;
        if (aVar.e(5)) {
            z3 = ((b) aVar).f3478e.readInt() != 0;
        }
        remoteActionCompat.f406e = z3;
        boolean z4 = remoteActionCompat.f407f;
        if (aVar.e(6)) {
            z4 = ((b) aVar).f3478e.readInt() != 0;
        }
        remoteActionCompat.f407f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f402a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f403b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f3478e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f404c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f405d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z3 = remoteActionCompat.f406e;
        aVar.h(5);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = remoteActionCompat.f407f;
        aVar.h(6);
        parcel.writeInt(z4 ? 1 : 0);
    }
}
