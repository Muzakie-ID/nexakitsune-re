package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import l1.a;
import l1.b;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i4 = iconCompat.f409a;
        if (aVar.e(1)) {
            i4 = ((b) aVar).f3478e.readInt();
        }
        iconCompat.f409a = i4;
        byte[] bArr = iconCompat.f411c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f3478e;
            int i5 = parcel.readInt();
            if (i5 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i5];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f411c = bArr;
        iconCompat.f412d = aVar.f(iconCompat.f412d, 3);
        int i6 = iconCompat.f413e;
        if (aVar.e(4)) {
            i6 = ((b) aVar).f3478e.readInt();
        }
        iconCompat.f413e = i6;
        int i7 = iconCompat.f414f;
        if (aVar.e(5)) {
            i7 = ((b) aVar).f3478e.readInt();
        }
        iconCompat.f414f = i7;
        iconCompat.f415g = (ColorStateList) aVar.f(iconCompat.f415g, 6);
        String string = iconCompat.f417i;
        if (aVar.e(7)) {
            string = ((b) aVar).f3478e.readString();
        }
        iconCompat.f417i = string;
        String string2 = iconCompat.f418j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f3478e.readString();
        }
        iconCompat.f418j = string2;
        iconCompat.f416h = PorterDuff.Mode.valueOf(iconCompat.f417i);
        switch (iconCompat.f409a) {
            case -1:
                Parcelable parcelable = iconCompat.f412d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f410b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                Parcelable parcelable2 = iconCompat.f412d;
                if (parcelable2 != null) {
                    iconCompat.f410b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f411c;
                    iconCompat.f410b = bArr3;
                    iconCompat.f409a = 3;
                    iconCompat.f413e = 0;
                    iconCompat.f414f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                String str = new String(iconCompat.f411c, Charset.forName("UTF-16"));
                iconCompat.f410b = str;
                if (iconCompat.f409a == 2 && iconCompat.f418j == null) {
                    iconCompat.f418j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f410b = iconCompat.f411c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f417i = iconCompat.f416h.name();
        switch (iconCompat.f409a) {
            case -1:
                iconCompat.f412d = (Parcelable) iconCompat.f410b;
                break;
            case 1:
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                iconCompat.f412d = (Parcelable) iconCompat.f410b;
                break;
            case 2:
                iconCompat.f411c = ((String) iconCompat.f410b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f411c = (byte[]) iconCompat.f410b;
                break;
            case 4:
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                iconCompat.f411c = iconCompat.f410b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i4 = iconCompat.f409a;
        if (-1 != i4) {
            aVar.h(1);
            ((b) aVar).f3478e.writeInt(i4);
        }
        byte[] bArr = iconCompat.f411c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f3478e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f412d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f3478e.writeParcelable(parcelable, 0);
        }
        int i5 = iconCompat.f413e;
        if (i5 != 0) {
            aVar.h(4);
            ((b) aVar).f3478e.writeInt(i5);
        }
        int i6 = iconCompat.f414f;
        if (i6 != 0) {
            aVar.h(5);
            ((b) aVar).f3478e.writeInt(i6);
        }
        ColorStateList colorStateList = iconCompat.f415g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f3478e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f417i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f3478e.writeString(str);
        }
        String str2 = iconCompat.f418j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f3478e.writeString(str2);
        }
    }
}
