package h0;

import android.content.Context;
import java.util.concurrent.Callable;
import k.r;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f2149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f2150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2151e;

    public /* synthetic */ e(String str, Context context, r rVar, int i4, int i5) {
        this.f2147a = i5;
        this.f2148b = str;
        this.f2149c = context;
        this.f2150d = rVar;
        this.f2151e = i4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = this.f2148b;
        Context context = this.f2149c;
        r rVar = this.f2150d;
        int i4 = this.f2151e;
        int i5 = this.f2147a;
        switch (i5) {
            case 0:
                switch (i5) {
                    case 0:
                        return h.a(str, context, rVar, i4);
                    default:
                        try {
                            return h.a(str, context, rVar, i4);
                        } catch (Throwable unused) {
                            return new g(-3);
                        }
                }
            default:
                switch (i5) {
                    case 0:
                        return h.a(str, context, rVar, i4);
                    default:
                        try {
                            return h.a(str, context, rVar, i4);
                        } catch (Throwable unused2) {
                            return new g(-3);
                        }
                }
        }
    }
}
