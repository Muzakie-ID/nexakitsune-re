package com.google.android.material.transformation;

import a2.f;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g2.j;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.a0;
import k0.l0;
import k0.w0;
import n1.a;
import n1.b;
import n1.c;
import n1.d;
import top.niunaijun.blackbox.R;
import y.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f1081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f1083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1085h;

    public FabTransformationBehavior() {
        this.f1080c = new Rect();
        this.f1081d = new RectF();
        this.f1082e = new RectF();
        this.f1083f = new int[2];
    }

    public static float B(a0 a0Var, d dVar, float f4) {
        long j4 = dVar.f3550a;
        d dVarD = ((c) a0Var.f2619b).d("expansion");
        return a.a(f4, 0.0f, dVar.b().getInterpolation((((dVarD.f3550a + dVarD.f3551b) + 17) - j4) / dVar.f3551b));
    }

    public static Pair y(float f4, float f5, boolean z3, a0 a0Var) {
        d dVarD;
        d dVarD2;
        if (f4 == 0.0f || f5 == 0.0f) {
            dVarD = ((c) a0Var.f2619b).d("translationXLinear");
            dVarD2 = ((c) a0Var.f2619b).d("translationYLinear");
        } else if ((!z3 || f5 >= 0.0f) && (z3 || f5 <= 0.0f)) {
            dVarD = ((c) a0Var.f2619b).d("translationXCurveDownwards");
            dVarD2 = ((c) a0Var.f2619b).d("translationYCurveDownwards");
        } else {
            dVarD = ((c) a0Var.f2619b).d("translationXCurveUpwards");
            dVarD2 = ((c) a0Var.f2619b).d("translationYCurveUpwards");
        }
        return new Pair(dVarD, dVarD2);
    }

    public final float A(View view, View view2, f fVar) {
        RectF rectF = this.f1081d;
        RectF rectF2 = this.f1082e;
        C(view, rectF);
        rectF.offset(this.f1084g, this.f1085h);
        C(view2, rectF2);
        fVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void C(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f1083f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract a0 D(Context context, boolean z3);

    @Override // com.google.android.material.transformation.ExpandableBehavior, y.b
    public final boolean f(View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // y.b
    public final void g(e eVar) {
        if (eVar.f5008h == 0) {
            eVar.f5008h = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet x(View view, View view2, boolean z3, boolean z4) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        a0 a0VarD = D(view2.getContext(), z3);
        if (z3) {
            this.f1084g = view.getTranslationX();
            this.f1085h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        WeakHashMap weakHashMap = w0.f3122a;
        float fI = l0.i(view2) - l0.i(view);
        if (z3) {
            if (!z4) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        ((c) a0VarD.f2619b).d("elevation").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        RectF rectF = this.f1081d;
        float fZ = z(view, view2, (f) a0VarD.f2620c);
        float fA = A(view, view2, (f) a0VarD.f2620c);
        Pair pairY = y(fZ, fA, z3, a0VarD);
        d dVar = (d) pairY.first;
        d dVar2 = (d) pairY.second;
        if (z3) {
            if (!z4) {
                view2.setTranslationX(-fZ);
                view2.setTranslationY(-fA);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fB = B(a0VarD, dVar, -fZ);
            float fB2 = B(a0VarD, dVar2, -fA);
            Rect rect = this.f1080c;
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            RectF rectF2 = this.f1082e;
            C(view2, rectF2);
            rectF2.offset(fB, fB2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fZ);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fA);
        }
        dVar.a(objectAnimatorOfFloat2);
        dVar2.a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat3);
        rectF.width();
        rectF.height();
        float fZ2 = z(view, view2, (f) a0VarD.f2620c);
        float fA2 = A(view, view2, (f) a0VarD.f2620c);
        Pair pairY2 = y(fZ2, fA2, z3, a0VarD);
        d dVar3 = (d) pairY2.first;
        d dVar4 = (d) pairY2.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z3) {
            fZ2 = this.f1084g;
        }
        fArr[0] = fZ2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z3) {
            fA2 = this.f1085h;
        }
        fArr2[0] = fA2;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        dVar3.a(objectAnimatorOfFloat7);
        dVar4.a(objectAnimatorOfFloat8);
        arrayList.add(objectAnimatorOfFloat7);
        arrayList.add(objectAnimatorOfFloat8);
        boolean z5 = view2 instanceof ViewGroup;
        if (z5) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if (z5) {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup != null) {
                if (z3) {
                    if (!z4) {
                        b.f3547a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, b.f3547a, 1.0f);
                } else {
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, b.f3547a, 0.0f);
                }
                ((c) a0VarD.f2619b).d("contentFade").a(objectAnimatorOfFloat4);
                arrayList.add(objectAnimatorOfFloat4);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        j.t0(animatorSet, arrayList);
        animatorSet.addListener(new z1.b(z3, view2, view));
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i4));
        }
        return animatorSet;
    }

    public final float z(View view, View view2, f fVar) {
        RectF rectF = this.f1081d;
        RectF rectF2 = this.f1082e;
        C(view, rectF);
        rectF.offset(this.f1084g, this.f1085h);
        C(view2, rectF2);
        fVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1080c = new Rect();
        this.f1081d = new RectF();
        this.f1082e = new RectF();
        this.f1083f = new int[2];
    }
}
