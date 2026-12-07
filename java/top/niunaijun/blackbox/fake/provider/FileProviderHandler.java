package top.niunaijun.blackbox.fake.provider;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class FileProviderHandler {
    public static File convertFile(Context context, Uri uri) {
        Iterator<ProviderInfo> it = BActivityThread.getProviders().iterator();
        while (it.hasNext()) {
            try {
                File fileForUri = FileProvider.getFileForUri(context, it.next().authority, uri);
                if (fileForUri != null && fileForUri.exists()) {
                    return fileForUri;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static Uri convertFileUri(Context context, Uri uri) {
        if (!BuildCompat.isN()) {
            return uri;
        }
        File fileConvertFile = convertFile(context, uri);
        if (fileConvertFile == null) {
            return null;
        }
        return BlackBoxCore.getBStorageManager().getUriForFile(fileConvertFile.getAbsolutePath());
    }
}
