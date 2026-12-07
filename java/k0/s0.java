package k0;

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static h b(View view, h hVar) {
        ContentInfo contentInfoL = hVar.f3062a.l();
        Objects.requireNonNull(contentInfoL);
        ContentInfo contentInfoG = d2.e.g(contentInfoL);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoG);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoG ? hVar : new h(new f.r0(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, u uVar) {
        if (uVar == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new t0(uVar));
        }
    }
}
