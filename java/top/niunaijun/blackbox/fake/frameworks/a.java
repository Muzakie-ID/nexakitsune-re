package top.niunaijun.blackbox.fake.frameworks;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return BPackageManager.lambda$findHashBasedApkPath$0(file, str);
    }
}
