package k0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h2 f3073a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f3075c;

    public k0(View view, t tVar) {
        this.f3074b = view;
        this.f3075c = tVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        h2 h2VarG = h2.g(view, windowInsets);
        int i4 = Build.VERSION.SDK_INT;
        t tVar = this.f3075c;
        if (i4 < 30) {
            l0.a(windowInsets, this.f3074b);
            if (h2VarG.equals(this.f3073a)) {
                return tVar.m(view, h2VarG).f();
            }
        }
        this.f3073a = h2VarG;
        h2 h2VarM = tVar.m(view, h2VarG);
        if (i4 >= 30) {
            return h2VarM.f();
        }
        WeakHashMap weakHashMap = w0.f3122a;
        j0.c(view);
        return h2VarM.f();
    }
}
