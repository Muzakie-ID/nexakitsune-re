package a;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.o0;
import androidx.lifecycle.r0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends a0.l implements u0, androidx.lifecycle.i, g1.g, e0, c.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f38b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.c f39c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.w f40d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g1.f f41e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t0 f42f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0 f43g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f44h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f45i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicInteger f46j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f47k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f48l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f49m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f50n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f51o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f52p;

    /* JADX WARN: Type inference failed for: r7v0, types: [a.e] */
    public o() {
        this.f94a = new androidx.lifecycle.w(this);
        this.f38b = new b.a();
        int i4 = 0;
        this.f39c = new f.c(new d(i4, this));
        androidx.lifecycle.w wVar = new androidx.lifecycle.w(this);
        this.f40d = wVar;
        g1.f fVar = new g1.f(this);
        this.f41e = fVar;
        g1.d dVar = null;
        this.f43g = null;
        final z0.v vVar = (z0.v) this;
        n nVar = new n(vVar);
        this.f44h = nVar;
        this.f45i = new r(nVar, new c3.a() { // from class: a.e
            @Override // c3.a
            public final Object a() {
                vVar.reportFullyDrawn();
                return null;
            }
        });
        this.f46j = new AtomicInteger();
        this.f47k = new i(vVar);
        this.f48l = new CopyOnWriteArrayList();
        this.f49m = new CopyOnWriteArrayList();
        this.f50n = new CopyOnWriteArrayList();
        this.f51o = new CopyOnWriteArrayList();
        this.f52p = new CopyOnWriteArrayList();
        wVar.a(new j(this, i4));
        wVar.a(new j(this, 1));
        wVar.a(new j(this, 2));
        fVar.a();
        androidx.lifecycle.m mVar = wVar.f546d;
        if (mVar != androidx.lifecycle.m.f516d && mVar != androidx.lifecycle.m.f517e) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        g1.e eVar = fVar.f2010b;
        eVar.getClass();
        Iterator it = eVar.f2005a.iterator();
        while (true) {
            m.e eVar2 = (m.e) it;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar2.next();
            g2.j.p(entry, "components");
            String str = (String) entry.getKey();
            g1.d dVar2 = (g1.d) entry.getValue();
            if (g2.j.d(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                dVar = dVar2;
                break;
            }
        }
        if (dVar == null) {
            o0 o0Var = new o0(this.f41e.f2010b, vVar);
            this.f41e.f2010b.b("androidx.lifecycle.internal.SavedStateHandlesProvider", o0Var);
            this.f40d.a(new androidx.lifecycle.d(o0Var));
        }
        if (Build.VERSION.SDK_INT <= 23) {
            androidx.lifecycle.w wVar2 = this.f40d;
            s sVar = new s();
            sVar.f63c = this;
            wVar2.a(sVar);
        }
        this.f41e.f2010b.b("android:support:activity-result", new g1.d() { // from class: a.f
            @Override // g1.d
            public final Bundle a() {
                o oVar = vVar;
                oVar.getClass();
                Bundle bundle = new Bundle();
                i iVar = oVar.f47k;
                iVar.getClass();
                HashMap map = iVar.f691b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(iVar.f693d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) iVar.f696g.clone());
                return bundle;
            }
        });
        j(new b.b() { // from class: a.g
            @Override // b.b
            public final void a() {
                o oVar = vVar;
                Bundle bundleA = oVar.f41e.f2010b.a("android:support:activity-result");
                if (bundleA != null) {
                    i iVar = oVar.f47k;
                    iVar.getClass();
                    ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    iVar.f693d = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    Bundle bundle2 = iVar.f696g;
                    bundle2.putAll(bundle);
                    for (int i5 = 0; i5 < stringArrayList.size(); i5++) {
                        String str2 = stringArrayList.get(i5);
                        HashMap map = iVar.f691b;
                        boolean zContainsKey = map.containsKey(str2);
                        HashMap map2 = iVar.f690a;
                        if (zContainsKey) {
                            Integer num = (Integer) map.remove(str2);
                            if (!bundle2.containsKey(str2)) {
                                map2.remove(num);
                            }
                        }
                        int iIntValue = integerArrayList.get(i5).intValue();
                        String str3 = stringArrayList.get(i5);
                        map2.put(Integer.valueOf(iIntValue), str3);
                        map.put(str3, Integer.valueOf(iIntValue));
                    }
                }
            }
        });
    }

    @Override // g1.g
    public final g1.e a() {
        return this.f41e.f2010b;
    }

    @Override // androidx.lifecycle.i
    public final b1.b d() {
        b1.c cVar = new b1.c(b1.a.f633b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f634a;
        if (application != null) {
            linkedHashMap.put(r0.f539a, getApplication());
        }
        linkedHashMap.put(m0.f521a, this);
        linkedHashMap.put(m0.f522b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(m0.f523c, getIntent().getExtras());
        }
        return cVar;
    }

    @Override // androidx.lifecycle.u0
    public final t0 f() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f42f == null) {
            m mVar = (m) getLastNonConfigurationInstance();
            if (mVar != null) {
                this.f42f = mVar.f33a;
            }
            if (this.f42f == null) {
                this.f42f = new t0();
            }
        }
        return this.f42f;
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.w h() {
        return this.f40d;
    }

    public final void j(b.b bVar) {
        b.a aVar = this.f38b;
        aVar.getClass();
        if (aVar.f631b != null) {
            bVar.a();
        }
        aVar.f630a.add(bVar);
    }

    public final d0 k() {
        if (this.f43g == null) {
            this.f43g = new d0(new k(0, this));
            this.f40d.a(new j(this, 3));
        }
        return this.f43g;
    }

    public final c.f l(c.c cVar, e2.a aVar) {
        return this.f47k.c("activity_rq#" + this.f46j.getAndIncrement(), this, aVar, cVar);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i4, int i5, Intent intent) {
        if (this.f47k.a(i4, i5, intent)) {
            return;
        }
        super.onActivityResult(i4, i5, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        k().b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f48l.iterator();
        while (it.hasNext()) {
            ((h0.f) ((j0.a) it.next())).b(configuration);
        }
    }

    @Override // a0.l, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f41e.b(bundle);
        b.a aVar = this.f38b;
        aVar.getClass();
        aVar.f631b = this;
        Iterator it = aVar.f630a.iterator();
        while (it.hasNext()) {
            ((b.b) it.next()).a();
        }
        super.onCreate(bundle);
        int i4 = l0.f513b;
        g2.e.g(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i4, Menu menu) {
        if (i4 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i4, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f39c.f1371c).iterator();
        if (!it.hasNext()) {
            return true;
        }
        androidx.lifecycle.x.q(it.next());
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        if (i4 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f39c.f1371c).iterator();
        if (!it.hasNext()) {
            return false;
        }
        androidx.lifecycle.x.q(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration configuration) {
        super.onMultiWindowModeChanged(z3, configuration);
        Iterator it = this.f51o.iterator();
        while (it.hasNext()) {
            ((h0.f) ((j0.a) it.next())).b(new a0.m(z3, configuration));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f50n.iterator();
        while (it.hasNext()) {
            ((h0.f) ((j0.a) it.next())).b(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i4, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f39c.f1371c).iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            throw null;
        }
        super.onPanelClosed(i4, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration configuration) {
        super.onPictureInPictureModeChanged(z3, configuration);
        Iterator it = this.f52p.iterator();
        while (it.hasNext()) {
            ((h0.f) ((j0.a) it.next())).b(new a0.m(z3, configuration));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i4, View view, Menu menu) {
        if (i4 != 0) {
            return true;
        }
        super.onPreparePanel(i4, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f39c.f1371c).iterator();
        if (!it.hasNext()) {
            return true;
        }
        androidx.lifecycle.x.q(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        if (this.f47k.a(i4, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i4, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        m mVar;
        t0 t0Var = this.f42f;
        if (t0Var == null && (mVar = (m) getLastNonConfigurationInstance()) != null) {
            t0Var = mVar.f33a;
        }
        if (t0Var == null) {
            return null;
        }
        m mVar2 = new m();
        mVar2.f33a = t0Var;
        return mVar2;
    }

    @Override // a0.l, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.w wVar = this.f40d;
        if (wVar instanceof androidx.lifecycle.w) {
            wVar.g();
        }
        super.onSaveInstanceState(bundle);
        this.f41e.c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        Iterator it = this.f49m.iterator();
        while (it.hasNext()) {
            ((h0.f) ((j0.a) it.next())).b(Integer.valueOf(i4));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (e2.a.F()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.f45i.a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        View decorView = getWindow().getDecorView();
        g2.j.q(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        g2.j.q(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        g2.j.q(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        g2.j.q(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        g2.j.q(decorView5, "<this>");
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        n nVar = this.f44h;
        if (!nVar.f36e) {
            nVar.f36e = true;
            decorView6.getViewTreeObserver().addOnDrawListener(nVar);
        }
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4) {
        super.startActivityForResult(intent, i4);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4, Bundle bundle) {
        super.startActivityForResult(intent, i4, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7, bundle);
    }
}
