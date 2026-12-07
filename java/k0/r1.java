package k0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1.j f3098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f3100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f3101d;

    public r1(q1.j jVar) {
        super(0);
        this.f3101d = new HashMap();
        this.f3098a = jVar;
    }

    public final u1 a(WindowInsetsAnimation windowInsetsAnimation) {
        u1 u1Var = (u1) this.f3101d.get(windowInsetsAnimation);
        if (u1Var == null) {
            u1Var = new u1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                u1Var.f3110a = new s1(windowInsetsAnimation);
            }
            this.f3101d.put(windowInsetsAnimation, u1Var);
        }
        return u1Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        q1.j jVar = this.f3098a;
        a(windowInsetsAnimation);
        jVar.f4253b.setTranslationY(0.0f);
        this.f3101d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        q1.j jVar = this.f3098a;
        a(windowInsetsAnimation);
        View view = jVar.f4253b;
        int[] iArr = jVar.f4256e;
        view.getLocationOnScreen(iArr);
        jVar.f4254c = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f3100c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f3100c = arrayList2;
            this.f3099b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationJ = y.j(list.get(size));
            u1 u1VarA = a(windowInsetsAnimationJ);
            u1VarA.f3110a.d(windowInsetsAnimationJ.getFraction());
            this.f3100c.add(u1VarA);
        }
        q1.j jVar = this.f3098a;
        h2 h2VarG = h2.g(null, windowInsets);
        jVar.a(h2VarG, this.f3099b);
        return h2VarG.f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        q1.j jVar = this.f3098a;
        a(windowInsetsAnimation);
        d0.c cVarC = d0.c.c(bounds.getLowerBound());
        d0.c cVarC2 = d0.c.c(bounds.getUpperBound());
        View view = jVar.f4253b;
        int[] iArr = jVar.f4256e;
        view.getLocationOnScreen(iArr);
        int i4 = jVar.f4254c - iArr[1];
        jVar.f4255d = i4;
        view.setTranslationY(i4);
        y.m();
        return y.h(cVarC.d(), cVarC2.d());
    }
}
