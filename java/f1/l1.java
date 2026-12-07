package f1;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final List f1710t = Collections.emptyList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f1712b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1720j;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f1728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l0 f1729s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1713c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1714d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1715e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1716f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1717g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l1 f1718h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l1 f1719i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f1721k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f1722l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1723m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b1 f1724n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1725o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1726p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1727q = -1;

    public l1(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f1711a = view;
    }

    public final void a(Object obj) {
        if (obj == null) {
            b(1024);
            return;
        }
        if ((1024 & this.f1720j) == 0) {
            if (this.f1721k == null) {
                ArrayList arrayList = new ArrayList();
                this.f1721k = arrayList;
                this.f1722l = Collections.unmodifiableList(arrayList);
            }
            this.f1721k.add(obj);
        }
    }

    public final void b(int i4) {
        this.f1720j = i4 | this.f1720j;
    }

    public final int c() {
        RecyclerView recyclerView;
        l0 adapter;
        int iJ;
        if (this.f1729s == null || (recyclerView = this.f1728r) == null || (adapter = recyclerView.getAdapter()) == null || (iJ = this.f1728r.J(this)) == -1 || this.f1729s != adapter) {
            return -1;
        }
        return iJ;
    }

    public final int d() {
        int i4 = this.f1717g;
        return i4 == -1 ? this.f1713c : i4;
    }

    public final List e() {
        ArrayList arrayList;
        return ((this.f1720j & 1024) != 0 || (arrayList = this.f1721k) == null || arrayList.size() == 0) ? f1710t : this.f1722l;
    }

    public final boolean f(int i4) {
        return (i4 & this.f1720j) != 0;
    }

    public final boolean g() {
        View view = this.f1711a;
        return (view.getParent() == null || view.getParent() == this.f1728r) ? false : true;
    }

    public final boolean h() {
        return (this.f1720j & 1) != 0;
    }

    public final boolean i() {
        return (this.f1720j & 4) != 0;
    }

    public final boolean j() {
        if ((this.f1720j & 16) == 0) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            if (!k0.f0.i(this.f1711a)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        return (this.f1720j & 8) != 0;
    }

    public final boolean l() {
        return this.f1724n != null;
    }

    public final boolean m() {
        return (this.f1720j & 256) != 0;
    }

    public final boolean n() {
        return (this.f1720j & 2) != 0;
    }

    public final void o(int i4, boolean z3) {
        if (this.f1714d == -1) {
            this.f1714d = this.f1713c;
        }
        if (this.f1717g == -1) {
            this.f1717g = this.f1713c;
        }
        if (z3) {
            this.f1717g += i4;
        }
        this.f1713c += i4;
        View view = this.f1711a;
        if (view.getLayoutParams() != null) {
            ((v0) view.getLayoutParams()).f1868c = true;
        }
    }

    public final void p() {
        if (RecyclerView.B0 && m()) {
            throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
        }
        this.f1720j = 0;
        this.f1713c = -1;
        this.f1714d = -1;
        this.f1715e = -1L;
        this.f1717g = -1;
        this.f1723m = 0;
        this.f1718h = null;
        this.f1719i = null;
        ArrayList arrayList = this.f1721k;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f1720j &= -1025;
        this.f1726p = 0;
        this.f1727q = -1;
        RecyclerView.l(this);
    }

    public final void q(boolean z3) {
        int i4 = this.f1723m;
        int i5 = z3 ? i4 - 1 : i4 + 1;
        this.f1723m = i5;
        if (i5 < 0) {
            this.f1723m = 0;
            if (RecyclerView.B0) {
                throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            }
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
        } else if (!z3 && i5 == 1) {
            this.f1720j |= 16;
        } else if (z3 && i5 == 0) {
            this.f1720j &= -17;
        }
        if (RecyclerView.C0) {
            Log.d("RecyclerView", "setIsRecyclable val:" + z3 + ":" + this);
        }
    }

    public final boolean r() {
        return (this.f1720j & 128) != 0;
    }

    public final boolean s() {
        return (this.f1720j & 32) != 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f1713c + " id=" + this.f1715e + ", oldPos=" + this.f1714d + ", pLpos:" + this.f1717g);
        if (l()) {
            sb.append(" scrap ");
            sb.append(this.f1725o ? "[changeScrap]" : "[attachedScrap]");
        }
        if (i()) {
            sb.append(" invalid");
        }
        if (!h()) {
            sb.append(" unbound");
        }
        if ((this.f1720j & 2) != 0) {
            sb.append(" update");
        }
        if (k()) {
            sb.append(" removed");
        }
        if (r()) {
            sb.append(" ignored");
        }
        if (m()) {
            sb.append(" tmpDetached");
        }
        if (!j()) {
            sb.append(" not recyclable(" + this.f1723m + ")");
        }
        if ((this.f1720j & 512) != 0 || i()) {
            sb.append(" undefined adapter position");
        }
        if (this.f1711a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }
}
