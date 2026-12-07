package top.niunaijun.blackbox.proxy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.am.PendingResultData;
import top.niunaijun.blackbox.proxy.record.ProxyBroadcastRecord;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBroadcastReceiver extends BroadcastReceiver {
    public static final String TAG = "ProxyBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        intent.setExtrasClassLoader(context.getClassLoader());
        ProxyBroadcastRecord proxyBroadcastRecordCreate = ProxyBroadcastRecord.create(intent);
        if (proxyBroadcastRecordCreate.mIntent == null) {
            return;
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        try {
            BlackBoxCore.getBActivityManager().scheduleBroadcastReceiver(proxyBroadcastRecordCreate.mIntent, new PendingResultData(pendingResultGoAsync), proxyBroadcastRecordCreate.mUserId);
        } catch (RemoteException unused) {
            pendingResultGoAsync.finish();
        }
    }
}
