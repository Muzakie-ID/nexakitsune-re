package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class w extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m.a f545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m3.a f552j;

    public w(u uVar) {
        g2.j.q(uVar, "provider");
        this.f524a = new AtomicReference();
        this.f544b = true;
        this.f545c = new m.a();
        m mVar = m.f516d;
        this.f546d = mVar;
        this.f551i = new ArrayList();
        this.f547e = new WeakReference(uVar);
        this.f552j = new m3.a(mVar);
    }

    @Override // androidx.lifecycle.n
    public final void a(t tVar) {
        s fVar;
        u uVar;
        g2.j.q(tVar, "observer");
        d("addObserver");
        m mVar = this.f546d;
        m mVar2 = m.f515c;
        if (mVar != mVar2) {
            mVar2 = m.f516d;
        }
        v vVar = new v();
        HashMap map = y.f553a;
        boolean z3 = tVar instanceof s;
        boolean z4 = tVar instanceof v0.m;
        if (z3 && z4) {
            fVar = new f((v0.m) tVar, (s) tVar);
        } else if (z4) {
            fVar = new f((v0.m) tVar, null);
        } else if (z3) {
            fVar = (s) tVar;
        } else {
            Class<?> cls = tVar.getClass();
            if (y.b(cls) == 2) {
                Object obj = y.f554b.get(cls);
                g2.j.n(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    y.a((Constructor) list.get(0), tVar);
                    throw null;
                }
                int size = list.size();
                h[] hVarArr = new h[size];
                if (size > 0) {
                    y.a((Constructor) list.get(0), tVar);
                    throw null;
                }
                fVar = new d(hVarArr);
            } else {
                fVar = new f(tVar);
            }
        }
        vVar.f543b = fVar;
        vVar.f542a = mVar2;
        if (((v) this.f545c.c(tVar, vVar)) == null && (uVar = (u) this.f547e.get()) != null) {
            boolean z5 = this.f548f != 0 || this.f549g;
            m mVarC = c(tVar);
            this.f548f++;
            while (vVar.f542a.compareTo(mVarC) < 0 && this.f545c.f3491g.containsKey(tVar)) {
                this.f551i.add(vVar.f542a);
                j jVar = l.Companion;
                m mVar3 = vVar.f542a;
                jVar.getClass();
                l lVarA = j.a(mVar3);
                if (lVarA == null) {
                    throw new IllegalStateException("no event up from " + vVar.f542a);
                }
                vVar.a(uVar, lVarA);
                ArrayList arrayList = this.f551i;
                arrayList.remove(arrayList.size() - 1);
                mVarC = c(tVar);
            }
            if (!z5) {
                h();
            }
            this.f548f--;
        }
    }

    @Override // androidx.lifecycle.n
    public final void b(t tVar) {
        g2.j.q(tVar, "observer");
        d("removeObserver");
        this.f545c.b(tVar);
    }

    public final m c(t tVar) {
        v vVar;
        HashMap map = this.f545c.f3491g;
        m.c cVar = map.containsKey(tVar) ? ((m.c) map.get(tVar)).f3496f : null;
        m mVar = (cVar == null || (vVar = (v) cVar.f3494d) == null) ? null : vVar.f542a;
        ArrayList arrayList = this.f551i;
        m mVar2 = arrayList.isEmpty() ^ true ? (m) arrayList.get(arrayList.size() - 1) : null;
        m mVar3 = this.f546d;
        g2.j.q(mVar3, "state1");
        if (mVar == null || mVar.compareTo(mVar3) >= 0) {
            mVar = mVar3;
        }
        return (mVar2 == null || mVar2.compareTo(mVar) >= 0) ? mVar : mVar2;
    }

    public final void d(String str) {
        if (!this.f544b || l.b.P0().f3447f.P0()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    public final void e(l lVar) {
        g2.j.q(lVar, "event");
        d("handleLifecycleEvent");
        f(lVar.a());
    }

    public final void f(m mVar) {
        m mVar2 = this.f546d;
        if (mVar2 == mVar) {
            return;
        }
        m mVar3 = m.f516d;
        m mVar4 = m.f515c;
        if (mVar2 == mVar3 && mVar == mVar4) {
            throw new IllegalStateException(("no event down from " + this.f546d + " in component " + this.f547e.get()).toString());
        }
        this.f546d = mVar;
        if (this.f549g || this.f548f != 0) {
            this.f550h = true;
            return;
        }
        this.f549g = true;
        h();
        this.f549g = false;
        if (this.f546d == mVar4) {
            this.f545c = new m.a();
        }
    }

    public final void g() {
        m mVar = m.f517e;
        d("setCurrentState");
        f(mVar);
    }

    public final void h() {
        int i4;
        g2.j[] jVarArr;
        l lVar;
        u uVar = (u) this.f547e.get();
        if (uVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            m.a aVar = this.f545c;
            if (aVar.f3505f == 0) {
                break;
            }
            m.c cVar = aVar.f3502c;
            g2.j.n(cVar);
            m mVar = ((v) cVar.f3494d).f542a;
            m.c cVar2 = this.f545c.f3503d;
            g2.j.n(cVar2);
            m mVar2 = ((v) cVar2.f3494d).f542a;
            if (mVar == mVar2 && this.f546d == mVar2) {
                break;
            }
            this.f550h = false;
            m mVar3 = this.f546d;
            m.c cVar3 = this.f545c.f3502c;
            g2.j.n(cVar3);
            if (mVar3.compareTo(((v) cVar3.f3494d).f542a) < 0) {
                m.a aVar2 = this.f545c;
                m.b bVar = new m.b(aVar2.f3503d, aVar2.f3502c, 1);
                aVar2.f3504e.put(bVar, Boolean.FALSE);
                while (bVar.hasNext() && !this.f550h) {
                    Map.Entry entry = (Map.Entry) bVar.next();
                    g2.j.p(entry, "next()");
                    t tVar = (t) entry.getKey();
                    v vVar = (v) entry.getValue();
                    while (vVar.f542a.compareTo(this.f546d) > 0 && !this.f550h && this.f545c.f3491g.containsKey(tVar)) {
                        j jVar = l.Companion;
                        m mVar4 = vVar.f542a;
                        jVar.getClass();
                        g2.j.q(mVar4, "state");
                        int iOrdinal = mVar4.ordinal();
                        if (iOrdinal == 2) {
                            lVar = l.ON_DESTROY;
                        } else if (iOrdinal != 3) {
                            lVar = iOrdinal != 4 ? null : l.ON_PAUSE;
                        } else {
                            lVar = l.ON_STOP;
                        }
                        if (lVar == null) {
                            throw new IllegalStateException("no event down from " + vVar.f542a);
                        }
                        this.f551i.add(lVar.a());
                        vVar.a(uVar, lVar);
                        ArrayList arrayList = this.f551i;
                        arrayList.remove(arrayList.size() - 1);
                    }
                }
            }
            m.c cVar4 = this.f545c.f3503d;
            if (!this.f550h && cVar4 != null && this.f546d.compareTo(((v) cVar4.f3494d).f542a) > 0) {
                m.a aVar3 = this.f545c;
                aVar3.getClass();
                m.d dVar = new m.d(aVar3);
                aVar3.f3504e.put(dVar, Boolean.FALSE);
                while (dVar.hasNext() && !this.f550h) {
                    Map.Entry entry2 = (Map.Entry) dVar.next();
                    t tVar2 = (t) entry2.getKey();
                    v vVar2 = (v) entry2.getValue();
                    while (vVar2.f542a.compareTo(this.f546d) < 0 && !this.f550h && this.f545c.f3491g.containsKey(tVar2)) {
                        this.f551i.add(vVar2.f542a);
                        j jVar2 = l.Companion;
                        m mVar5 = vVar2.f542a;
                        jVar2.getClass();
                        l lVarA = j.a(mVar5);
                        if (lVarA == null) {
                            throw new IllegalStateException("no event up from " + vVar2.f542a);
                        }
                        vVar2.a(uVar, lVarA);
                        ArrayList arrayList2 = this.f551i;
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                }
            }
        }
        this.f550h = false;
        m3.a aVar4 = this.f552j;
        Object obj = this.f546d;
        aVar4.getClass();
        if (obj == null) {
            obj = n3.a.f3561a;
        }
        synchronized (aVar4) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m3.a.f3534c;
            if (g2.j.d(atomicReferenceFieldUpdater.get(aVar4), obj)) {
                return;
            }
            atomicReferenceFieldUpdater.set(aVar4, obj);
            int i5 = aVar4.f3535b;
            if ((i5 & 1) != 0) {
                aVar4.f3535b = i5 + 2;
                return;
            }
            int i6 = i5 + 1;
            aVar4.f3535b = i6;
            g2.j[] jVarArr2 = (g2.j[]) aVar4.f2271a;
            while (true) {
                if (jVarArr2 != null) {
                    for (g2.j jVar3 : jVarArr2) {
                    }
                }
                synchronized (aVar4) {
                    i4 = aVar4.f3535b;
                    if (i4 == i6) {
                        aVar4.f3535b = i6 + 1;
                        return;
                    }
                    jVarArr = (g2.j[]) aVar4.f2271a;
                }
                jVarArr2 = jVarArr;
                i6 = i4;
            }
        }
    }
}
