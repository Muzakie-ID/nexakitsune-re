package j1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends r {
    public static final c A;
    public static final c B;
    public static final c C;
    public static final c D;
    public static final c E;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String[] f2516z = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    static {
        new b(0);
        A = new c(PointF.class, "topLeft", 0);
        B = new c(PointF.class, "bottomRight", 1);
        C = new c(PointF.class, "bottomRight", 2);
        D = new c(PointF.class, "topLeft", 3);
        E = new c(PointF.class, "position", 4);
    }

    public static void H(y yVar) {
        View view = yVar.f2586b;
        WeakHashMap weakHashMap = w0.f3122a;
        if (!k0.i0.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = yVar.f2585a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", yVar.f2586b.getParent());
    }

    @Override // j1.r
    public final void d(y yVar) {
        H(yVar);
    }

    @Override // j1.r
    public final void g(y yVar) {
        H(yVar);
    }

    @Override // j1.r
    public final Animator k(ViewGroup viewGroup, y yVar, y yVar2) {
        int i4;
        g gVar;
        Animator animatorOfObject;
        if (yVar == null || yVar2 == null) {
            return null;
        }
        HashMap map = yVar.f2585a;
        HashMap map2 = yVar2.f2585a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i5 = rect.left;
        int i6 = rect2.left;
        int i7 = rect.top;
        int i8 = rect2.top;
        int i9 = rect.right;
        int i10 = rect2.right;
        int i11 = rect.bottom;
        int i12 = rect2.bottom;
        int i13 = i9 - i5;
        int i14 = i11 - i7;
        int i15 = i10 - i6;
        int i16 = i12 - i8;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i13 == 0 || i14 == 0) && (i15 == 0 || i16 == 0)) {
            i4 = 0;
        } else {
            i4 = (i5 == i6 && i7 == i8) ? 0 : 1;
            if (i9 != i10 || i11 != i12) {
                i4++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i4++;
        }
        int i17 = i4;
        if (i17 <= 0) {
            return null;
        }
        View view = yVar2.f2586b;
        z.a(view, i5, i7, i9, i11);
        if (i17 != 2) {
            gVar = this;
            if (i5 == i6 && i7 == i8) {
                gVar.f2574v.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, C, (TypeConverter) null, a2.f.a(i9, i11, i10, i12));
            } else {
                gVar.f2574v.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, D, (TypeConverter) null, a2.f.a(i5, i7, i6, i8));
            }
        } else if (i13 == i15 && i14 == i16) {
            gVar = this;
            gVar.f2574v.getClass();
            animatorOfObject = ObjectAnimator.ofObject(view, E, (TypeConverter) null, a2.f.a(i5, i7, i6, i8));
        } else {
            gVar = this;
            f fVar = new f();
            fVar.f2509e = view;
            gVar.f2574v.getClass();
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(fVar, A, (TypeConverter) null, a2.f.a(i5, i7, i6, i8));
            gVar.f2574v.getClass();
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(fVar, B, (TypeConverter) null, a2.f.a(i9, i11, i10, i12));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new d(fVar));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            e2.a.k0(viewGroup4, true);
            gVar.a(new e(viewGroup4));
        }
        return animatorOfObject;
    }

    @Override // j1.r
    public final String[] p() {
        return f2516z;
    }
}
