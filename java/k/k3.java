package k;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Method f2777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f2778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f2779c;

    public k3(Method method, Method method2, Method method3) {
        this.f2777a = method;
        this.f2778b = method2;
        this.f2779c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
