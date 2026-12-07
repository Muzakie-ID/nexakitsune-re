package a;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import f.r0;
import f1.l1;
import f1.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o2.y0;
import top.niunaijun.blackbox.entity.location.BCell;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f26e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f27f;

    public /* synthetic */ h(int i4, int i5, Object obj, Object obj2) {
        this.f24c = i5;
        this.f26e = obj;
        this.f27f = obj2;
        this.f25d = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        c.c cVar;
        l1 l1Var;
        RecyclerView recyclerView;
        int i4 = this.f24c;
        int i5 = 0;
        Object obj = this.f26e;
        int i6 = this.f25d;
        Object obj2 = this.f27f;
        switch (i4) {
            case 0:
                i iVar = (i) obj;
                Object obj3 = ((d.a) obj2).f1209a;
                String str = (String) iVar.f690a.get(Integer.valueOf(i6));
                if (str != null) {
                    c.g gVar = (c.g) iVar.f694e.get(str);
                    if (gVar == null || (cVar = gVar.f686a) == null) {
                        iVar.f696g.remove(str);
                        iVar.f695f.put(str, obj3);
                    } else if (iVar.f693d.remove(str)) {
                        cVar.a(obj3);
                    }
                    break;
                }
                break;
            case 1:
                ((i) obj).a(i6, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                break;
            case 2:
                String[] strArr = (String[]) obj2;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) obj;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                while (i5 < length) {
                    iArr[i5] = packageManager.checkPermission(strArr[i5], packageName);
                    i5++;
                }
                ((a0.e) activity).onRequestPermissionsResult(i6, strArr, iArr);
                break;
            case 3:
                g2.j jVar = (g2.j) ((r0) obj2).f1508b;
                if (jVar != null) {
                    jVar.k0(i6);
                }
                break;
            case 4:
                List list = (List) obj2;
                int size = list.size();
                if (i6 == 1) {
                    while (i5 < size) {
                        ((v0.j) list.get(i5)).a();
                        i5++;
                    }
                } else {
                    while (i5 < size) {
                        ((v0.j) list.get(i5)).getClass();
                        i5++;
                    }
                }
                break;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                f1.y yVar = (f1.y) obj;
                RecyclerView recyclerView2 = yVar.f1901r;
                if (recyclerView2 != null && recyclerView2.isAttachedToWindow()) {
                    f1.v vVar = (f1.v) obj2;
                    if (!vVar.f1860k && (recyclerView = (l1Var = vVar.f1854e).f1728r) != null && recyclerView.J(l1Var) != -1) {
                        q0 itemAnimator = yVar.f1901r.getItemAnimator();
                        if (itemAnimator == null || !itemAnimator.f()) {
                            ArrayList arrayList = yVar.f1899p;
                            int size2 = arrayList.size();
                            while (i5 < size2) {
                                if (((f1.v) arrayList.get(i5)).f1861l) {
                                    i5++;
                                }
                            }
                            ((y0) yVar.f1896m).getClass();
                            g2.j.q(l1Var, "vh");
                        }
                        yVar.f1901r.post(this);
                        break;
                    }
                }
                break;
            default:
                ((BottomSheetBehavior) obj).L((View) obj2, i6, false);
                break;
        }
    }

    public /* synthetic */ h(i iVar, int i4, Object obj, int i5) {
        this.f24c = i5;
        this.f26e = iVar;
        this.f25d = i4;
        this.f27f = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(v0.j jVar, int i4) {
        this.f24c = 4;
        v0.j[] jVarArr = new v0.j[1];
        if (jVar != null) {
            jVarArr[0] = jVar;
            this(Arrays.asList(jVarArr), i4, null);
            return;
        }
        throw new NullPointerException("initCallback cannot be null");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(int i4, ArrayList arrayList) {
        this(arrayList, i4, null);
        this.f24c = 4;
    }

    public h(List list, int i4, Throwable th) {
        this.f24c = 4;
        if (list != null) {
            this.f27f = new ArrayList(list);
            this.f25d = i4;
            this.f26e = th;
            return;
        }
        throw new NullPointerException("initCallbacks cannot be null");
    }
}
