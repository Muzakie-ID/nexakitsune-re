package k0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentInfo.Builder f3038a;

    public d(ClipData clipData, int i4) {
        this.f3038a = d2.e.e(clipData, i4);
    }

    @Override // k0.e
    public final h a() {
        return new h(new f.r0(this.f3038a.build()));
    }

    @Override // k0.e
    public final void c(Bundle bundle) {
        this.f3038a.setExtras(bundle);
    }

    @Override // k0.e
    public final void d(Uri uri) {
        this.f3038a.setLinkUri(uri);
    }

    @Override // k0.e
    public final void e(int i4) {
        this.f3038a.setFlags(i4);
    }
}
