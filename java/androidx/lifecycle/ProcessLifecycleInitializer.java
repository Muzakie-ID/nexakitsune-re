package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements h1.b {
    @Override // h1.b
    public final List a() {
        return t2.l.f4569c;
    }

    @Override // h1.b
    public final Object b(Context context) {
        g2.j.q(context, "context");
        h1.a aVarC = h1.a.c(context);
        g2.j.p(aVarC, "getInstance(context)");
        if (!aVarC.f2171b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!r.f538a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            g2.j.o(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new q());
        }
        h0 h0Var = h0.f503i;
        h0Var.getClass();
        h0Var.f508e = new Handler();
        h0Var.f509f.e(l.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        g2.j.o(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new f0(h0Var));
        return h0Var;
    }
}
