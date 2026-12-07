package z0;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f5041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f5043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f5044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f5045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final j0 f5047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5049r;

    public a(j0 j0Var) {
        j0Var.B();
        u uVar = j0Var.f5137p;
        if (uVar != null) {
            uVar.f5263g.getClassLoader();
        }
        this.f5032a = new ArrayList();
        this.f5046o = false;
        this.f5049r = -1;
        this.f5047p = j0Var;
    }

    @Override // z0.h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f5038g) {
            return true;
        }
        j0 j0Var = this.f5047p;
        if (j0Var.f5125d == null) {
            j0Var.f5125d = new ArrayList();
        }
        j0Var.f5125d.add(this);
        return true;
    }

    public final void b(q0 q0Var) {
        this.f5032a.add(q0Var);
        q0Var.f5220c = this.f5033b;
        q0Var.f5221d = this.f5034c;
        q0Var.f5222e = this.f5035d;
        q0Var.f5223f = this.f5036e;
    }

    public final void c(int i4) {
        if (this.f5038g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i4);
            }
            int size = this.f5032a.size();
            for (int i5 = 0; i5 < size; i5++) {
                q0 q0Var = (q0) this.f5032a.get(i5);
                r rVar = q0Var.f5219b;
                if (rVar != null) {
                    rVar.f5242q += i4;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + q0Var.f5219b + " to " + q0Var.f5219b.f5242q);
                    }
                }
            }
        }
    }

    public final int d(boolean z3) {
        if (this.f5048q) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new b1());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f5048q = true;
        boolean z4 = this.f5038g;
        j0 j0Var = this.f5047p;
        if (z4) {
            this.f5049r = j0Var.f5130i.getAndIncrement();
        } else {
            this.f5049r = -1;
        }
        j0Var.v(this, z3);
        return this.f5049r;
    }

    public final void e(int i4, r rVar, String str, int i5) {
        Class<?> cls = rVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = rVar.f5249x;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + rVar + ": was " + rVar.f5249x + " now " + str);
            }
            rVar.f5249x = str;
        }
        if (i4 != 0) {
            if (i4 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + rVar + " with tag " + str + " to container view with no id");
            }
            int i6 = rVar.f5247v;
            if (i6 != 0 && i6 != i4) {
                throw new IllegalStateException("Can't change container ID of fragment " + rVar + ": was " + rVar.f5247v + " now " + i4);
            }
            rVar.f5247v = i4;
            rVar.f5248w = i4;
        }
        b(new q0(i5, rVar));
        rVar.f5243r = this.f5047p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z3) {
        String str2;
        if (z3) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f5039h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f5049r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f5048q);
            if (this.f5037f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f5037f));
            }
            if (this.f5033b != 0 || this.f5034c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5033b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5034c));
            }
            if (this.f5035d != 0 || this.f5036e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5035d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5036e));
            }
            if (this.f5040i != 0 || this.f5041j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5040i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f5041j);
            }
            if (this.f5042k != 0 || this.f5043l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5042k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f5043l);
            }
        }
        if (this.f5032a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f5032a.size();
        for (int i4 = 0; i4 < size; i4++) {
            q0 q0Var = (q0) this.f5032a.get(i4);
            switch (q0Var.f5218a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    str2 = "SHOW";
                    break;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    str2 = "DETACH";
                    break;
                case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case JarConfig.MAX_CACHE_SIZE /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + q0Var.f5218a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i4);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(q0Var.f5219b);
            if (z3) {
                if (q0Var.f5220c != 0 || q0Var.f5221d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(q0Var.f5220c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(q0Var.f5221d));
                }
                if (q0Var.f5222e != 0 || q0Var.f5223f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(q0Var.f5222e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(q0Var.f5223f));
                }
            }
        }
    }

    public final void g() {
        int size = this.f5032a.size();
        for (int i4 = 0; i4 < size; i4++) {
            q0 q0Var = (q0) this.f5032a.get(i4);
            r rVar = q0Var.f5219b;
            if (rVar != null) {
                if (rVar.H != null) {
                    rVar.e().f5205c = false;
                }
                int i5 = this.f5037f;
                if (rVar.H != null || i5 != 0) {
                    rVar.e();
                    rVar.H.f5210h = i5;
                }
                ArrayList arrayList = this.f5044m;
                ArrayList arrayList2 = this.f5045n;
                rVar.e();
                q qVar = rVar.H;
                qVar.f5211i = arrayList;
                qVar.f5212j = arrayList2;
            }
            int i6 = q0Var.f5218a;
            j0 j0Var = this.f5047p;
            switch (i6) {
                case 1:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.R(rVar, false);
                    j0Var.a(rVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + q0Var.f5218a);
                case 3:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.M(rVar);
                    break;
                case 4:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.D(rVar);
                    break;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.R(rVar, false);
                    j0.V(rVar);
                    break;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.g(rVar);
                    break;
                case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.R(rVar, false);
                    j0Var.c(rVar);
                    break;
                case 8:
                    j0Var.T(rVar);
                    break;
                case 9:
                    j0Var.T(null);
                    break;
                case JarConfig.MAX_CACHE_SIZE /* 10 */:
                    j0Var.S(rVar, q0Var.f5225h);
                    break;
            }
        }
    }

    public final void h() {
        for (int size = this.f5032a.size() - 1; size >= 0; size--) {
            q0 q0Var = (q0) this.f5032a.get(size);
            r rVar = q0Var.f5219b;
            if (rVar != null) {
                if (rVar.H != null) {
                    rVar.e().f5205c = true;
                }
                int i4 = this.f5037f;
                int i5 = 8194;
                if (i4 != 4097) {
                    i5 = i4 != 4099 ? i4 != 8194 ? 0 : 4097 : 4099;
                }
                if (rVar.H != null || i5 != 0) {
                    rVar.e();
                    rVar.H.f5210h = i5;
                }
                ArrayList arrayList = this.f5045n;
                ArrayList arrayList2 = this.f5044m;
                rVar.e();
                q qVar = rVar.H;
                qVar.f5211i = arrayList;
                qVar.f5212j = arrayList2;
            }
            int i6 = q0Var.f5218a;
            j0 j0Var = this.f5047p;
            switch (i6) {
                case 1:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.R(rVar, true);
                    j0Var.M(rVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + q0Var.f5218a);
                case 3:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.a(rVar);
                    break;
                case 4:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.getClass();
                    j0.V(rVar);
                    break;
                case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.R(rVar, true);
                    j0Var.D(rVar);
                    break;
                case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.c(rVar);
                    break;
                case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                    rVar.H(q0Var.f5220c, q0Var.f5221d, q0Var.f5222e, q0Var.f5223f);
                    j0Var.R(rVar, true);
                    j0Var.g(rVar);
                    break;
                case 8:
                    j0Var.T(null);
                    break;
                case 9:
                    j0Var.T(rVar);
                    break;
                case JarConfig.MAX_CACHE_SIZE /* 10 */:
                    j0Var.S(rVar, q0Var.f5224g);
                    break;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f5049r >= 0) {
            sb.append(" #");
            sb.append(this.f5049r);
        }
        if (this.f5039h != null) {
            sb.append(" ");
            sb.append(this.f5039h);
        }
        sb.append("}");
        return sb.toString();
    }
}
