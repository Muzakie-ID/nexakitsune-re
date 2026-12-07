package a;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f28h;

    public i(z0.v vVar) {
        this.f28h = vVar;
    }

    @Override // c.i
    public final void b(int i4, e2.a aVar, Object obj) {
        Bundle bundle;
        o oVar = this.f28h;
        d.a aVarB = aVar.B(oVar, obj);
        int i5 = 0;
        if (aVarB != null) {
            new Handler(Looper.getMainLooper()).post(new h(this, i4, aVarB, i5));
            return;
        }
        Intent intentT = aVar.t(oVar, obj);
        if (intentT.getExtras() != null && intentT.getExtras().getClassLoader() == null) {
            intentT.setExtrasClassLoader(oVar.getClassLoader());
        }
        if (intentT.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentT.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentT.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentT.getAction())) {
            String[] stringArrayExtra = intentT.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            a0.g.c(oVar, stringArrayExtra, i4);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentT.getAction())) {
            int i6 = a0.g.f80b;
            a0.a.b(oVar, intentT, i4, bundle);
            return;
        }
        c.l lVar = (c.l) intentT.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            IntentSender intentSender = lVar.f701c;
            Intent intent = lVar.f702d;
            int i7 = lVar.f703e;
            int i8 = lVar.f704f;
            int i9 = a0.g.f80b;
            a0.a.c(oVar, intentSender, i4, intent, i7, i8, 0, bundle);
        } catch (IntentSender.SendIntentException e4) {
            new Handler(Looper.getMainLooper()).post(new h(this, i4, e4, 1));
        }
    }
}
