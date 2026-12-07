package g;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j f1989n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1990o;

    @Override // g.h, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // g.h, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f1990o) {
            super.mutate();
            b bVar = (b) this.f1989n;
            bVar.I = bVar.I.clone();
            bVar.J = bVar.J.clone();
            this.f1990o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public abstract boolean onStateChange(int[] iArr);
}
