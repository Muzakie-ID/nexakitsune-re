package k0;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f3115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f3116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f3117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f3118d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f3115a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f3116b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f3117c = declaredField3;
            declaredField3.setAccessible(true);
            f3118d = true;
        } catch (ReflectiveOperationException e4) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e4.getMessage(), e4);
        }
    }
}
