package y;

import android.view.View;
import java.util.Comparator;
import java.util.WeakHashMap;
import k0.l0;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5021a;

    public /* synthetic */ h(int i4) {
        this.f5021a = i4;
    }

    public final int a(View view, View view2) {
        switch (this.f5021a) {
            case 0:
                WeakHashMap weakHashMap = w0.f3122a;
                float fM = l0.m(view);
                float fM2 = l0.m(view2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
            default:
                return view.getTop() - view2.getTop();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (r0 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return -1;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compare(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r6.f5021a
            switch(r0) {
                case 0: goto L74;
                case 1: goto L3c;
                case 2: goto L33;
                case 3: goto L1e;
                default: goto L5;
            }
        L5:
            java.io.File r8 = (java.io.File) r8
            long r0 = r8.lastModified()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            java.io.File r7 = (java.io.File) r7
            long r0 = r7.lastModified()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            int r7 = g2.j.t(r8, r7)
            return r7
        L1e:
            p2.o0 r8 = (p2.o0) r8
            long r0 = r8.f4114d
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            p2.o0 r7 = (p2.o0) r7
            long r0 = r7.f4114d
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            int r7 = g2.j.t(r8, r7)
            return r7
        L33:
            android.view.View r7 = (android.view.View) r7
            android.view.View r8 = (android.view.View) r8
            int r7 = r6.a(r7, r8)
            return r7
        L3c:
            f1.r r7 = (f1.r) r7
            f1.r r8 = (f1.r) r8
            androidx.recyclerview.widget.RecyclerView r0 = r7.f1793d
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L48
            r3 = r2
            goto L49
        L48:
            r3 = r1
        L49:
            androidx.recyclerview.widget.RecyclerView r4 = r8.f1793d
            if (r4 != 0) goto L4f
            r4 = r2
            goto L50
        L4f:
            r4 = r1
        L50:
            r5 = -1
            if (r3 == r4) goto L59
            if (r0 != 0) goto L57
        L55:
            r1 = r2
            goto L73
        L57:
            r1 = r5
            goto L73
        L59:
            boolean r0 = r7.f1790a
            boolean r3 = r8.f1790a
            if (r0 == r3) goto L62
            if (r0 == 0) goto L55
            goto L57
        L62:
            int r0 = r8.f1791b
            int r2 = r7.f1791b
            int r0 = r0 - r2
            if (r0 == 0) goto L6b
            r1 = r0
            goto L73
        L6b:
            int r7 = r7.f1792c
            int r8 = r8.f1792c
            int r7 = r7 - r8
            if (r7 == 0) goto L73
            r1 = r7
        L73:
            return r1
        L74:
            android.view.View r7 = (android.view.View) r7
            android.view.View r8 = (android.view.View) r8
            int r7 = r6.a(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y.h.compare(java.lang.Object, java.lang.Object):int");
    }
}
