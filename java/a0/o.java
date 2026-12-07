package a0;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f97a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f103g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bundle f105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Notification f108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f109m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f98b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f99c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f100d = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f104h = true;

    public o(Context context, String str) {
        Notification notification = new Notification();
        this.f108l = notification;
        this.f97a = context;
        this.f106j = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f103g = 0;
        this.f109m = new ArrayList();
        this.f107k = true;
    }

    public final Notification a() {
        ArrayList arrayList;
        new ArrayList();
        Bundle bundle = new Bundle();
        Context context = this.f97a;
        int i4 = Build.VERSION.SDK_INT;
        String str = this.f106j;
        Notification.Builder builderA = i4 >= 26 ? w.a(context, str) : new Notification.Builder(this.f97a);
        Notification notification = this.f108l;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f101e).setContentText(this.f102f).setContentInfo(null).setContentIntent(null).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        u.b(builderA, null);
        p.b(p.d(p.c(builderA, null), false), this.f103g);
        Iterator it = this.f98b.iterator();
        if (it.hasNext()) {
            androidx.lifecycle.x.q(it.next());
            throw null;
        }
        Bundle bundle2 = this.f105i;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        q.a(builderA, this.f104h);
        s.i(builderA, false);
        s.g(builderA, null);
        s.j(builderA, null);
        s.h(builderA, false);
        t.b(builderA, null);
        t.c(builderA, 0);
        t.f(builderA, 0);
        t.d(builderA, null);
        t.e(builderA, notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = this.f99c;
        ArrayList arrayList3 = this.f109m;
        List listN = arrayList3;
        if (i4 < 28) {
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList2.size());
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    androidx.lifecycle.x.q(it2.next());
                    throw null;
                }
            }
            listN = e2.a.n(arrayList, arrayList3);
        }
        if (listN != null && !listN.isEmpty()) {
            Iterator it3 = listN.iterator();
            while (it3.hasNext()) {
                t.a(builderA, (String) it3.next());
            }
        }
        ArrayList arrayList4 = this.f100d;
        if (arrayList4.size() > 0) {
            Bundle bundle3 = b().getBundle("android.car.EXTENSIONS");
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            if (arrayList4.size() > 0) {
                Integer.toString(0);
                androidx.lifecycle.x.q(arrayList4.get(0));
                Object obj = y.f110a;
                new Bundle();
                throw null;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            b().putBundle("android.car.EXTENSIONS", bundle3);
            bundle.putBundle("android.car.EXTENSIONS", bundle4);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 24) {
            r.a(builderA, this.f105i);
            v.e(builderA, null);
        }
        if (i5 >= 26) {
            w.b(builderA, 0);
            w.e(builderA, null);
            w.f(builderA, null);
            w.g(builderA, 0L);
            w.d(builderA, 0);
            if (!TextUtils.isEmpty(str)) {
                builderA.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i5 >= 28) {
            Iterator it4 = arrayList2.iterator();
            if (it4.hasNext()) {
                androidx.lifecycle.x.q(it4.next());
                throw null;
            }
        }
        if (i5 >= 29) {
            x.a(builderA, this.f107k);
            x.b(builderA, null);
        }
        if (i5 >= 26) {
            return p.a(builderA);
        }
        if (i5 >= 24) {
            return p.a(builderA);
        }
        r.a(builderA, bundle);
        return p.a(builderA);
    }

    public final Bundle b() {
        if (this.f105i == null) {
            this.f105i = new Bundle();
        }
        return this.f105i;
    }
}
