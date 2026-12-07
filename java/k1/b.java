package k1;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1.a f3152a;

    public b(t1.a aVar) {
        this.f3152a = aVar;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f3152a.f4534b.f4548o;
        if (colorStateList != null) {
            e0.b.h(drawable, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        t1.c cVar = this.f3152a.f4534b;
        ColorStateList colorStateList = cVar.f4548o;
        if (colorStateList != null) {
            e0.b.g(drawable, colorStateList.getColorForState(cVar.f4552s, colorStateList.getDefaultColor()));
        }
    }
}
