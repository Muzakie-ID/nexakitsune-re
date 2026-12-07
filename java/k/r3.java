package k;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class r3 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2916a = new Object();

    public static void a(Context context) {
        if (context.getResources() instanceof t3) {
            return;
        }
        context.getResources();
        int i4 = g4.f2745a;
    }
}
