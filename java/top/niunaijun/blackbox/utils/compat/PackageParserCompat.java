package top.niunaijun.blackbox.utils.compat;

import android.content.pm.PackageParser;
import android.os.Build;
import android.util.DisplayMetrics;
import black.android.content.pm.BRPackageParser;
import black.android.content.pm.BRPackageParserLollipop;
import black.android.content.pm.BRPackageParserLollipop22;
import black.android.content.pm.BRPackageParserMarshmallow;
import black.android.content.pm.BRPackageParserNougat;
import black.android.content.pm.BRPackageParserPie;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class PackageParserCompat {
    private static final int myUserId = 0;
    public static final int[] GIDS = new int[0];
    private static final int API_LEVEL = Build.VERSION.SDK_INT;

    public static void collectCertificates(PackageParser packageParser, PackageParser.Package r3, int i4) {
        if (BuildCompat.isPie()) {
            BRPackageParserPie.getWithException().collectCertificates(r3, true);
            return;
        }
        int i5 = API_LEVEL;
        if (i5 >= 24) {
            BRPackageParserNougat.getWithException().collectCertificates(r3, i4);
            return;
        }
        if (i5 >= 23) {
            BRPackageParserMarshmallow.getWithException(packageParser).collectCertificates(r3, i4);
            return;
        }
        if (i5 >= 22) {
            BRPackageParserLollipop22.getWithException(packageParser).collectCertificates(r3, i4);
        } else if (i5 >= 21) {
            BRPackageParserLollipop.getWithException(packageParser).collectCertificates(r3, i4);
        } else {
            BRPackageParser.get(packageParser).collectCertificates(r3, i4);
        }
    }

    public static PackageParser createParser(File file) {
        int i4 = API_LEVEL;
        if (i4 >= 23) {
            return BRPackageParserMarshmallow.get()._new();
        }
        if (i4 >= 22) {
            return BRPackageParserLollipop22.get()._new();
        }
        if (i4 >= 21) {
            return BRPackageParserLollipop.get()._new();
        }
        return null;
    }

    public static PackageParser.Package parsePackage(PackageParser packageParser, File file, int i4) {
        int i5 = API_LEVEL;
        if (i5 >= 23) {
            return BRPackageParserMarshmallow.getWithException(packageParser).parsePackage(file, i4);
        }
        if (i5 >= 22) {
            return BRPackageParserLollipop22.getWithException(packageParser).parsePackage(file, i4);
        }
        return i5 >= 21 ? BRPackageParserLollipop.getWithException(packageParser).parsePackage(file, i4) : BRPackageParser.getWithException(packageParser).parsePackage(file, null, new DisplayMetrics(), i4);
    }
}
