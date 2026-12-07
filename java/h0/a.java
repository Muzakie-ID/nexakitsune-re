package h0;

import android.graphics.Typeface;
import android.os.Handler;
import android.view.View;
import f.r0;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2145f;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i4) {
        this.f2142c = i4;
        this.f2145f = obj;
        this.f2143d = obj2;
        this.f2144e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        Object obj = this.f2145f;
        Object obj2 = this.f2143d;
        Object obj3 = this.f2144e;
        switch (this.f2142c) {
            case 0:
                Typeface typeface = (Typeface) obj3;
                g2.j jVar = (g2.j) ((r0) obj2).f1508b;
                if (jVar != null) {
                    jVar.l0(typeface);
                }
                break;
            case 1:
                ((f) ((j0.a) obj2)).b(obj3);
                break;
            case 2:
                try {
                    objCall = ((Callable) obj2).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) obj).post(new a(this, (j0.a) obj3, objCall, 1));
                break;
            default:
                if (((View) obj3) != null) {
                    ((o1.c) obj).getClass();
                }
                break;
        }
    }
}
