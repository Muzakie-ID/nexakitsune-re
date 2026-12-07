package com.nexa_kitsune;

/* JADX INFO: loaded from: classes.dex */
public abstract class RootEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1178a = 0;

    static {
        System.loadLibrary("myapplication");
    }

    public static final native boolean nativeCekAksesRoot();

    public static final native boolean nativeCopyFileDenganRoot(String str, String str2);
}
