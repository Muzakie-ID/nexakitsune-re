package j1;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2498d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f2499e = true;

    public void f(View view, Matrix matrix) {
        if (f2498d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f2498d = false;
            }
        }
    }

    public void g(View view, Matrix matrix) {
        if (f2499e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f2499e = false;
            }
        }
    }
}
