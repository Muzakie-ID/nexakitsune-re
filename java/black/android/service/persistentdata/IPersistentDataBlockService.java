package black.android.service.persistentdata;

import android.os.IBinder;
import android.os.IInterface;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BStaticMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.service.persistentdata.IPersistentDataBlockService")
public interface IPersistentDataBlockService {

    @BClassName("android.service.persistentdata.IPersistentDataBlockService$Stub")
    public interface Stub {
        @BStaticMethod
        IInterface asInterface(IBinder iBinder);
    }
}
