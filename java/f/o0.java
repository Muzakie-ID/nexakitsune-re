package f;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.widget.TextView;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.core.system.location.BLocationManagerService;
import top.niunaijun.blackbox.entity.am.ReceiverData;
import top.niunaijun.blackbox.entity.location.BCell;
import top.niunaijun.blackbox.entity.location.BLocation;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o0 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1493e;

    public /* synthetic */ o0(Object obj, int i4, Object obj2) {
        this.f1491c = i4;
        this.f1492d = obj;
        this.f1493e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f1491c;
        Object obj = this.f1493e;
        Object obj2 = this.f1492d;
        switch (i4) {
            case 0:
                p0 p0Var = (p0) obj2;
                Runnable runnable = (Runnable) obj;
                p0Var.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    p0Var.a();
                }
            case 1:
                ((g2.j) obj2).l0((Typeface) obj);
                return;
            case 2:
                Context context = (Context) obj;
                ((ProfileInstallerInitializer) obj2).getClass();
                (Build.VERSION.SDK_INT >= 28 ? d1.h.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new o(context, 1), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 3:
                TextView textView = (TextView) obj2;
                String str = (String) obj;
                g2.j.q(textView, "$txtStatus");
                g2.j.q(str, "$tahap");
                textView.setText(str);
                return;
            case 4:
                BlackBoxCore.lambda$sendLogs$1((String) obj2, (BlackBoxCore.LogSendListener) obj);
                return;
            case BCell.NETWORK_TYPE_EVDO_0 /* 5 */:
                BlackBoxCore.lambda$sendLogs$3((BlackBoxCore.LogSendListener) obj2, (Exception) obj);
                return;
            case BCell.NETWORK_TYPE_EVDO_A /* 6 */:
                ((BActivityThread) obj2).lambda$scheduleReceiver$3((ReceiverData) obj);
                return;
            case BCell.NETWORK_TYPE_1xRTT /* 7 */:
                BActivityThread.lambda$handleNewIntent$2((Intent) obj2, (IBinder) obj);
                return;
            case 8:
                BLocationManagerService.lambda$addTask$0((IInterface) obj2, (BLocation) obj);
                return;
            default:
                ((BLocationManagerService) obj2).lambda$addTask$1((IBinder) obj);
                return;
        }
    }
}
