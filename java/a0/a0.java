package a0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f79a;

    static {
        new HashSet();
    }

    public a0(Context context) {
        this.f79a = (NotificationManager) context.getSystemService("notification");
    }
}
