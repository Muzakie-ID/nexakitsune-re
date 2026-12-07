package black.android.content.pm;

import java.io.File;
import java.lang.reflect.Method;
import top.niunaijun.blackreflection.annotation.BClassNameNotProcess;
import top.niunaijun.blackreflection.annotation.BMethodCheckNotProcess;

/* JADX INFO: loaded from: classes.dex */
@BClassNameNotProcess("android.content.pm.PackageParser")
public interface PackageParserMarshmallowContext {
    @BMethodCheckNotProcess
    Method _check_collectCertificates(android.content.pm.PackageParser.Package r3, int i4);

    @BMethodCheckNotProcess
    Method _check_parsePackage(File file, int i4);

    Void collectCertificates(android.content.pm.PackageParser.Package r3, int i4);

    android.content.pm.PackageParser.Package parsePackage(File file, int i4);
}
