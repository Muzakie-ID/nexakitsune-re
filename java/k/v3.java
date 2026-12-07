package k;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v3 implements p, j.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f2951a;

    public /* synthetic */ v3(Toolbar toolbar) {
        this.f2951a = toolbar;
    }

    @Override // j.m
    public final void g(j.o oVar) {
        Toolbar toolbar = this.f2951a;
        m mVar = toolbar.f319a.f276t;
        if (mVar == null || !mVar.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.G.f1371c).iterator();
            if (it.hasNext()) {
                androidx.lifecycle.x.q(it.next());
                throw null;
            }
        }
    }

    @Override // j.m
    public final boolean h(j.o oVar, MenuItem menuItem) {
        this.f2951a.getClass();
        return false;
    }
}
