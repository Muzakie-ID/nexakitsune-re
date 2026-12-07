package d;

import a.o;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import c.l;
import g2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1210d;

    public /* synthetic */ b(int i4) {
        this.f1210d = i4;
    }

    @Override // e2.a
    public final a B(o oVar, Object obj) {
        switch (this.f1210d) {
            case 0:
                j.q(oVar, "context");
                break;
            default:
                j.q(oVar, "context");
                break;
        }
        return null;
    }

    @Override // e2.a
    public final Object T(int i4, Intent intent) {
        switch (this.f1210d) {
            case 0:
                if (i4 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            default:
                return new c.b(i4, intent);
        }
    }

    @Override // e2.a
    public final Intent t(o oVar, Object obj) {
        Bundle bundleExtra;
        switch (this.f1210d) {
            case 0:
                j.q(oVar, "context");
                Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType((String) obj);
                j.p(type, "Intent(Intent.ACTION_GET…          .setType(input)");
                return type;
            default:
                l lVar = (l) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = lVar.f702d;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        IntentSender intentSender = lVar.f701c;
                        j.q(intentSender, "intentSender");
                        lVar = new l(intentSender, null, lVar.f703e, lVar.f704f);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", lVar);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
        }
    }
}
