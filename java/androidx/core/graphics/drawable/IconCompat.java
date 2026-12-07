package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import e0.d;
import java.lang.reflect.InvocationTargetException;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f408k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f410b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f418j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f409a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f411c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f412d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f413e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f414f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f415g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f416h = f408k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f417i = null;

    public final String toString() {
        String str;
        int iIntValue;
        if (this.f409a == -1) {
            return String.valueOf(this.f410b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f409a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f409a) {
            case 1:
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.f410b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f410b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f418j);
                sb.append(" id=");
                Object[] objArr = new Object[1];
                int i4 = this.f409a;
                if (i4 == -1) {
                    int i5 = Build.VERSION.SDK_INT;
                    Object obj = this.f410b;
                    if (i5 >= 28) {
                        iIntValue = d.a(obj);
                    } else {
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
                        } catch (IllegalAccessException e4) {
                            Log.e("IconCompat", "Unable to get icon resource", e4);
                            iIntValue = 0;
                        } catch (NoSuchMethodException e5) {
                            Log.e("IconCompat", "Unable to get icon resource", e5);
                            iIntValue = 0;
                        } catch (InvocationTargetException e6) {
                            Log.e("IconCompat", "Unable to get icon resource", e6);
                            iIntValue = 0;
                        }
                    }
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f413e;
                }
                objArr[0] = Integer.valueOf(iIntValue);
                sb.append(String.format("0x%08x", objArr));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f413e);
                if (this.f414f != 0) {
                    sb.append(" off=");
                    sb.append(this.f414f);
                }
                break;
            case 4:
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                sb.append(" uri=");
                sb.append(this.f410b);
                break;
        }
        if (this.f415g != null) {
            sb.append(" tint=");
            sb.append(this.f415g);
        }
        if (this.f416h != f408k) {
            sb.append(" mode=");
            sb.append(this.f416h);
        }
        sb.append(")");
        return sb.toString();
    }
}
