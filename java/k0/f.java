package k0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3053a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClipData f3054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Uri f3057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f3058f;

    public f(f fVar) {
        ClipData clipData = fVar.f3054b;
        clipData.getClass();
        this.f3054b = clipData;
        int i4 = fVar.f3055c;
        if (i4 < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 5));
        }
        if (i4 > 5) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 5));
        }
        this.f3055c = i4;
        int i5 = fVar.f3056d;
        if ((i5 & 1) == i5) {
            this.f3056d = i5;
            this.f3057e = fVar.f3057e;
            this.f3058f = fVar.f3058f;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i5) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }

    @Override // k0.e
    public final h a() {
        return new h(new f(this));
    }

    @Override // k0.g
    public final ClipData b() {
        return this.f3054b;
    }

    @Override // k0.e
    public final void c(Bundle bundle) {
        this.f3058f = bundle;
    }

    @Override // k0.e
    public final void d(Uri uri) {
        this.f3057e = uri;
    }

    @Override // k0.e
    public final void e(int i4) {
        this.f3056d = i4;
    }

    @Override // k0.g
    public final int i() {
        return this.f3056d;
    }

    @Override // k0.g
    public final ContentInfo l() {
        return null;
    }

    @Override // k0.g
    public final int p() {
        return this.f3055c;
    }

    public final String toString() {
        String strValueOf;
        String str;
        switch (this.f3053a) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.f3054b.getDescription());
                sb.append(", source=");
                int i4 = this.f3055c;
                if (i4 == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i4 == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i4 == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i4 == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i4 != 4) {
                    strValueOf = i4 != 5 ? String.valueOf(i4) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i5 = this.f3056d;
                sb.append((i5 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i5));
                if (this.f3057e == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + this.f3057e.toString().length() + ")";
                }
                sb.append(str);
                return androidx.lifecycle.x.h(sb, this.f3058f != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public f(ClipData clipData, int i4) {
        this.f3054b = clipData;
        this.f3055c = i4;
    }
}
