package y2;

import g2.j;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f5026a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        j.n(methods);
        int length = methods.length;
        int i4 = 0;
        while (true) {
            method = null;
            if (i4 >= length) {
                break;
            }
            Method method2 = methods[i4];
            if (j.d(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                j.p(parameterTypes, "getParameterTypes(...)");
                if (j.d(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i4++;
        }
        f5026a = method;
        int length2 = methods.length;
        for (int i5 = 0; i5 < length2 && !j.d(methods[i5].getName(), "getSuppressed"); i5++) {
        }
    }
}
