package z0;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f5257a = new x0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f5258b;

    static {
        z0 z0Var;
        try {
            z0Var = (z0) j1.m.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            z0Var = null;
        }
        f5258b = z0Var;
    }

    public static void a(r rVar, r rVar2, boolean z3) {
        if (z3) {
            rVar2.getClass();
        } else {
            rVar.getClass();
        }
    }

    public static void b(ArrayList arrayList, int i4) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i4);
        }
    }
}
