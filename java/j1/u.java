package j1;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f2578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f2579c;

    static {
        a aVar = new a();
        aVar.A = false;
        aVar.H(new i(2));
        aVar.H(new g());
        aVar.H(new i(1));
        f2577a = aVar;
        f2578b = new ThreadLocal();
        f2579c = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, r rVar) {
        ArrayList arrayList = f2579c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = w0.f3122a;
        if (k0.i0.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (rVar == null) {
                rVar = f2577a;
            }
            r rVarClone = rVar.clone();
            ArrayList arrayList2 = (ArrayList) b().getOrDefault(viewGroup, null);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).u(viewGroup);
                }
            }
            if (rVarClone != null) {
                rVarClone.h(viewGroup, true);
            }
            androidx.lifecycle.x.q(viewGroup.getTag(R.id.transition_current_scene));
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (rVarClone != null) {
                t tVar = new t();
                tVar.f2575a = rVarClone;
                tVar.f2576b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(tVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(tVar);
            }
        }
    }

    public static p.b b() {
        p.b bVar;
        ThreadLocal threadLocal = f2578b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (bVar = (p.b) weakReference.get()) != null) {
            return bVar;
        }
        p.b bVar2 = new p.b();
        threadLocal.set(new WeakReference(bVar2));
        return bVar2;
    }
}
