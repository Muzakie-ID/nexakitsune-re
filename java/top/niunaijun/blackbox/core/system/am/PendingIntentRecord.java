package top.niunaijun.blackbox.core.system.am;

import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class PendingIntentRecord {
    public String packageName;
    public int uid;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendingIntentRecord)) {
            return false;
        }
        PendingIntentRecord pendingIntentRecord = (PendingIntentRecord) obj;
        return this.uid == pendingIntentRecord.uid && Objects.equals(this.packageName, pendingIntentRecord.packageName);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.uid), this.packageName);
    }
}
