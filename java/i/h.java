package i;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.x;
import j.f0;
import j.w;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class h implements b, g0.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h f2198e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2202d;

    public h(int i4) {
        if (i4 == 2) {
            this.f2199a = new r.e(10, 1);
            this.f2202d = new p.k();
            this.f2201c = new ArrayList();
            this.f2200b = new HashSet();
            return;
        }
        if (i4 == 5) {
            this.f2199a = new p.b();
            this.f2200b = new SparseArray();
            this.f2201c = new p.e();
            this.f2202d = new p.b();
            return;
        }
        int i5 = 7;
        if (i4 == 6) {
            this.f2201c = new ArrayList();
            this.f2199a = null;
            this.f2200b = null;
            this.f2202d = new k.d(i5, this);
            return;
        }
        if (i4 == 7) {
            this.f2199a = new Object();
            this.f2200b = new Handler(Looper.getMainLooper(), new i2.e(this));
        } else {
            this.f2199a = new r.e(256, 0);
            this.f2200b = new r.e(256, 0);
            this.f2201c = new r.e(256, 0);
            this.f2202d = new r.i[32];
        }
    }

    @Override // i.b
    public final boolean a(c cVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f2199a).onActionItemClicked(h(cVar), new w((Context) this.f2200b, (f0.b) menuItem));
    }

    @Override // i.b
    public final boolean b(c cVar, j.o oVar) {
        return ((ActionMode.Callback) this.f2199a).onPrepareActionMode(h(cVar), i(oVar));
    }

    @Override // g0.c
    public final void c() {
        ((View) this.f2199a).clearAnimation();
        ((ViewGroup) this.f2200b).endViewTransition((View) this.f2199a);
        ((z0.f) this.f2201c).b();
    }

    @Override // i.b
    public final void d(c cVar) {
        ((ActionMode.Callback) this.f2199a).onDestroyActionMode(h(cVar));
    }

    @Override // i.b
    public final boolean e(c cVar, j.o oVar) {
        return ((ActionMode.Callback) this.f2199a).onCreateActionMode(h(cVar), i(oVar));
    }

    public final void f(int[] iArr, ValueAnimator valueAnimator) {
        a2.f fVar = new a2.f(iArr, valueAnimator);
        valueAnimator.addListener((Animator.AnimatorListener) this.f2202d);
        ((ArrayList) this.f2201c).add(fVar);
    }

    public final void g(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((p.k) this.f2202d).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                g(arrayList2.get(i4), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public final i h(c cVar) {
        int size = ((ArrayList) this.f2201c).size();
        for (int i4 = 0; i4 < size; i4++) {
            i iVar = (i) ((ArrayList) this.f2201c).get(i4);
            if (iVar != null && iVar.f2204b == cVar) {
                return iVar;
            }
        }
        i iVar2 = new i((Context) this.f2200b, cVar);
        ((ArrayList) this.f2201c).add(iVar2);
        return iVar2;
    }

    public final Menu i(j.o oVar) {
        Menu menu = (Menu) ((p.k) this.f2202d).getOrDefault(oVar, null);
        if (menu != null) {
            return menu;
        }
        f0 f0Var = new f0((Context) this.f2200b, oVar);
        ((p.k) this.f2202d).put(oVar, f0Var);
        return f0Var;
    }

    public final void j() {
        synchronized (this.f2199a) {
            x.q(this.f2201c);
        }
    }

    public h(Typeface typeface, w0.b bVar) {
        int i4;
        int i5;
        this.f2202d = typeface;
        this.f2199a = bVar;
        this.f2201c = new v0.w(1024);
        w0.b bVar2 = (w0.b) this.f2199a;
        int iA = bVar2.a(6);
        if (iA != 0) {
            int i6 = iA + bVar2.f4948a;
            i4 = bVar2.f4949b.getInt(bVar2.f4949b.getInt(i6) + i6);
        } else {
            i4 = 0;
        }
        this.f2200b = new char[i4 * 2];
        w0.b bVar3 = (w0.b) this.f2199a;
        int iA2 = bVar3.a(6);
        if (iA2 != 0) {
            int i7 = iA2 + bVar3.f4948a;
            i5 = bVar3.f4949b.getInt(bVar3.f4949b.getInt(i7) + i7);
        } else {
            i5 = 0;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            v0.q qVar = new v0.q(this, i8);
            w0.a aVarC = qVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? aVarC.f4949b.getInt(iA3 + aVarC.f4948a) : 0, (char[]) this.f2200b, i8 * 2);
            d3.g.a("invalid metadata codepoint length", qVar.b() > 0);
            ((v0.w) this.f2201c).a(qVar, 0, qVar.b() - 1);
        }
    }
}
