package io.github.mohammedbaqernull.logger.logwire;

import a2.f;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import g2.j;
import r2.b;

/* JADX INFO: loaded from: classes.dex */
public final class LogWireInitializer extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        j.q(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        j.q(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        j.q(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context == null || j.d(context.getPackageName(), "com.tom.rv2ide")) {
            return true;
        }
        f fVar = b.f4343i;
        if (b.f4344j != null) {
            return true;
        }
        synchronized (fVar) {
            if (b.f4344j == null) {
                Context applicationContext = context.getApplicationContext();
                j.p(applicationContext, "getApplicationContext(...)");
                b.f4344j = new b(applicationContext);
                b bVar = b.f4344j;
                if (bVar != null) {
                    bVar.b();
                }
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        j.q(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        j.q(uri, "uri");
        return 0;
    }
}
