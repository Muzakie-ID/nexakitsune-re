package n0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputContentInfo f3542a;

    public g(Object obj) {
        this.f3542a = (InputContentInfo) obj;
    }

    @Override // n0.h
    public final ClipDescription a() {
        return this.f3542a.getDescription();
    }

    @Override // n0.h
    public final Object b() {
        return this.f3542a;
    }

    @Override // n0.h
    public final Uri c() {
        return this.f3542a.getContentUri();
    }

    @Override // n0.h
    public final void d() {
        this.f3542a.requestPermission();
    }

    @Override // n0.h
    public final Uri e() {
        return this.f3542a.getLinkUri();
    }

    public g(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f3542a = new InputContentInfo(uri, clipDescription, uri2);
    }
}
