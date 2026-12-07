package k;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f2967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f2968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f2969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f2970d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
            f2967a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f2968b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f2969c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f2970d = true;
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
        }
    }
}
