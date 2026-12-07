package z1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class n extends l {
    public StateListAnimator K;

    @Override // z1.l
    public final float e() {
        return this.f5368s.getElevation();
    }

    @Override // z1.l
    public final void f(Rect rect) {
        if (((FloatingActionButton) this.f5369t.f5321b).f942k) {
            super.f(rect);
            return;
        }
        if (this.f5355f) {
            FloatingActionButton floatingActionButton = this.f5368s;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i4 = this.f5360k;
            if (sizeDimension < i4) {
                int sizeDimension2 = (i4 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // z1.l
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i4) {
        Drawable layerDrawable;
        g2.g gVarS = s();
        this.f5351b = gVarS;
        gVarS.setTintList(colorStateList);
        if (mode != null) {
            this.f5351b.setTintMode(mode);
        }
        g2.g gVar = this.f5351b;
        FloatingActionButton floatingActionButton = this.f5368s;
        gVar.i(floatingActionButton.getContext());
        if (i4 > 0) {
            Context context = floatingActionButton.getContext();
            g2.l lVar = this.f5350a;
            lVar.getClass();
            a aVar = new a(lVar);
            Object obj = b0.e.f632a;
            int iA = b0.d.a(context, R.color.design_fab_stroke_top_outer_color);
            int iA2 = b0.d.a(context, R.color.design_fab_stroke_top_inner_color);
            int iA3 = b0.d.a(context, R.color.design_fab_stroke_end_inner_color);
            int iA4 = b0.d.a(context, R.color.design_fab_stroke_end_outer_color);
            aVar.f5309i = iA;
            aVar.f5310j = iA2;
            aVar.f5311k = iA3;
            aVar.f5312l = iA4;
            float f4 = i4;
            if (aVar.f5308h != f4) {
                aVar.f5308h = f4;
                aVar.f5302b.setStrokeWidth(f4 * 1.3333f);
                aVar.f5314n = true;
                aVar.invalidateSelf();
            }
            if (colorStateList != null) {
                aVar.f5313m = colorStateList.getColorForState(aVar.getState(), aVar.f5313m);
            }
            aVar.f5316p = colorStateList;
            aVar.f5314n = true;
            aVar.invalidateSelf();
            this.f5353d = aVar;
            a aVar2 = this.f5353d;
            aVar2.getClass();
            g2.g gVar2 = this.f5351b;
            gVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{aVar2, gVar2});
        } else {
            this.f5353d = null;
            layerDrawable = this.f5351b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(e2.b.a(colorStateList2), layerDrawable, null);
        this.f5352c = rippleDrawable;
        this.f5354e = rippleDrawable;
    }

    @Override // z1.l
    public final void h() {
    }

    @Override // z1.l
    public final void i() {
        q();
    }

    @Override // z1.l
    public final void j(int[] iArr) {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // z1.l
    public final void k(float f4, float f5, float f6) {
        int i4 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f5368s;
        if (floatingActionButton.getStateListAnimator() == this.K) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(l.E, r(f4, f6));
            stateListAnimator.addState(l.F, r(f4, f5));
            stateListAnimator.addState(l.G, r(f4, f5));
            stateListAnimator.addState(l.H, r(f4, f5));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f4).setDuration(0L));
            if (i4 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(l.f5349z);
            stateListAnimator.addState(l.I, animatorSet);
            stateListAnimator.addState(l.J, r(0.0f, 0.0f));
            this.K = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (o()) {
            q();
        }
    }

    @Override // z1.l
    public final void m(ColorStateList colorStateList) {
        Drawable drawable = this.f5352c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(e2.b.a(colorStateList));
        } else {
            super.m(colorStateList);
        }
    }

    @Override // z1.l
    public final boolean o() {
        return ((FloatingActionButton) this.f5369t.f5321b).f942k || (this.f5355f && this.f5368s.getSizeDimension() < this.f5360k);
    }

    @Override // z1.l
    public final void p() {
    }

    public final AnimatorSet r(float f4, float f5) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.f5368s;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f4).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f5).setDuration(100L));
        animatorSet.setInterpolator(l.f5349z);
        return animatorSet;
    }

    public final g2.g s() {
        g2.l lVar = this.f5350a;
        lVar.getClass();
        return new m(lVar);
    }
}
