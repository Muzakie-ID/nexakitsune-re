package top.niunaijun.blackbox.core.system;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BundleCompat;

/* JADX INFO: loaded from: classes.dex */
public class SystemCallProvider extends ContentProvider {
    public static final String TAG = "SystemCallProvider";

    private boolean initSystem() {
        try {
            Slog.d(TAG, "Initializing BlackBox system...");
            BlackBoxSystem.getSystem().startup();
            Slog.d(TAG, "BlackBox system initialized successfully");
            return true;
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to initialize BlackBox system", e4);
            return false;
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        try {
            Slog.d(TAG, "call: " + str + ", " + bundle);
            if (!"VM".equals(str)) {
                return super.call(str, str2, bundle);
            }
            Bundle bundle2 = new Bundle();
            if (bundle != null) {
                String string = bundle.getString("_B_|_server_name_");
                Slog.d(TAG, "Requesting service: " + string);
                IBinder service = ServiceManager.getService(string);
                if (service != null) {
                    BundleCompat.putBinder(bundle2, "_B_|_server_", service);
                    Slog.d(TAG, "Service " + string + " provided successfully");
                } else {
                    Slog.w(TAG, "Service " + string + " not found");
                }
            }
            return bundle2;
        } catch (Exception e4) {
            Slog.e(TAG, "Error in SystemCallProvider call method: " + str, e4);
            Bundle bundle3 = new Bundle();
            bundle3.putString("error", e4.getMessage());
            return bundle3;
        }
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
        try {
            Slog.d(TAG, "SystemCallProvider onCreate called");
            return initSystem();
        } catch (Exception e4) {
            Slog.e(TAG, "Error in SystemCallProvider onCreate", e4);
            return false;
        }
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
