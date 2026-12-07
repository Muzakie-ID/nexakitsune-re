package z0;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends a.o implements a0.e, a0.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d.a f5269q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5271s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5272t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.lifecycle.w f5270r = new androidx.lifecycle.w(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5273u = true;

    public v() {
        f.m mVar = (f.m) this;
        this.f5269q = new d.a(new u(mVar));
        this.f41e.f2010b.b("android:support:fragments", new s(mVar));
        j(new t(mVar));
    }

    public static boolean m(j0 j0Var) {
        boolean zM = false;
        for (r rVar : j0Var.f5124c.f()) {
            if (rVar != null) {
                u uVar = rVar.f5244s;
                if ((uVar == null ? null : uVar.f5266j) != null) {
                    zM |= m(rVar.g());
                }
                a1 a1Var = rVar.N;
                androidx.lifecycle.m mVar = androidx.lifecycle.m.f518f;
                if (a1Var != null) {
                    a1Var.c();
                    if (a1Var.f5054b.f546d.compareTo(mVar) >= 0) {
                        rVar.N.f5054b.g();
                        zM = true;
                    }
                }
                if (rVar.M.f546d.compareTo(mVar) >= 0) {
                    rVar.M.g();
                    zM = true;
                }
            }
        }
        return zM;
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f5271s);
        printWriter.print(" mResumed=");
        printWriter.print(this.f5272t);
        printWriter.print(" mStopped=");
        printWriter.print(this.f5273u);
        if (getApplication() != null) {
            f.c cVar = new f.c(f(), c1.a.f755d, 0);
            String canonicalName = c1.a.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            p.l lVar = ((c1.a) cVar.h(c1.a.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).f756c;
            if (lVar.f4010e > 0) {
                printWriter.print(str2);
                printWriter.println("Loaders:");
                if (lVar.f4010e > 0) {
                    androidx.lifecycle.x.q(lVar.f4009d[0]);
                    printWriter.print(str2);
                    printWriter.print("  #");
                    printWriter.print(lVar.f4008c[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        ((u) this.f5269q.f1209a).f5265i.u(str, fileDescriptor, printWriter, strArr);
    }

    @Override // a.o, android.app.Activity
    public void onActivityResult(int i4, int i5, Intent intent) {
        this.f5269q.d();
        super.onActivityResult(i4, i5, intent);
    }

    @Override // a.o, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        d.a aVar = this.f5269q;
        aVar.d();
        super.onConfigurationChanged(configuration);
        ((u) aVar.f1209a).f5265i.h(configuration);
    }

    @Override // a.o, a0.l, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5270r.e(androidx.lifecycle.l.ON_CREATE);
        j0 j0Var = ((u) this.f5269q.f1209a).f5265i;
        j0Var.A = false;
        j0Var.B = false;
        j0Var.H.f5173h = false;
        j0Var.s(1);
    }

    @Override // a.o, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i4, Menu menu) {
        if (i4 != 0) {
            super.onCreatePanelMenu(i4, menu);
            return true;
        }
        super.onCreatePanelMenu(i4, menu);
        getMenuInflater();
        return ((u) this.f5269q.f1209a).f5265i.j() | true;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((u) this.f5269q.f1209a).f5265i.f5127f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((u) this.f5269q.f1209a).f5265i.k();
        this.f5270r.e(androidx.lifecycle.l.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        ((u) this.f5269q.f1209a).f5265i.l();
    }

    @Override // a.o, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        d.a aVar = this.f5269q;
        if (i4 == 0) {
            return ((u) aVar.f1209a).f5265i.n();
        }
        if (i4 != 6) {
            return false;
        }
        return ((u) aVar.f1209a).f5265i.i();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        ((u) this.f5269q.f1209a).f5265i.m(z3);
    }

    @Override // a.o, android.app.Activity
    public final void onNewIntent(Intent intent) {
        this.f5269q.d();
        super.onNewIntent(intent);
    }

    @Override // a.o, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i4, Menu menu) {
        if (i4 == 0) {
            ((u) this.f5269q.f1209a).f5265i.o();
        }
        super.onPanelClosed(i4, menu);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f5272t = false;
        ((u) this.f5269q.f1209a).f5265i.s(5);
        this.f5270r.e(androidx.lifecycle.l.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        ((u) this.f5269q.f1209a).f5265i.q(z3);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f5270r.e(androidx.lifecycle.l.ON_RESUME);
        j0 j0Var = ((u) this.f5269q.f1209a).f5265i;
        j0Var.A = false;
        j0Var.B = false;
        j0Var.H.f5173h = false;
        j0Var.s(7);
    }

    @Override // a.o, android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i4, View view, Menu menu) {
        if (i4 == 0) {
            super.onPreparePanel(0, view, menu);
            return ((u) this.f5269q.f1209a).f5265i.r() | true;
        }
        super.onPreparePanel(i4, view, menu);
        return true;
    }

    @Override // a.o, android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        this.f5269q.d();
        super.onRequestPermissionsResult(i4, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        d.a aVar = this.f5269q;
        aVar.d();
        super.onResume();
        this.f5272t = true;
        ((u) aVar.f1209a).f5265i.x(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        d.a aVar = this.f5269q;
        aVar.d();
        super.onStart();
        this.f5273u = false;
        boolean z3 = this.f5271s;
        Object obj = aVar.f1209a;
        if (!z3) {
            this.f5271s = true;
            j0 j0Var = ((u) obj).f5265i;
            j0Var.A = false;
            j0Var.B = false;
            j0Var.H.f5173h = false;
            j0Var.s(4);
        }
        ((u) obj).f5265i.x(true);
        this.f5270r.e(androidx.lifecycle.l.ON_START);
        j0 j0Var2 = ((u) obj).f5265i;
        j0Var2.A = false;
        j0Var2.B = false;
        j0Var2.H.f5173h = false;
        j0Var2.s(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f5269q.d();
    }

    @Override // android.app.Activity
    public void onStop() {
        d.a aVar;
        super.onStop();
        this.f5273u = true;
        do {
            aVar = this.f5269q;
        } while (m(((u) aVar.f1209a).f5265i));
        j0 j0Var = ((u) aVar.f1209a).f5265i;
        j0Var.B = true;
        j0Var.H.f5173h = true;
        j0Var.s(4);
        this.f5270r.e(androidx.lifecycle.l.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((u) this.f5269q.f1209a).f5265i.f5127f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
