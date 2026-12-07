package j;

import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;
import f.r0;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActionProvider f2482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f2483b;

    public r(w wVar, ActionProvider actionProvider) {
        this.f2483b = wVar;
        this.f2482a = actionProvider;
    }

    public abstract /* bridge */ /* synthetic */ boolean a();

    public abstract View b(MenuItem menuItem);

    public abstract /* bridge */ /* synthetic */ boolean c();

    public abstract void d(r0 r0Var);
}
