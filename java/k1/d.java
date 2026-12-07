package k1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3157a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3158b;

    public d(z1.a aVar) {
        this.f3158b = aVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        switch (this.f3157a) {
            case 0:
                return ((Drawable.ConstantState) this.f3158b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f3157a) {
            case 0:
                return ((Drawable.ConstantState) this.f3158b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i4 = this.f3157a;
        Object obj = this.f3158b;
        switch (i4) {
            case 0:
                e eVar = new e(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) obj).newDrawable();
                eVar.f3166a = drawableNewDrawable;
                drawableNewDrawable.setCallback(eVar.f3164f);
                return eVar;
            default:
                return (z1.a) obj;
        }
    }

    public /* synthetic */ d(z1.a aVar, int i4) {
        this(aVar);
    }

    public d(Drawable.ConstantState constantState) {
        this.f3158b = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f3157a) {
            case 0:
                e eVar = new e(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f3158b).newDrawable(resources);
                eVar.f3166a = drawableNewDrawable;
                drawableNewDrawable.setCallback(eVar.f3164f);
                return eVar;
            default:
                return super.newDrawable(resources);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f3157a) {
            case 0:
                e eVar = new e(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f3158b).newDrawable(resources, theme);
                eVar.f3166a = drawableNewDrawable;
                drawableNewDrawable.setCallback(eVar.f3164f);
                return eVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
