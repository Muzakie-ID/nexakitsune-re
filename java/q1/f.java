package q1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f4236a;

    public f(h hVar) {
        this.f4236a = hVar;
    }

    @Override // q1.c
    public final void b(View view) {
    }

    @Override // q1.c
    public final void c(View view, int i4) {
        if (i4 == 5) {
            this.f4236a.cancel();
        }
    }
}
