package d;

import a.o;
import android.content.Intent;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e2.a {
    @Override // e2.a
    public final Object T(int i4, Intent intent) {
        return new c.b(i4, intent);
    }

    @Override // e2.a
    public final Intent t(o oVar, Object obj) {
        Intent intent = (Intent) obj;
        j.q(oVar, "context");
        return intent;
    }
}
