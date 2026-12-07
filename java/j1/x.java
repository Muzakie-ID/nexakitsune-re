package j1;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f2583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f2584c;

    static {
        int i4 = Build.VERSION.SDK_INT;
        f2582a = true;
        f2583b = true;
        f2584c = i4 >= 28;
    }
}
