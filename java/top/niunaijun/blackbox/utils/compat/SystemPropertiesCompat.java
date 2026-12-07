package top.niunaijun.blackbox.utils.compat;

import android.text.TextUtils;
import top.niunaijun.blackbox.utils.Reflector;

/* JADX INFO: loaded from: classes.dex */
public class SystemPropertiesCompat {
    public static String get(String str, String str2) {
        try {
            return (String) Reflector.on("android.os.SystemProperties").method("get", String.class, String.class).call(str, str2);
        } catch (Exception e4) {
            e4.printStackTrace();
            return str2;
        }
    }

    public static int getInt(String str, int i4) {
        try {
            return ((Integer) Reflector.on("android.os.SystemProperties").method("getInt", String.class, Integer.TYPE).call(str, Integer.valueOf(i4))).intValue();
        } catch (Exception e4) {
            e4.printStackTrace();
            return i4;
        }
    }

    public static boolean isExist(String str) {
        return !TextUtils.isEmpty(get(str));
    }

    public static String get(String str) {
        try {
            return (String) Reflector.on("android.os.SystemProperties").method("get", String.class).call(str);
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
