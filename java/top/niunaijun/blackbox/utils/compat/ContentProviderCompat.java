package top.niunaijun.blackbox.utils.compat;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderCompat {
    private static ContentProviderClient acquireContentProviderClient(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public static ContentProviderClient acquireContentProviderClientRetry(Context context, Uri uri, int i4) {
        ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context, uri);
        if (contentProviderClientAcquireContentProviderClient == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i5 = 0;
            while (i5 < i4 && contentProviderClientAcquireContentProviderClient == null && System.currentTimeMillis() - jCurrentTimeMillis <= 2000) {
                SystemClock.sleep(200L);
                i5++;
                contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context, uri);
            }
        }
        return contentProviderClientAcquireContentProviderClient;
    }

    public static Bundle call(Context context, Uri uri, String str, String str2, Bundle bundle, int i4) {
        ContentProviderClient contentProviderClientAcquireContentProviderClientRetry = acquireContentProviderClientRetry(context, uri, i4);
        try {
            try {
                if (contentProviderClientAcquireContentProviderClientRetry == null) {
                    throw new IllegalAccessException();
                }
                Bundle bundleCall = contentProviderClientAcquireContentProviderClientRetry.call(str, str2, bundle);
                releaseQuietly(contentProviderClientAcquireContentProviderClientRetry);
                return bundleCall;
            } catch (RemoteException e4) {
                throw new IllegalAccessException(e4.getMessage());
            }
        } catch (Throwable th) {
            releaseQuietly(contentProviderClientAcquireContentProviderClientRetry);
            throw th;
        }
    }

    private static void releaseQuietly(ContentProviderClient contentProviderClient) {
        if (contentProviderClient != null) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.release();
                } else {
                    contentProviderClient.release();
                }
            } catch (Exception unused) {
            }
        }
    }

    private static ContentProviderClient acquireContentProviderClient(Context context, String str) {
        return context.getContentResolver().acquireUnstableContentProviderClient(str);
    }

    public static ContentProviderClient acquireContentProviderClientRetry(Context context, String str, int i4) {
        ContentProviderClient contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context, str);
        if (contentProviderClientAcquireContentProviderClient == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i5 = 0;
            while (i5 < i4 && contentProviderClientAcquireContentProviderClient == null && System.currentTimeMillis() - jCurrentTimeMillis <= 2000) {
                SystemClock.sleep(200L);
                i5++;
                contentProviderClientAcquireContentProviderClient = acquireContentProviderClient(context, str);
            }
        }
        return contentProviderClientAcquireContentProviderClient;
    }
}
