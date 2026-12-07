package d1;

import android.content.Intent;
import java.io.Serializable;
import top.niunaijun.blackbox.app.LauncherActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1241f;

    public /* synthetic */ a(int i4, int i5, Object obj, Serializable serializable) {
        this.f1238c = i5;
        this.f1241f = obj;
        this.f1239d = i4;
        this.f1240e = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f1238c;
        int i5 = this.f1239d;
        Object obj = this.f1240e;
        Object obj2 = this.f1241f;
        switch (i4) {
            case 0:
                ((b) obj2).f1243b.n(i5, obj);
                break;
            case 1:
                ((d) obj2).n(i5, obj);
                break;
            default:
                ((LauncherActivity) obj2).lambda$launchAppAsync$2((Intent) obj, i5);
                break;
        }
    }

    public /* synthetic */ a(LauncherActivity launcherActivity, Intent intent, int i4) {
        this.f1238c = 2;
        this.f1241f = launcherActivity;
        this.f1240e = intent;
        this.f1239d = i4;
    }
}
