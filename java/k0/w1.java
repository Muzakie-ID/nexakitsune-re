package k0;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends z1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f3128e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f3129f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f3130g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3131h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f3132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0.c f3133d;

    public w1() {
        this.f3132c = i();
    }

    private static WindowInsets i() {
        if (!f3129f) {
            try {
                f3128e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e4);
            }
            f3129f = true;
        }
        Field field = f3128e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e5);
            }
        }
        if (!f3131h) {
            try {
                f3130g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e6);
            }
            f3131h = true;
        }
        Constructor constructor = f3130g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e7);
            }
        }
        return null;
    }

    @Override // k0.z1
    public h2 b() {
        a();
        h2 h2VarG = h2.g(null, this.f3132c);
        d0.c[] cVarArr = this.f3140b;
        f2 f2Var = h2VarG.f3068a;
        f2Var.o(cVarArr);
        f2Var.q(this.f3133d);
        return h2VarG;
    }

    @Override // k0.z1
    public void e(d0.c cVar) {
        this.f3133d = cVar;
    }

    @Override // k0.z1
    public void g(d0.c cVar) {
        WindowInsets windowInsets = this.f3132c;
        if (windowInsets != null) {
            this.f3132c = windowInsets.replaceSystemWindowInsets(cVar.f1213a, cVar.f1214b, cVar.f1215c, cVar.f1216d);
        }
    }

    public w1(h2 h2Var) {
        super(h2Var);
        this.f3132c = h2Var.f();
    }
}
