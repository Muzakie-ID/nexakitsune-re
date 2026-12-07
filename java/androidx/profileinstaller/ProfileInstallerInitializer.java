package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import d1.g;
import f.o0;
import g2.e;
import h1.b;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // h1.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // h1.b
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new e(27);
        }
        g.a(new o0(this, 2, context.getApplicationContext()));
        return new e(27);
    }
}
