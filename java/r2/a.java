package r2;

import a.d;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import q2.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4342a;

    public a(b bVar) {
        this.f4342a = bVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar;
        b bVar = this.f4342a;
        Log.d(bVar.f4351g, "✅ Service connected!");
        int i4 = q2.b.f4258a;
        if (iBinder == null) {
            cVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("io.github.mohammedbaqernull.logger.ILogWireService");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) {
                q2.a aVar = new q2.a();
                aVar.f4257a = iBinder;
                cVar = aVar;
            } else {
                cVar = (c) iInterfaceQueryLocalInterface;
            }
        }
        bVar.f4346b = cVar;
        bVar.f4350f = true;
        try {
            c cVar2 = bVar.f4346b;
            if (cVar2 != null) {
                String str = bVar.f4347c;
                q2.a aVar2 = (q2.a) cVar2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("io.github.mohammedbaqernull.logger.ILogWireService");
                    parcelObtain.writeString(str);
                    aVar2.f4257a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
            Log.d(bVar.f4351g, "✅ Registered app: " + bVar.f4347c);
        } catch (Exception e4) {
            Log.e(bVar.f4351g, "❌ Failed to register app", e4);
        }
        boolean z3 = bVar.f4349e;
        String str2 = bVar.f4351g;
        if (z3) {
            Log.d(str2, "⚠️ Logcat reader already running");
            return;
        }
        Log.d(str2, "📖 Starting logcat reader...");
        bVar.f4349e = true;
        Thread thread = new Thread(new d(16, bVar));
        bVar.f4348d = thread;
        thread.start();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        b bVar = this.f4342a;
        Log.d(bVar.f4351g, "❌ Service disconnected");
        Log.d(bVar.f4351g, "🛑 Stopping logcat reader...");
        bVar.f4349e = false;
        Thread thread = bVar.f4348d;
        if (thread != null) {
            thread.interrupt();
        }
        bVar.f4348d = null;
        bVar.f4346b = null;
        bVar.f4350f = false;
    }
}
