package black.android.content.pm;

import java.io.File;
import top.niunaijun.blackreflection.annotation.BClassName;
import top.niunaijun.blackreflection.annotation.BConstructor;
import top.niunaijun.blackreflection.annotation.BMethod;

/* JADX INFO: loaded from: classes.dex */
@BClassName("android.content.pm.PackageParser")
public interface PackageParserMarshmallow {
    @BConstructor
    android.content.pm.PackageParser _new();

    @BMethod
    void collectCertificates(android.content.pm.PackageParser.Package r3, int i4);

    @BMethod
    android.content.pm.PackageParser.Package parsePackage(File file, int i4);
}
