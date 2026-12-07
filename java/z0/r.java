package z0;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class r implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.u, androidx.lifecycle.u0, androidx.lifecycle.i, g1.g {
    public static final Object S = new Object();
    public boolean A;
    public boolean C;
    public ViewGroup D;
    public View E;
    public boolean F;
    public q H;
    public boolean I;
    public float J;
    public boolean K;
    public a1 N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f5227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray f5228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f5229d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f5231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r f5232g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5234i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5239n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5241p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5242q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j0 f5243r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f5244s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public r f5246u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5247v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5248w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f5249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5250y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5251z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5226a = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5230e = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5233h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f5235j = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j0 f5245t = new j0();
    public final boolean B = true;
    public boolean G = true;
    public androidx.lifecycle.m L = androidx.lifecycle.m.f519g;
    public final androidx.lifecycle.b0 O = new androidx.lifecycle.b0();
    public final AtomicInteger Q = new AtomicInteger();
    public final ArrayList R = new ArrayList();
    public androidx.lifecycle.w M = new androidx.lifecycle.w(this);
    public g1.f P = new g1.f(this);

    public void A(View view) {
    }

    public void B(Bundle bundle) {
        this.C = true;
    }

    public void C(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f5245t.J();
        this.f5241p = true;
        this.N = new a1(f());
        View viewT = t(layoutInflater, viewGroup);
        this.E = viewT;
        if (viewT == null) {
            if (this.N.f5054b != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.N = null;
            return;
        }
        this.N.c();
        View view = this.E;
        a1 a1Var = this.N;
        g2.j.q(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, a1Var);
        View view2 = this.E;
        a1 a1Var2 = this.N;
        g2.j.q(view2, "<this>");
        view2.setTag(R.id.view_tree_view_model_store_owner, a1Var2);
        View view3 = this.E;
        a1 a1Var3 = this.N;
        g2.j.q(view3, "<this>");
        view3.setTag(R.id.view_tree_saved_state_registry_owner, a1Var3);
        this.O.d(this.N);
    }

    public final void D() {
        this.f5245t.s(1);
        if (this.E != null) {
            a1 a1Var = this.N;
            a1Var.c();
            if (a1Var.f5054b.f546d.compareTo(androidx.lifecycle.m.f517e) >= 0) {
                this.N.b(androidx.lifecycle.l.ON_DESTROY);
            }
        }
        this.f5226a = 1;
        this.C = false;
        u();
        if (!this.C) {
            throw new f1("Fragment " + this + " did not call through to super.onDestroyView()");
        }
        f.c cVar = new f.c(f(), c1.a.f755d, 0);
        String canonicalName = c1.a.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        p.l lVar = ((c1.a) cVar.h(c1.a.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).f756c;
        if (lVar.f4010e <= 0) {
            this.f5241p = false;
        } else {
            androidx.lifecycle.x.q(lVar.f4009d[0]);
            throw null;
        }
    }

    public final v E() {
        u uVar = this.f5244s;
        v vVar = uVar == null ? null : (v) uVar.f5262f;
        if (vVar != null) {
            return vVar;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context F() {
        Context contextI = i();
        if (contextI != null) {
            return contextI;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View G() {
        View view = this.E;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void H(int i4, int i5, int i6, int i7) {
        if (this.H == null && i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) {
            return;
        }
        e().f5206d = i4;
        e().f5207e = i5;
        e().f5208f = i6;
        e().f5209g = i7;
    }

    public final void I(Bundle bundle) {
        j0 j0Var = this.f5243r;
        if (j0Var != null && (j0Var.A || j0Var.B)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f5231f = bundle;
    }

    @Override // g1.g
    public final g1.e a() {
        return this.P.f2010b;
    }

    public g2.j b() {
        return new m(this);
    }

    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f5247v));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f5248w));
        printWriter.print(" mTag=");
        printWriter.println(this.f5249x);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f5226a);
        printWriter.print(" mWho=");
        printWriter.print(this.f5230e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f5242q);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f5236k);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f5237l);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f5238m);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f5239n);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f5250y);
        printWriter.print(" mDetached=");
        printWriter.print(this.f5251z);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.B);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.A);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.G);
        if (this.f5243r != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f5243r);
        }
        if (this.f5244s != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f5244s);
        }
        if (this.f5246u != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f5246u);
        }
        if (this.f5231f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f5231f);
        }
        if (this.f5227b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f5227b);
        }
        if (this.f5228c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f5228c);
        }
        if (this.f5229d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f5229d);
        }
        r rVarB = this.f5232g;
        if (rVarB == null) {
            j0 j0Var = this.f5243r;
            rVarB = (j0Var == null || (str2 = this.f5233h) == null) ? null : j0Var.f5124c.b(str2);
        }
        if (rVarB != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(rVarB);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f5234i);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        q qVar = this.H;
        printWriter.println(qVar == null ? false : qVar.f5205c);
        q qVar2 = this.H;
        if (qVar2 != null && qVar2.f5206d != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            q qVar3 = this.H;
            printWriter.println(qVar3 == null ? 0 : qVar3.f5206d);
        }
        q qVar4 = this.H;
        if (qVar4 != null && qVar4.f5207e != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            q qVar5 = this.H;
            printWriter.println(qVar5 == null ? 0 : qVar5.f5207e);
        }
        q qVar6 = this.H;
        if (qVar6 != null && qVar6.f5208f != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            q qVar7 = this.H;
            printWriter.println(qVar7 == null ? 0 : qVar7.f5208f);
        }
        q qVar8 = this.H;
        if (qVar8 != null && qVar8.f5209g != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            q qVar9 = this.H;
            printWriter.println(qVar9 == null ? 0 : qVar9.f5209g);
        }
        if (this.D != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.D);
        }
        if (this.E != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.E);
        }
        q qVar10 = this.H;
        if ((qVar10 == null ? null : qVar10.f5203a) != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            q qVar11 = this.H;
            printWriter.println(qVar11 == null ? null : qVar11.f5203a);
        }
        if (i() != null) {
            f.c cVar = new f.c(f(), c1.a.f755d, 0);
            String canonicalName = c1.a.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            p.l lVar = ((c1.a) cVar.h(c1.a.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).f756c;
            if (lVar.f4010e > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                if (lVar.f4010e > 0) {
                    androidx.lifecycle.x.q(lVar.f4009d[0]);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(lVar.f4008c[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f5245t + ":");
        this.f5245t.u(androidx.lifecycle.x.g(str, "  "), fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.lifecycle.i
    public final b1.b d() {
        return b1.a.f633b;
    }

    public final q e() {
        if (this.H == null) {
            q qVar = new q();
            Object obj = S;
            qVar.f5213k = obj;
            qVar.f5214l = obj;
            qVar.f5215m = obj;
            qVar.f5216n = 1.0f;
            qVar.f5217o = null;
            this.H = qVar;
        }
        return this.H;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.lifecycle.u0
    public final androidx.lifecycle.t0 f() {
        if (this.f5243r == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (j() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.f5243r.H.f5170e;
        androidx.lifecycle.t0 t0Var = (androidx.lifecycle.t0) map.get(this.f5230e);
        if (t0Var != null) {
            return t0Var;
        }
        androidx.lifecycle.t0 t0Var2 = new androidx.lifecycle.t0();
        map.put(this.f5230e, t0Var2);
        return t0Var2;
    }

    public final j0 g() {
        if (this.f5244s != null) {
            return this.f5245t;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.w h() {
        return this.M;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final Context i() {
        u uVar = this.f5244s;
        if (uVar == null) {
            return null;
        }
        return uVar.f5263g;
    }

    public final int j() {
        androidx.lifecycle.m mVar = this.L;
        return (mVar == androidx.lifecycle.m.f516d || this.f5246u == null) ? mVar.ordinal() : Math.min(mVar.ordinal(), this.f5246u.j());
    }

    public final j0 k() {
        j0 j0Var = this.f5243r;
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final Object l() {
        Object obj;
        q qVar = this.H;
        if (qVar == null || (obj = qVar.f5214l) == S) {
            return null;
        }
        return obj;
    }

    public final Resources m() {
        return F().getResources();
    }

    public final Object n() {
        Object obj;
        q qVar = this.H;
        if (qVar == null || (obj = qVar.f5213k) == S) {
            return null;
        }
        return obj;
    }

    public final Object o() {
        Object obj;
        q qVar = this.H;
        if (qVar == null || (obj = qVar.f5215m) == S) {
            return null;
        }
        return obj;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.C = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        E().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.C = true;
    }

    public final boolean p() {
        r rVar = this.f5246u;
        return rVar != null && (rVar.f5237l || rVar.p());
    }

    public final void q(int i4, int i5, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i4 + " resultCode: " + i5 + " data: " + intent);
        }
    }

    public void r(Context context) {
        this.C = true;
        u uVar = this.f5244s;
        if ((uVar == null ? null : uVar.f5262f) != null) {
            this.C = true;
        }
    }

    public void s(Bundle bundle) {
        Parcelable parcelable;
        this.C = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.f5245t.O(parcelable);
            j0 j0Var = this.f5245t;
            j0Var.A = false;
            j0Var.B = false;
            j0Var.H.f5173h = false;
            j0Var.s(1);
        }
        j0 j0Var2 = this.f5245t;
        if (j0Var2.f5136o >= 1) {
            return;
        }
        j0Var2.A = false;
        j0Var2.B = false;
        j0Var2.H.f5173h = false;
        j0Var2.s(1);
    }

    public View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f5230e);
        if (this.f5247v != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f5247v));
        }
        if (this.f5249x != null) {
            sb.append(" tag=");
            sb.append(this.f5249x);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u() {
        this.C = true;
    }

    public void v() {
        this.C = true;
    }

    public LayoutInflater w(Bundle bundle) {
        u uVar = this.f5244s;
        if (uVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        v vVar = uVar.f5266j;
        LayoutInflater layoutInflaterCloneInContext = vVar.getLayoutInflater().cloneInContext(vVar);
        layoutInflaterCloneInContext.setFactory2(this.f5245t.f5127f);
        return layoutInflaterCloneInContext;
    }

    public abstract void x(Bundle bundle);

    public void y() {
        this.C = true;
    }

    public void z() {
        this.C = true;
    }
}
