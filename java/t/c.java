package t;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import top.niunaijun.blackbox.entity.location.BCell;
import u.o;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f4437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f4439f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r.i f4442i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f4434a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4440g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4441h = Integer.MIN_VALUE;

    public c(d dVar, int i4) {
        this.f4437d = dVar;
        this.f4438e = i4;
    }

    public final void a(c cVar, int i4) {
        b(cVar, i4, Integer.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i4, int i5, boolean z3) {
        if (cVar == null) {
            j();
            return true;
        }
        if (!z3 && !i(cVar)) {
            return false;
        }
        this.f4439f = cVar;
        if (cVar.f4434a == null) {
            cVar.f4434a = new HashSet();
        }
        HashSet hashSet = this.f4439f.f4434a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f4440g = i4;
        this.f4441h = i5;
        return true;
    }

    public final void c(int i4, o oVar, ArrayList arrayList) {
        HashSet hashSet = this.f4434a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                d3.g.i(((c) it.next()).f4437d, i4, arrayList, oVar);
            }
        }
    }

    public final int d() {
        if (this.f4436c) {
            return this.f4435b;
        }
        return 0;
    }

    public final int e() {
        c cVar;
        if (this.f4437d.f4456g0 == 8) {
            return 0;
        }
        int i4 = this.f4441h;
        return (i4 == Integer.MIN_VALUE || (cVar = this.f4439f) == null || cVar.f4437d.f4456g0 != 8) ? this.f4440g : i4;
    }

    public final c f() {
        int i4 = this.f4438e;
        int iA = r.h.a(i4);
        d dVar = this.f4437d;
        switch (iA) {
            case 0:
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
            case 8:
                return null;
            case 1:
                return dVar.K;
            case 2:
                return dVar.L;
            case 3:
                return dVar.I;
            case 4:
                return dVar.J;
            default:
                throw new AssertionError(x.r(i4));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f4434a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f4439f != null;
    }

    public final boolean i(c cVar) {
        if (cVar == null) {
            return false;
        }
        int i4 = this.f4438e;
        d dVar = cVar.f4437d;
        int i5 = cVar.f4438e;
        if (i5 == i4) {
            return i4 != 6 || (dVar.E && this.f4437d.E);
        }
        switch (r.h.a(i4)) {
            case 0:
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z3 = i5 == 2 || i5 == 4;
                if (dVar instanceof h) {
                    return z3 || i5 == 8;
                }
                return z3;
            case 2:
            case 4:
                boolean z4 = i5 == 3 || i5 == 5;
                if (dVar instanceof h) {
                    return z4 || i5 == 9;
                }
                return z4;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                return (i5 == 2 || i5 == 4) ? false : true;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                return (i5 == 6 || i5 == 8 || i5 == 9) ? false : true;
            default:
                throw new AssertionError(x.r(i4));
        }
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f4439f;
        if (cVar != null && (hashSet = cVar.f4434a) != null) {
            hashSet.remove(this);
            if (this.f4439f.f4434a.size() == 0) {
                this.f4439f.f4434a = null;
            }
        }
        this.f4434a = null;
        this.f4439f = null;
        this.f4440g = 0;
        this.f4441h = Integer.MIN_VALUE;
        this.f4436c = false;
        this.f4435b = 0;
    }

    public final void k() {
        r.i iVar = this.f4442i;
        if (iVar == null) {
            this.f4442i = new r.i(1);
        } else {
            iVar.c();
        }
    }

    public final void l(int i4) {
        this.f4435b = i4;
        this.f4436c = true;
    }

    public final String toString() {
        return this.f4437d.f4458h0 + ":" + x.r(this.f4438e);
    }
}
