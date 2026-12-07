package a;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class s implements androidx.lifecycle.s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f59d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f60e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Field f61f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f62g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Activity f63c;

    @Override // androidx.lifecycle.s
    public final void a(androidx.lifecycle.u uVar, androidx.lifecycle.l lVar) {
        if (lVar != androidx.lifecycle.l.ON_DESTROY) {
            return;
        }
        if (f59d == 0) {
            try {
                f59d = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f61f = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f62g = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f60e = declaredField3;
                declaredField3.setAccessible(true);
                f59d = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f59d == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f63c.getSystemService("input_method");
            try {
                Object obj = f60e.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f61f.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f62g.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (ClassCastException unused3) {
                    } catch (IllegalAccessException unused4) {
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
