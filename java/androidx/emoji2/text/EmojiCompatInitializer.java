package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import h1.b;
import i.a;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import v0.l;
import v0.m;
import v0.v;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // h1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // h1.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Boolean b(Context context) {
        v vVar = new v(new a(context, 1));
        vVar.f4706b = 1;
        if (l.f4709j == null) {
            synchronized (l.f4708i) {
                try {
                    if (l.f4709j == null) {
                        l.f4709j = new l(vVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d(context);
        return Boolean.TRUE;
    }

    public final void d(Context context) {
        Object objB;
        h1.a aVarC = h1.a.c(context);
        aVarC.getClass();
        synchronized (h1.a.f2169e) {
            try {
                objB = aVarC.f2170a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        w wVarH = ((u) objB).h();
        wVarH.a(new m(this, wVarH));
    }
}
