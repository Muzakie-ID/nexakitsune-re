package k0;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements OnReceiveContentListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f3105a;

    public t0(u uVar) {
        this.f3105a = uVar;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        h hVar = new h(new f.r0(contentInfo));
        h hVarA = ((o0.u) this.f3105a).a(view, hVar);
        if (hVarA == null) {
            return null;
        }
        if (hVarA == hVar) {
            return contentInfo;
        }
        ContentInfo contentInfoL = hVarA.f3062a.l();
        Objects.requireNonNull(contentInfoL);
        return d2.e.g(contentInfoL);
    }
}
