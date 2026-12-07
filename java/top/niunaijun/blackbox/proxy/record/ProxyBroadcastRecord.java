package top.niunaijun.blackbox.proxy.record;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBroadcastRecord {
    public Intent mIntent;
    public int mUserId;

    public ProxyBroadcastRecord(Intent intent, int i4) {
        this.mIntent = intent;
        this.mUserId = i4;
    }

    public static ProxyBroadcastRecord create(Intent intent) {
        return new ProxyBroadcastRecord((Intent) intent.getParcelableExtra("_B_|_target_"), intent.getIntExtra("_B_|_user_id_", 0));
    }

    public static void saveStub(Intent intent, Intent intent2, int i4) {
        intent.putExtra("_B_|_target_", intent2);
        intent.putExtra("_B_|_user_id_", i4);
    }

    public String toString() {
        return "ProxyBroadcastRecord{mIntent=" + this.mIntent + ", mUserId=" + this.mUserId + '}';
    }
}
