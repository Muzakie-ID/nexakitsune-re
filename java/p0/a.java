package p0;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import v0.u;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4011a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4012b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(new Handler());
        this.f4012b = bVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.f4011a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3, Uri uri) {
        switch (this.f4011a) {
            case 1:
                ((u) this.f4012b).c();
                break;
            default:
                super.onChange(z3, uri);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        Cursor cursor;
        switch (this.f4011a) {
            case 0:
                b bVar = (b) this.f4012b;
                if (bVar.f4014b && (cursor = bVar.f4015c) != null && !cursor.isClosed()) {
                    bVar.f4013a = bVar.f4015c.requery();
                    break;
                }
                break;
            default:
                super.onChange(z3);
                break;
        }
    }
}
