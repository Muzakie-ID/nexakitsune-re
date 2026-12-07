package top.niunaijun.blackbox.utils;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4581a;

    public /* synthetic */ c(int i4) {
        this.f4581a = i4;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f4581a) {
            case 0:
                return DexFileRecovery.SystemApkStrategy.lambda$attemptRecovery$0(file, str);
            case 1:
                return DexCrashPrevention.lambda$getVirtualAppApkFiles$1(file, str);
            default:
                return DexCrashPrevention.lambda$findBaseApkPath$0(file, str);
        }
    }
}
