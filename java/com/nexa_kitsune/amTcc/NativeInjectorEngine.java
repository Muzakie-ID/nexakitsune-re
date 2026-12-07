package com.nexa_kitsune.amTcc;

/* JADX INFO: loaded from: classes.dex */
public final class NativeInjectorEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NativeInjectorEngine f1208a = new NativeInjectorEngine();

    static {
        System.loadLibrary("myapplication");
    }

    public final native String[] bacaDaftarFotoXml(String str);

    public final native boolean prosesSuntikMagic(String str, String str2, boolean z3);

    public final native boolean prosesSuntikMagicDenganFoto(String str, String str2, String[] strArr, boolean z3);

    public final native void setKonfigurasiJson(String str);

    public final native void setWaveTemplateDir(String str);

    public final native boolean suntikSoundManual(String str, String str2, String str3);
}
