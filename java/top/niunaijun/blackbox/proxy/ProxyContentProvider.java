package top.niunaijun.blackbox.proxy;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.AppConfig;
import top.niunaijun.blackbox.utils.compat.BundleCompat;

/* JADX INFO: loaded from: classes.dex */
public class ProxyContentProvider extends ContentProvider {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public static class P0 extends ProxyContentProvider {
    }

    public static class P1 extends ProxyContentProvider {
    }

    public static class P10 extends ProxyContentProvider {
    }

    public static class P11 extends ProxyContentProvider {
    }

    public static class P12 extends ProxyContentProvider {
    }

    public static class P13 extends ProxyContentProvider {
    }

    public static class P14 extends ProxyContentProvider {
    }

    public static class P15 extends ProxyContentProvider {
    }

    public static class P16 extends ProxyContentProvider {
    }

    public static class P17 extends ProxyContentProvider {
    }

    public static class P18 extends ProxyContentProvider {
    }

    public static class P19 extends ProxyContentProvider {
    }

    public static class P2 extends ProxyContentProvider {
    }

    public static class P20 extends ProxyContentProvider {
    }

    public static class P21 extends ProxyContentProvider {
    }

    public static class P22 extends ProxyContentProvider {
    }

    public static class P23 extends ProxyContentProvider {
    }

    public static class P24 extends ProxyContentProvider {
    }

    public static class P25 extends ProxyContentProvider {
    }

    public static class P26 extends ProxyContentProvider {
    }

    public static class P27 extends ProxyContentProvider {
    }

    public static class P28 extends ProxyContentProvider {
    }

    public static class P29 extends ProxyContentProvider {
    }

    public static class P3 extends ProxyContentProvider {
    }

    public static class P30 extends ProxyContentProvider {
    }

    public static class P31 extends ProxyContentProvider {
    }

    public static class P32 extends ProxyContentProvider {
    }

    public static class P33 extends ProxyContentProvider {
    }

    public static class P34 extends ProxyContentProvider {
    }

    public static class P35 extends ProxyContentProvider {
    }

    public static class P36 extends ProxyContentProvider {
    }

    public static class P37 extends ProxyContentProvider {
    }

    public static class P38 extends ProxyContentProvider {
    }

    public static class P39 extends ProxyContentProvider {
    }

    public static class P4 extends ProxyContentProvider {
    }

    public static class P40 extends ProxyContentProvider {
    }

    public static class P41 extends ProxyContentProvider {
    }

    public static class P42 extends ProxyContentProvider {
    }

    public static class P43 extends ProxyContentProvider {
    }

    public static class P44 extends ProxyContentProvider {
    }

    public static class P45 extends ProxyContentProvider {
    }

    public static class P46 extends ProxyContentProvider {
    }

    public static class P47 extends ProxyContentProvider {
    }

    public static class P48 extends ProxyContentProvider {
    }

    public static class P49 extends ProxyContentProvider {
    }

    public static class P5 extends ProxyContentProvider {
    }

    public static class P6 extends ProxyContentProvider {
    }

    public static class P7 extends ProxyContentProvider {
    }

    public static class P8 extends ProxyContentProvider {
    }

    public static class P9 extends ProxyContentProvider {
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (!str.equals("_Black_|_init_process_")) {
            return super.call(str, str2, bundle);
        }
        bundle.setClassLoader(AppConfig.class.getClassLoader());
        BlackBoxCore.currentActivityThread().initProcess((AppConfig) bundle.getParcelable(AppConfig.KEY));
        Bundle bundle2 = new Bundle();
        BundleCompat.putBinder(bundle2, "_Black_|_client_", BlackBoxCore.currentActivityThread());
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
