package black.android.os.storage;

import java.io.File;
import java.lang.reflect.Field;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldCheckNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldNotProcess;
import top.niunaijun.blackreflection.annotation.BFieldSetNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.os.storage.StorageVolume")
public interface StorageVolumeContext {
    @BFieldCheckNotProcess
    Field _check_mInternalPath();

    @BFieldCheckNotProcess
    Field _check_mPath();

    @BFieldSetNotProcess
    void _set_mInternalPath(Object obj);

    @BFieldSetNotProcess
    void _set_mPath(Object obj);

    @BFieldNotProcess
    File mInternalPath();

    @BFieldNotProcess
    File mPath();
}
