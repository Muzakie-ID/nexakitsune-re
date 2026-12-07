package z0;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class u extends g2.j implements androidx.lifecycle.u0, a.e0, c.j, m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Activity f5262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f5263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f5264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f5265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ v f5266j;

    public u(f.m mVar) {
        this.f5266j = mVar;
        Handler handler = new Handler();
        this.f5265i = new j0();
        this.f5262f = mVar;
        this.f5263g = mVar;
        this.f5264h = handler;
    }

    @Override // z0.m0
    public final void b() {
        this.f5266j.getClass();
    }

    @Override // androidx.lifecycle.u0
    public final androidx.lifecycle.t0 f() {
        return this.f5266j.f();
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.w h() {
        return this.f5266j.f5270r;
    }

    @Override // g2.j
    public final View j0(int i4) {
        return this.f5266j.findViewById(i4);
    }

    @Override // g2.j
    public final boolean n0() {
        Window window = this.f5266j.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }
}
